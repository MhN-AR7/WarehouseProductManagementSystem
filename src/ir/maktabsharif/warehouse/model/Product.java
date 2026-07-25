package ir.maktabsharif.warehouse.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Product extends BaseModel<Long> {
    private String name;
    private BigDecimal price;
    private Integer quantity;

    public Product(Long id, String name, BigDecimal price, Integer quantity) {
        super(id);
        this.name = name;
        setPrice(price);
        this.quantity = quantity;
    }

    public Product(String name, BigDecimal price, Integer quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price.setScale(2, RoundingMode.HALF_UP);
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return String.format("""
                ID: %d | Name: %s | Price %s | Quantity: %d
                """, this.getId(), name, price.toString(), quantity);
    }
}
