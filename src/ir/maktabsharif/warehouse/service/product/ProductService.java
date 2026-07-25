package ir.maktabsharif.warehouse.service.product;

import ir.maktabsharif.warehouse.model.Product;
import ir.maktabsharif.warehouse.service.GenericService;

import java.math.BigDecimal;
import java.util.List;

public interface ProductService extends GenericService<Product, Long> {
    List<Product> getProductsQuantityBelow(Integer belowNum);
    Long getNumberOfProducts();
    BigDecimal getAverageProductPrice();
    List<Product> getMostExpensiveProducts();
}
