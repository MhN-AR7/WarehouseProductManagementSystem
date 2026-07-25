package ir.maktabsharif.warehouse.repository.product;

import ir.maktabsharif.warehouse.exception.DatabaseRepoException;
import ir.maktabsharif.warehouse.model.Product;
import ir.maktabsharif.warehouse.repository.GenericRepo;

import java.util.List;

public interface ProductRepo extends GenericRepo<Product, Long> {
    List<Product> findProductsQuantityBelow(Integer belowNum) throws DatabaseRepoException;
}
