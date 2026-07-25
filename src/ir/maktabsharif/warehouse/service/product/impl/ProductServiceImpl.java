package ir.maktabsharif.warehouse.service.product.impl;

import ir.maktabsharif.warehouse.exception.InvalidDataException;
import ir.maktabsharif.warehouse.exception.ProductNotFoundException;
import ir.maktabsharif.warehouse.model.Product;
import ir.maktabsharif.warehouse.repository.product.ProductRepo;
import ir.maktabsharif.warehouse.repository.product.impl.ProductRepoImpl;
import ir.maktabsharif.warehouse.service.product.ProductService;
import ir.maktabsharif.warehouse.util.Rule;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public class ProductServiceImpl implements ProductService {
    private final ProductRepo productRepo = new ProductRepoImpl();

    @Override
    public Long register(Product product) {
        validateData(product);

        return productRepo.insert(product);
    }

    @Override
    public Product getById(Long id) {
        Rule.check(
                id <= 0,
                InvalidDataException::new,
                "ID Must be Positive!"
        );

        return productRepo.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product Not Found!"));
    }

    @Override
    public List<Product> getAll() {
        List<Product> products = productRepo.findAll();

        if (products.isEmpty()) throw new ProductNotFoundException("Product List is Empty!");
        return products;
    }

    @Override
    public Product change(Product product) {
        validateData(product);

        Rule.check(
                !productRepo.update(product),
                ProductNotFoundException::new,
                "Product Not Found!"
        );

        return productRepo.findById(product.getId())
                .orElseThrow(() -> new ProductNotFoundException("Product Not Found!"));
    }

    @Override
    public Long delete(Long id) {
        Rule.check(
                id <= 0,
                InvalidDataException::new,
                "ID Must be Positive!"
        );

        Rule.check(
                !productRepo.delete(id),
                ProductNotFoundException::new,
                "Product Not Found!"
        );

        return id;
    }

    @Override
    public List<Product> getProductsQuantityBelow(Integer belowNum) {
        Rule.check(
                belowNum <= 0,
                InvalidDataException::new,
                "Quantity Number Must be Positive!"
        );

        List<Product> products = productRepo.findProductsQuantityBelow(belowNum);

        if (products.isEmpty()) throw new ProductNotFoundException("List of Products with Quantity Below " + belowNum + " is Empty!");
        return products;
    }

    @Override
    public Long getNumberOfProducts() {
        return productRepo.findAll().stream()
                .count();
    }

    @Override
    public BigDecimal getAverageProductPrice() {
        List<Product> products = productRepo.findAll();

        double average =  products.stream()
                .map(Product::getPrice)
                .mapToDouble(BigDecimal::doubleValue)
                .average()
                .orElse(0);

        return BigDecimal.valueOf(average).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public List<Product> getMostExpensiveProducts() {
        List<Product> products = productRepo.findAll();

        BigDecimal maxPrice = products.stream()
                .map(Product::getPrice)
                .max(BigDecimal::compareTo)
                .orElseThrow(() -> new ProductNotFoundException("Most Expensive Products Couldn't Find!"));

        return products.stream()
                .filter(p -> p.getPrice().compareTo(maxPrice) == 0)
                .toList();
    }

    @Override
    public void validateData(Product product) {
        Rule.check(
                product.getName() == null || product.getName().isBlank(),
                InvalidDataException::new,
                "Product Name Cannot be Null or Empty!"
        );

        Rule.check(
                product.getPrice().compareTo(BigDecimal.ZERO) < 0,
                InvalidDataException::new,
                "Price Cannot be Negative!"
        );

        Rule.check(
                product.getQuantity() < 0,
                InvalidDataException::new,
                "Quantity Cannot be Negative!"
        );
    }
}
