package shop;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class Cart {
    private static final Map<String, BigDecimal> PRICES = Map.of("Pen", BigDecimal.valueOf(2), "Notebook", BigDecimal.valueOf(5), "Backpack", BigDecimal.valueOf(40), "Headphones", BigDecimal.valueOf(60));
    private final Map<String, Integer> items = new HashMap<>();
    private String code = "";
    public void add(String item, int quantity) {
        if (!PRICES.containsKey(item)) throw new IllegalArgumentException("Unknown item");
        if (quantity < 1) throw new IllegalArgumentException("Quantity must be at least 1");
        int next = items.getOrDefault(item, 0) + quantity;
        if (next > 10) throw new IllegalArgumentException("Maximum quantity is 10");
        items.put(item, next);

    }
    public void remove(String item) {
        items.remove(item);

    }
    public int quantityOf(String item) {
        return items.getOrDefault(item, 0);

    }
    public BigDecimal subtotal() {
        return items.entrySet().stream().map(e -> PRICES.get(e.getKey()).multiply(BigDecimal.valueOf(e.getValue()))).reduce(BigDecimal.ZERO, BigDecimal::add);

    }
    public void applyCode(String code) {
        if (!"SAVE10".equals(code) && !"SAVE20".equals(code)) throw new IllegalArgumentException("Invalid code");
        this.code = code;

    }
    public BigDecimal discountedSubtotal() {
        BigDecimal amount = subtotal();
        if ("SAVE10".equals(code)) return amount.multiply(new BigDecimal("0.90"));
        if ("SAVE20".equals(code) && amount.compareTo(new BigDecimal("100")) >= 0) return amount.multiply(new BigDecimal("0.80"));
        return amount;
    }
    public BigDecimal shipping() { return items.isEmpty() || discountedSubtotal().compareTo(new BigDecimal("50")) >= 0 ? BigDecimal.ZERO : new BigDecimal("5"); }
    public BigDecimal total() { return discountedSubtotal().add(shipping()); }
}