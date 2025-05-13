package isp.lab9.exercise1.ui;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.logging.Level;
import java.util.logging.Logger;

public class BuyJPanel extends JPanel {
    private StockMarketJFrame mainFrame;
    private JTextField availableFundsTextField;

    public BuyJPanel(StockMarketJFrame mainFrame) {
        this.mainFrame = mainFrame;
        initComponents();
    }

    private void initComponents() {
        setLayout(new GridLayout(2, 2));

        JPanel buyPanel = new JPanel();
        buyPanel.setLayout(new GridLayout(10, 2));

        JLabel availableFundsLabel = new JLabel("Available funds:");
        availableFundsTextField = new JTextField(getCashAsString());
        availableFundsTextField.setEditable(false);

        JLabel symbolLabel = new JLabel("Symbol:");
        JComboBox<String> symbolComboBox = new JComboBox<>();
        symbolComboBox.setModel(new DefaultComboBoxModel(mainFrame.getMarketService().getSymbols()));

        JLabel quantityLabel = new JLabel("Quantity:");
        JTextField quantityTextField = new JTextField();

        JLabel costLabel = new JLabel("Total cost:");
        JTextField costTextField = new JTextField();
        costTextField.setEditable(false);

        JButton buyButton = new JButton("Buy");
        buyButton.addActionListener(e -> buyShares(symbolComboBox, quantityTextField, costTextField));

        JButton costButton = new JButton("Get cost");
        costButton.addActionListener(e ->
                calculateTotalCostActionPerformed(symbolComboBox, quantityTextField, costTextField));

        // Layout
        buyPanel.add(availableFundsLabel);
        buyPanel.add(availableFundsTextField);
        buyPanel.add(new JPanel()); // empty
        buyPanel.add(new JPanel()); // empty
        buyPanel.add(symbolLabel);
        buyPanel.add(symbolComboBox);
        buyPanel.add(new JPanel());
        buyPanel.add(new JPanel());
        buyPanel.add(quantityLabel);
        buyPanel.add(quantityTextField);
        buyPanel.add(new JPanel());
        buyPanel.add(new JPanel());
        buyPanel.add(costLabel);
        buyPanel.add(costTextField);
        buyPanel.add(new JPanel());
        buyPanel.add(new JPanel());
        buyPanel.add(costButton);
        buyPanel.add(buyButton);
        add(buyPanel);
        add(new JPanel());
        add(new JPanel());
        add(new JPanel());
    }

    private void buyShares(JComboBox<String> symbolComboBox,
                           JTextField quantityTextField,
                           JTextField totalCostTextField) {
        try {
            String symbol = (String) symbolComboBox.getSelectedItem();
            BigDecimal stockPrice = mainFrame.getMarketService().getStockPrice(symbol);

            int quantity = Integer.parseInt(quantityTextField.getText());
            BigDecimal totalCost = stockPrice.multiply(new BigDecimal(quantity));

            // Verifică dacă ai destui bani
            BigDecimal cash = mainFrame.getPortfolio().getCash();
            if (cash.compareTo(totalCost) >= 0) {
                mainFrame.getPortfolio().buyShares(symbol, quantity, stockPrice); // Asigură-te că metoda se numește `buy`

                // Actualizează afișajul fondurilor
                availableFundsTextField.setText(getCashAsString());

                JOptionPane.showMessageDialog(this,
                        "You successfully bought " + quantity + " shares of " + symbol + ".",
                        "Purchase Successful",
                        JOptionPane.INFORMATION_MESSAGE);

                quantityTextField.setText("");
                totalCostTextField.setText("");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Insufficient funds for this transaction!",
                        "Transaction Error",
                        JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException ex) {
            totalCostTextField.setText("Invalid quantity value!");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    "Error fetching stock price: " + ex.getMessage(),
                    "Network Error",
                    JOptionPane.ERROR_MESSAGE);
            Logger.getLogger(StockMarketJFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void calculateTotalCostActionPerformed(JComboBox<String> symbolComboBox,
                                                   JTextField quantityTextField,
                                                   JTextField totalCostTextField) {
        try {
            String symbol = (String) symbolComboBox.getSelectedItem();
            BigDecimal stockPrice = mainFrame.getMarketService().getStockPrice(symbol);

            try {
                int quantity = Integer.parseInt(quantityTextField.getText());
                DecimalFormat formatter = new DecimalFormat("#,##0.##");
                totalCostTextField.setText(
                        formatter.format(stockPrice.multiply(new BigDecimal(quantity))));
            } catch (NumberFormatException e) {
                totalCostTextField.setText("Invalid quantity value!");
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            Logger.getLogger(StockMarketJFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private String getCashAsString() {
        return mainFrame.getPortfolio().getCash().toPlainString() + " $";
    }
}
