package isp.lab9.exercise1.services;

import lombok.AllArgsConstructor;
import lombok.Data;

import javax.swing.table.AbstractTableModel;
import java.math.BigDecimal;
import java.util.*;

@Data
@AllArgsConstructor
public class UserPortfolio extends AbstractTableModel {
    private BigDecimal cash;
    private Map<String, Integer> shares;

    public UserPortfolio() {
        this.cash = BigDecimal.valueOf(1000);
        this.shares = new TreeMap<>();
    }

    public void buyShares(String symbol, int quantity, BigDecimal stockPrice) {
        BigDecimal cost = stockPrice.multiply(BigDecimal.valueOf(quantity));
        if (cash.compareTo(cost) >= 0) {
            cash = cash.subtract(cost);
            shares.put(symbol, shares.getOrDefault(symbol, 0) + quantity);
            fireTableDataChanged(); // update UI
        } else {
            throw new IllegalArgumentException("Insufficient funds.");
        }
    }

    public void sellShares(String symbol, int quantity, BigDecimal stockPrice) {
        int owned = shares.getOrDefault(symbol, 0);
        if (owned >= quantity) {
            shares.put(symbol, owned - quantity);
            if (shares.get(symbol) == 0) shares.remove(symbol);
            cash = cash.add(stockPrice.multiply(BigDecimal.valueOf(quantity)));
            fireTableDataChanged(); // update UI
        } else {
            throw new IllegalArgumentException("Not enough shares to sell.");
        }
    }

    @Override
    public int getRowCount() {
        return shares.size();
    }

    @Override
    public int getColumnCount() {
        return 4; // Symbol, Quantity, Price/Unit, Total
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        List<String> symbols = new ArrayList<>(shares.keySet());
        String symbol = symbols.get(rowIndex);
        int quantity = shares.get(symbol);
        BigDecimal price = BigDecimal.ZERO;
        try {
            price=getStockPriceStatic(symbol);
        } catch (Exception ignored) {
        }

        return switch (columnIndex) {
            case 0 -> symbol;
            case 1 -> quantity;
            case 2 -> price;
            case 3 -> price.multiply(BigDecimal.valueOf(quantity));
            default -> null;
        };
    }
    public static BigDecimal getStockPriceStatic(String symbol) throws IOException {
        return new StockMarketQueryService().getStockPrice(symbol);
    }

    @Override
    public String getColumnName(int column) {
        return switch (column) {
            case 0 -> "Symbol";
            case 1 -> "Quantity";
            case 2 -> "Price per unit";
            case 3 -> "Total value";
            default -> "";
        };
    }
}
