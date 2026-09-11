package com.financemanager.ui;

import com.financemanager.model.Transaction;
import com.financemanager.model.TransactionType;
import com.financemanager.service.TransactionService;

import javax.swing.*;
import java.awt.*;
import java.time.YearMonth;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class DashboardPanel extends JPanel {

    private final TransactionService transactionService;

    private final JLabel balanceLabel = new JLabel();
    private final JLabel monthIncomeLabel = new JLabel();
    private final JLabel monthExpenseLabel = new JLabel();
    private final CategoryChartPanel chartPanel = new CategoryChartPanel();

    public DashboardPanel(TransactionService transactionService) {
        this.transactionService = transactionService;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel summaryPanel = new JPanel(new GridLayout(1, 3, 15, 0));
        summaryPanel.add(makeCard("Total Balance", balanceLabel));
        summaryPanel.add(makeCard("This Month's Income", monthIncomeLabel));
        summaryPanel.add(makeCard("This Month's Expense", monthExpenseLabel));

        add(summaryPanel, BorderLayout.NORTH);

        JPanel chartWrapper = new JPanel(new BorderLayout());
        chartWrapper.setBorder(BorderFactory.createTitledBorder("Spending by Category (this month)"));
        chartWrapper.add(chartPanel, BorderLayout.CENTER);
        add(chartWrapper, BorderLayout.CENTER);

        refresh();
    }

    private JPanel makeCard(String title, JLabel valueLabel) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(12, 12, 12, 12)));
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(titleLabel.getFont().deriveFont(Font.PLAIN, 12f));
        valueLabel.setFont(valueLabel.getFont().deriveFont(Font.BOLD, 20f));
        card.add(titleLabel);
        card.add(Box.createVerticalStrut(6));
        card.add(valueLabel);
        return card;
    }

    public void refresh() {
        String currentMonth = YearMonth.now().toString();
        List<Transaction> monthTransactions = transactionService.getTransactionsForMonth(currentMonth);

        double balance = transactionService.getBalance();
        double income = transactionService.getTotalIncome(monthTransactions);
        double expense = transactionService.getTotalExpense(monthTransactions);

        balanceLabel.setText(String.format("%.2f", balance));
        monthIncomeLabel.setText(String.format("%.2f", income));
        monthExpenseLabel.setText(String.format("%.2f", expense));

        Map<String, Double> categoryTotals = new LinkedHashMap<>();
        for (Transaction t : monthTransactions) {
            if (t.getType() == TransactionType.EXPENSE) {
                categoryTotals.merge(t.getCategory(), t.getAmount(), Double::sum);
            }
        }
        chartPanel.setData(categoryTotals);
        revalidate();
        repaint();
    }

    /**
     * Minimal custom-drawn bar chart, avoids pulling in a charting library
     * so the project has zero external runtime dependencies.
     */
    private static class CategoryChartPanel extends JPanel {
        private Map<String, Double> data = new LinkedHashMap<>();

        void setData(Map<String, Double> data) {
            this.data = data;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (data.isEmpty()) {
                g.drawString("No expenses recorded this month.", 20, 30);
                return;
            }

            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int width = getWidth();
            int height = getHeight();
            int padding = 40;
            int barGap = 20;
            int n = data.size();
            int barWidth = Math.max(30, (width - padding * 2 - barGap * (n - 1)) / Math.max(n, 1));

            double max = data.values().stream().mapToDouble(Double::doubleValue).max().orElse(1);

            int x = padding;
            int baseline = height - padding;

            Color barColor = new Color(66, 133, 244);

            for (Map.Entry<String, Double> entry : data.entrySet()) {
                double value = entry.getValue();
                int barHeight = (int) ((value / max) * (height - padding * 2));
                g2.setColor(barColor);
                g2.fillRect(x, baseline - barHeight, barWidth, barHeight);

                g2.setColor(Color.BLACK);
                g2.drawString(entry.getKey(), x, baseline + 15);
                g2.drawString(String.format("%.0f", value), x, baseline - barHeight - 5);

                x += barWidth + barGap;
            }
        }

        @Override
        public Dimension getPreferredSize() {
            return new Dimension(500, 300);
        }
    }
}
