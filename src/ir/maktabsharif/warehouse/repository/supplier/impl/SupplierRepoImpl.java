package ir.maktabsharif.warehouse.repository.supplier.impl;

import ir.maktabsharif.warehouse.exception.DatabaseRepoException;
import ir.maktabsharif.warehouse.model.Supplier;
import ir.maktabsharif.warehouse.repository.impl.GenericRepoImpl;
import ir.maktabsharif.warehouse.repository.supplier.SupplierRepo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SupplierRepoImpl extends GenericRepoImpl<Supplier, Long> implements SupplierRepo {
    @Override
    public String getTableName() {
        return "suppliers ";
    }

    @Override
    public String getColumnsName() {
        return "(company_name, phone)";
    }

    @Override
    public String getColumnCountQuestionMark() {
        return "(?,?)";
    }

    @Override
    public void fillPreparedStatement(PreparedStatement ps, Supplier supplier) throws DatabaseRepoException {
        try {
            ps.setString(1, supplier.getCompanyName());
            ps.setString(2, supplier.getPhone());
        }
        catch (SQLException e) {
            throw new DatabaseRepoException("Fill Prepared Statement Failed: " + e.getMessage());
        }
    }

    @Override
    public String getColumnNamesForUpdate() {
        return " company_name = ?, phone = ? ";
    }

    @Override
    public void fillPreparedStatementForUpdate(PreparedStatement ps, Supplier supplier) throws DatabaseRepoException {
        try {
            ps.setString(1, supplier.getCompanyName());
            ps.setString(2, supplier.getPhone());
            ps.setLong(3, supplier.getId());
        }
        catch (SQLException e) {
            throw new DatabaseRepoException("Fill Prepared Statement for Update Failed: " + e.getMessage());
        }
    }

    @Override
    public Supplier mapResultSetToEntity(ResultSet rs) throws DatabaseRepoException {
        try {
            return new Supplier(
                    rs.getLong(1),
                    rs.getString(2),
                    rs.getString(3)
            );
        }
        catch (SQLException e) {
            throw new DatabaseRepoException("Map Result Set to Entity Failed: " + e.getMessage());
        }
    }
}
