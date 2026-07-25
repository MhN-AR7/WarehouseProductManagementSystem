package ir.maktabsharif.warehouse.repository.product.impl;

import ir.maktabsharif.warehouse.exception.DatabaseRepoException;
import ir.maktabsharif.warehouse.model.Product;
import ir.maktabsharif.warehouse.repository.impl.GenericRepoImpl;
import ir.maktabsharif.warehouse.repository.product.ProductRepo;
import ir.maktabsharif.warehouse.util.DatabaseConfig;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductRepoImpl extends GenericRepoImpl<Product, Long> implements ProductRepo {
    @Override
    public String getTableName() {
        return "products ";
    }

    @Override
    public String getColumnsName() {
        return "(name, price, quantity)";
    }

    @Override
    public String getColumnCountQuestionMark() {
        return "(?,?,?)";
    }

    @Override
    public void fillPreparedStatement(PreparedStatement ps, Product product) throws DatabaseRepoException {
        try {
            ps.setString(1, product.getName());
            ps.setBigDecimal(2, product.getPrice());
            ps.setInt(3, product.getQuantity());
        }
        catch (SQLException e) {
            throw new DatabaseRepoException("Fill Prepared Statement Failed: " + e.getMessage());
        }
    }

    @Override
    public String getColumnNamesForUpdate() {
        return " name = ?, price = ?, quantity = ? ";
    }

    @Override
    public void fillPreparedStatementForUpdate(PreparedStatement ps, Product product) throws DatabaseRepoException {
        try {
            ps.setString(1, product.getName());
            ps.setBigDecimal(2, product.getPrice());
            ps.setInt(3, product.getQuantity());
            ps.setLong(4, product.getId());
        }
        catch (SQLException e) {
            throw new DatabaseRepoException("Fill Prepared Statement for Update Failed: " + e.getMessage());
        }
    }

    @Override
    public Product mapResultSetToEntity(ResultSet rs) throws DatabaseRepoException {
        try {
            return new Product(
                    rs.getLong(1),
                    rs.getString(2),
                    rs.getBigDecimal(3),
                    rs.getInt(4)
            );
        }
        catch (SQLException e) {
            throw new DatabaseRepoException("Map Result Set to Entity Failed: " + e.getMessage());
        }
    }

    @Override
    public List<Product> findProductsQuantityBelow(Integer belowNum) throws DatabaseRepoException {
        try (
                PreparedStatement ps = DatabaseConfig.getConnection().prepareStatement(
                        "SELECT * FROM products WHERE quantity < ?"
                )
        ) {
            ps.setInt(1, belowNum);
            try (ResultSet rs = ps.executeQuery()) {
                List<Product> products = new ArrayList<>();
                while (rs.next()) {
                    products.add(
                            mapResultSetToEntity(rs)
                    );
                }

                return products;
            }
        }
        catch (SQLException e) {
            throw new DatabaseRepoException("Find Products Quantity Below From Database Failed: " + e.getMessage());
        }
    }
}
