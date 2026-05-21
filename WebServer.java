package com.financialmanager;

import com.sun.net.httpserver.*;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.*;
import java.util.*;

public class WebServer {
    private HttpServer server;
    private FileHandler fileHandler;
    private FinanceManager financeManager;
    private User currentUser;
    private static final int PORT = 8080;
    private static String WEB_ROOT;

    public WebServer() throws IOException {
        // Find the web directory
        String currentDir = System.getProperty("user.dir");
        File webDir = new File(currentDir, "web");
        if (!webDir.exists()) {
            webDir = new File(currentDir.replace("\\src", ""), "src/web");
        }
        if (!webDir.exists()) {
            webDir = new File("../web");
        }
        WEB_ROOT = webDir.getAbsolutePath();
        
        System.out.println("Web root: " + WEB_ROOT);
        
        fileHandler = new FileHandler();
        financeManager = new FinanceManager();
        server = HttpServer.create(new InetSocketAddress(PORT), 0);
        setupRoutes();
    }

    private void setupRoutes() {
        // Serve static files (HTML, CSS, JS)
        server.createContext("/", new StaticFileHandler());
        
        // API endpoints
        server.createContext("/api/auth/register", new RegisterHandler());
        server.createContext("/api/auth/login", new LoginHandler());
        server.createContext("/api/auth/logout", new LogoutHandler());
        server.createContext("/api/dashboard", new DashboardHandler());
        server.createContext("/api/income/add", new AddIncomeHandler());
        server.createContext("/api/expense/add", new AddExpenseHandler());
        server.createContext("/api/transactions", new GetTransactionsHandler());
        server.createContext("/api/report/monthly", new MonthlyReportHandler());
        server.createContext("/api/budget", new BudgetHandler());
        server.createContext("/api/expense/edit", new EditExpenseHandler());
        server.createContext("/api/expense/delete", new DeleteExpenseHandler());
        server.createContext("/api/expense/search", new SearchHandler());
        server.createContext("/api/category-breakdown", new CategoryBreakdownHandler());
    }

    public void start() {
        server.setExecutor(java.util.concurrent.Executors.newFixedThreadPool(10));
        server.start();
        System.out.println("🌐 Web Server running at http://localhost:" + PORT);
        System.out.println("📱 Open your browser and visit: http://localhost:" + PORT);
    }

    // Static File Handler
    private class StaticFileHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String path = exchange.getRequestURI().getPath();
            if (path.equals("/")) {
                path = "/index.html";
            }

            try {
                File file = new File(WEB_ROOT + path);
                if (!file.exists()) {
                    sendResponse(exchange, 404, "File not found");
                    return;
                }

                byte[] content = Files.readAllBytes(file.toPath());
                String contentType = getContentType(file.getName());
                exchange.getResponseHeaders().set("Content-Type", contentType);
                exchange.sendResponseHeaders(200, content.length);
                exchange.getResponseBody().write(content);
                exchange.close();
            } catch (Exception e) {
                sendResponse(exchange, 500, "Server error");
            }
        }

        private String getContentType(String filename) {
            if (filename.endsWith(".html")) return "text/html";
            if (filename.endsWith(".css")) return "text/css";
            if (filename.endsWith(".js")) return "application/javascript";
            if (filename.endsWith(".json")) return "application/json";
            return "text/plain";
        }
    }

    // Register Handler
    private class RegisterHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!"POST".equals(exchange.getRequestMethod())) {
                sendResponse(exchange, 405, "Method not allowed");
                return;
            }

            try {
                Map<String, String> json = parseJSON(exchange);
                String username = json.get("username");
                String password = json.get("password");

                Map<String, String> users = fileHandler.loadUsers();
                if (users.containsKey(username)) {
                    sendJSON(exchange, 400, "{\"error\":\"Username already exists\"}");
                    return;
                }

                User newUser = new User(username, password);
                fileHandler.saveUser(newUser);
                sendJSON(exchange, 200, "{\"message\":\"Registration successful\"}");
            } catch (Exception e) {
                sendJSON(exchange, 500, "{\"error\":\"" + e.getMessage() + "\"}");
            }
        }
    }

    // Login Handler
    private class LoginHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!"POST".equals(exchange.getRequestMethod())) {
                sendResponse(exchange, 405, "Method not allowed");
                return;
            }

            try {
                Map<String, String> json = parseJSON(exchange);
                String username = json.get("username");
                String password = json.get("password");

                Map<String, String> users = fileHandler.loadUsers();
                if (!users.containsKey(username) || !users.get(username).equals(password)) {
                    sendJSON(exchange, 401, "{\"error\":\"Invalid credentials\"}");
                    return;
                }

                currentUser = new User(username, password);
                currentUser.setExpenses(fileHandler.loadExpenses(username));
                currentUser.setIncomes(fileHandler.loadIncomes(username));
                financeManager.setCurrentUser(currentUser);

                sendJSON(exchange, 200, "{\"message\":\"Login successful\",\"username\":\"" + username + "\"}");
            } catch (Exception e) {
                sendJSON(exchange, 500, "{\"error\":\"" + e.getMessage() + "\"}");
            }
        }
    }

    // Logout Handler
    private class LogoutHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            currentUser = null;
            financeManager = new FinanceManager();
            sendJSON(exchange, 200, "{\"message\":\"Logged out\"}");
        }
    }

    // Dashboard Handler
    private class DashboardHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (currentUser == null) {
                sendJSON(exchange, 401, "{\"error\":\"Not logged in\"}");
                return;
            }

            try {
                double balance = currentUser.getBalance();
                double monthlyBudget = financeManager.getMonthlyBudgetLimit();
                double currentMonthExpense = financeManager.getMonthlyExpense(YearMonth.now());
                
                StringBuilder json = new StringBuilder();
                json.append("{");
                json.append("\"username\":\"").append(currentUser.getUsername()).append("\",");
                json.append("\"totalIncome\":").append(currentUser.getTotalIncome()).append(",");
                json.append("\"totalExpense\":").append(currentUser.getTotalExpense()).append(",");
                json.append("\"balance\":").append(balance).append(",");
                json.append("\"savingsGoal\":").append(currentUser.getSavingsGoal()).append(",");
                json.append("\"monthlyBudget\":").append(monthlyBudget).append(",");
                json.append("\"currentMonthIncome\":").append(financeManager.getMonthlyIncome(YearMonth.now())).append(",");
                json.append("\"currentMonthExpense\":").append(currentMonthExpense);
                json.append("}");
                
                sendJSON(exchange, 200, json.toString());
            } catch (Exception e) {
                sendJSON(exchange, 500, "{\"error\":\"" + e.getMessage() + "\"}");
            }
        }
    }

    // Add Income Handler
    private class AddIncomeHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (currentUser == null) {
                sendJSON(exchange, 401, "{\"error\":\"Not logged in\"}");
                return;
            }

            try {
                Map<String, String> json = parseJSON(exchange);
                double amount = Double.parseDouble(json.get("amount"));
                String source = json.get("source");
                String description = json.getOrDefault("description", "");

                financeManager.addIncome(amount, source, description);
                fileHandler.saveIncome(currentUser.getUsername(), 
                    currentUser.getIncomes().get(currentUser.getIncomes().size() - 1));

                sendJSON(exchange, 200, "{\"message\":\"Income added successfully\"}");
            } catch (Exception e) {
                sendJSON(exchange, 500, "{\"error\":\"" + e.getMessage() + "\"}");
            }
        }
    }

    // Add Expense Handler
    private class AddExpenseHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (currentUser == null) {
                sendJSON(exchange, 401, "{\"error\":\"Not logged in\"}");
                return;
            }

            try {
                Map<String, String> json = parseJSON(exchange);
                double amount = Double.parseDouble(json.get("amount"));
                String category = json.get("category");
                String description = json.getOrDefault("description", "");

                financeManager.addExpense(amount, category, description);
                fileHandler.saveExpense(currentUser.getUsername(), 
                    currentUser.getExpenses().get(currentUser.getExpenses().size() - 1));

                sendJSON(exchange, 200, "{\"message\":\"Expense added successfully\"}");
            } catch (Exception e) {
                sendJSON(exchange, 500, "{\"error\":\"" + e.getMessage() + "\"}");
            }
        }
    }

    // Get Transactions Handler
    private class GetTransactionsHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (currentUser == null) {
                sendJSON(exchange, 401, "{\"error\":\"Not logged in\"}");
                return;
            }

            try {
                StringBuilder json = new StringBuilder();
                json.append("{\"transactions\":[");

                List<String> items = new ArrayList<>();
                
                for (Income income : currentUser.getIncomes()) {
                    StringBuilder item = new StringBuilder();
                    item.append("{");
                    item.append("\"type\":\"income\",");
                    item.append("\"id\":").append(income.getIncomeId()).append(",");
                    item.append("\"amount\":").append(income.getAmount()).append(",");
                    item.append("\"source\":\"").append(income.getSource()).append("\",");
                    item.append("\"date\":\"").append(income.getDate().toString()).append("\",");
                    item.append("\"description\":\"").append(escapeJSON(income.getDescription())).append("\"");
                    item.append("}");
                    items.add(item.toString());
                }

                for (Expense expense : currentUser.getExpenses()) {
                    StringBuilder item = new StringBuilder();
                    item.append("{");
                    item.append("\"type\":\"expense\",");
                    item.append("\"id\":").append(expense.getExpenseId()).append(",");
                    item.append("\"amount\":").append(expense.getAmount()).append(",");
                    item.append("\"category\":\"").append(expense.getCategory()).append("\",");
                    item.append("\"date\":\"").append(expense.getDate().toString()).append("\",");
                    item.append("\"description\":\"").append(escapeJSON(expense.getDescription())).append("\"");
                    item.append("}");
                    items.add(item.toString());
                }

                json.append(String.join(",", items));
                json.append("]}");

                sendJSON(exchange, 200, json.toString());
            } catch (Exception e) {
                sendJSON(exchange, 500, "{\"error\":\"" + e.getMessage() + "\"}");
            }
        }
    }

    // Monthly Report Handler
    private class MonthlyReportHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (currentUser == null) {
                sendJSON(exchange, 401, "{\"error\":\"Not logged in\"}");
                return;
            }

            try {
                String report = financeManager.generateMonthlyReport(YearMonth.now());
                String escapedReport = escapeJSON(report);
                sendJSON(exchange, 200, "{\"report\":\"" + escapedReport + "\"}");
            } catch (Exception e) {
                sendJSON(exchange, 500, "{\"error\":\"" + e.getMessage() + "\"}");
            }
        }
    }

    // Budget Handler
    private class BudgetHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (currentUser == null) {
                sendJSON(exchange, 401, "{\"error\":\"Not logged in\"}");
                return;
            }

            try {
                if ("GET".equals(exchange.getRequestMethod())) {
                    double budgetLimit = financeManager.getMonthlyBudgetLimit();
                    double currentSpending = financeManager.getMonthlyExpense(YearMonth.now());
                    double remaining = budgetLimit - currentSpending;
                    
                    StringBuilder json = new StringBuilder();
                    json.append("{");
                    json.append("\"budgetLimit\":").append(budgetLimit).append(",");
                    json.append("\"currentSpending\":").append(currentSpending).append(",");
                    json.append("\"remaining\":").append(remaining).append(",");
                    json.append("\"exceeded\":").append(financeManager.isMonthlyBudgetExceeded());
                    json.append("}");
                    
                    sendJSON(exchange, 200, json.toString());
                } else if ("POST".equals(exchange.getRequestMethod())) {
                    Map<String, String> json = parseJSON(exchange);
                    double limit = Double.parseDouble(json.get("limit"));
                    financeManager.setMonthlyBudgetLimit(limit);
                    sendJSON(exchange, 200, "{\"message\":\"Budget updated\"}");
                } else {
                    sendResponse(exchange, 405, "Method not allowed");
                }
            } catch (Exception e) {
                sendJSON(exchange, 500, "{\"error\":\"" + e.getMessage() + "\"}");
            }
        }
    }

    // Edit Expense Handler
    private class EditExpenseHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (currentUser == null) {
                sendJSON(exchange, 401, "{\"error\":\"Not logged in\"}");
                return;
            }

            try {
                Map<String, String> json = parseJSON(exchange);
                int expenseId = Integer.parseInt(json.get("expenseId"));
                double newAmount = Double.parseDouble(json.get("amount"));
                String newCategory = json.get("category");
                String newDescription = json.getOrDefault("description", "");

                financeManager.editExpense(expenseId, newAmount, newCategory, newDescription);
                sendJSON(exchange, 200, "{\"message\":\"Expense updated\"}");
            } catch (Exception e) {
                sendJSON(exchange, 500, "{\"error\":\"" + e.getMessage() + "\"}");
            }
        }
    }

    // Delete Expense Handler
    private class DeleteExpenseHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (currentUser == null) {
                sendJSON(exchange, 401, "{\"error\":\"Not logged in\"}");
                return;
            }

            try {
                Map<String, String> json = parseJSON(exchange);
                int expenseId = Integer.parseInt(json.get("expenseId"));
                financeManager.deleteExpense(expenseId);
                sendJSON(exchange, 200, "{\"message\":\"Expense deleted\"}");
            } catch (Exception e) {
                sendJSON(exchange, 500, "{\"error\":\"" + e.getMessage() + "\"}");
            }
        }
    }

    // Search Handler
    private class SearchHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (currentUser == null) {
                sendJSON(exchange, 401, "{\"error\":\"Not logged in\"}");
                return;
            }

            try {
                Map<String, String> json = parseJSON(exchange);
                String type = json.get("type");
                StringBuilder response = new StringBuilder();
                response.append("{\"results\":[");

                if ("category".equals(type)) {
                    String category = json.get("category");
                    List<Expense> expenses = financeManager.searchByCategory(category);
                    List<String> items = new ArrayList<>();
                    for (Expense e : expenses) {
                        StringBuilder item = new StringBuilder();
                        item.append("{");
                        item.append("\"type\":\"expense\",");
                        item.append("\"amount\":").append(e.getAmount()).append(",");
                        item.append("\"category\":\"").append(e.getCategory()).append("\",");
                        item.append("\"date\":\"").append(e.getDate().toString()).append("\"");
                        item.append("}");
                        items.add(item.toString());
                    }
                    response.append(String.join(",", items));
                }

                response.append("]}");
                sendJSON(exchange, 200, response.toString());
            } catch (Exception e) {
                sendJSON(exchange, 500, "{\"error\":\"" + e.getMessage() + "\"}");
            }
        }
    }

    // Category Breakdown Handler
    private class CategoryBreakdownHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (currentUser == null) {
                sendJSON(exchange, 401, "{\"error\":\"Not logged in\"}");
                return;
            }

            try {
                Map<String, Double> breakdown = financeManager.getCategoryWiseBreakdown();
                StringBuilder json = new StringBuilder();
                json.append("{");

                List<String> items = new ArrayList<>();
                for (String category : breakdown.keySet()) {
                    items.add("\"" + category + "\":" + breakdown.get(category));
                }
                json.append(String.join(",", items));

                json.append("}");
                sendJSON(exchange, 200, json.toString());
            } catch (Exception e) {
                sendJSON(exchange, 500, "{\"error\":\"" + e.getMessage() + "\"}");
            }
        }
    }

    // Helper methods
    private Map<String, String> parseJSON(HttpExchange exchange) throws IOException {
        InputStream is = exchange.getRequestBody();
        String body = new String(is.readAllBytes(), StandardCharsets.UTF_8);
        
        Map<String, String> map = new HashMap<>();
        // Simple JSON parser
        body = body.trim();
        if (body.startsWith("{") && body.endsWith("}")) {
            body = body.substring(1, body.length() - 1);
            String[] pairs = body.split(",\"");
            for (String pair : pairs) {
                pair = pair.replace("\"", "");
                int colonIdx = pair.indexOf(":");
                if (colonIdx > 0) {
                    String key = pair.substring(0, colonIdx).trim();
                    String value = pair.substring(colonIdx + 1).trim();
                    map.put(key, value);
                }
            }
        }
        return map;
    }

    private String escapeJSON(String str) {
        if (str == null) return "";
        return str.replace("\\", "\\\\")
                  .replace("\"", "\\\"")
                  .replace("\n", "\\n")
                  .replace("\r", "\\r")
                  .replace("\t", "\\t");
    }

    private void sendJSON(HttpExchange exchange, int code, String json) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", "application/json");
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        exchange.sendResponseHeaders(code, json.length());
        exchange.getResponseBody().write(json.getBytes());
        exchange.close();
    }

    private void sendResponse(HttpExchange exchange, int code, String message) throws IOException {
        exchange.sendResponseHeaders(code, message.length());
        exchange.getResponseBody().write(message.getBytes());
        exchange.close();
    }

    public static void main(String[] args) throws IOException {
        WebServer server = new WebServer();
        server.start();
    }
}
