package isp.lab9.exercise1.ui;

import isp.lab9.exercise1.services.UserPortfolio;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.util.Map;

public class PortfolioJPanel extends JPanel {
    private StockMarketJFrame mainFrame;

    public PortfolioJPanel(StockMarketJFrame mainFrame) {
        this.mainFrame = mainFrame;
        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        UserPortfolio portfolio = mainFrame.getPortfolio();
        Map<String, Integer> shares = portfolio.getShares();

        String[] columnNames = {"Symbol", "Quantity", "Price per Unit", "Total Value"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);

        for (Map.Entry<String, Integer> entry : shares.entrySet()) {
            String symbol = entry.getKey();
            int quantity = entry.getValue();

            try {
                BigDecimal pricePerUnit = mainFrame.getMarketService().getStockPrice(symbol);
                BigDecimal totalValue = pricePerUnit.multiply(BigDecimal.valueOf(quantity));
                tableModel.addRow(new Object[]{
                        symbol,
                        quantity,
                        pricePerUnit.toPlainString(),
                        totalValue.toPlainString()
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        JTable portfolioTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(portfolioTable);

        JLabel cashLabel = new JLabel("Available Cash: " + portfolio.getCash().toPlainString() + " $");
        cashLabel.setHorizontalAlignment(JLabel.CENTER);
        cashLabel.setFont(new Font("Arial", Font.BOLD, 16));

        add(scrollPane, BorderLayout.CENTER);
        add(cashLabel, BorderLayout.SOUTH);
    }
}
