package ir.maktabsharif.warehouse.repository.impl;

import ir.maktabsharif.warehouse.exception.DatabaseRepoException;
import ir.maktabsharif.warehouse.model.BaseModel;
import ir.maktabsharif.warehouse.repository.GenericRepo;
import ir.maktabsharif.warehouse.util.DatabaseConfig;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public abstract class GenericRepoImpl<TYPE extends BaseModel<ID>, ID> implements GenericRepo<TYPE, ID> {
    @Override
    public ID insert(TYPE t) throws DatabaseRepoException {
        try (
                PreparedStatement ps = DatabaseConfig.getConnection().prepareStatement(
                        "INSERT INTO " + this.getTableName() + this.getColumnsName() + " VALUES " + this.getColumnCountQuestionMark(),
                        Statement.RETURN_GENERATED_KEYS
                )
        ) {
            fillPreparedStatement(ps, t);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                return (ID) rs.getObject("id");
            }
        }
        catch (SQLException e) {
            throw new DatabaseRepoException("Insert to Database Failed: " + e.getMessage());
        }
    }

    @Override
    public Optional<TYPE> findById(ID id) throws DatabaseRepoException {
        try (
                PreparedStatement ps = DatabaseConfig.getConnection().prepareStatement(
                        "SELECT * FROM " + this.getTableName() + " WHERE id = ?"
                )
        ) {
            ps.setObject(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapResultSetToEntity(rs));
                else return Optional.empty();
            }
        }
        catch (SQLException e) {
            throw new DatabaseRepoException("Find By ID From Database Failed: " + e.getMessage());
        }
    }

    @Override
    public List<TYPE> findAll() throws DatabaseRepoException {
        try (
                PreparedStatement ps = DatabaseConfig.getConnection().prepareStatement(
                        "SELECT * FROM " + this.getTableName()
                );
                ResultSet rs = ps.executeQuery();
        ) {
            List<TYPE> types = new ArrayList<>();
            while (rs.next()) {
                types.add(
                        mapResultSetToEntity(rs)
                );
            }

            return types;
        }
        catch (SQLException e) {
            throw new DatabaseRepoException("Find All From Database Failed: " + e.getMessage());
        }
    }

    @Override
    public boolean update(TYPE t) throws DatabaseRepoException {
        try (
                PreparedStatement ps = DatabaseConfig.getConnection().prepareStatement(
                        "UPDATE " + this.getTableName() + " SET " + this.getColumnNamesForUpdate() + " WHERE id = ?"
                )
        ) {
            fillPreparedStatementForUpdate(ps, t);
            int rowsAffected = ps.executeUpdate();

            return !(rowsAffected == 0);
        }
        catch (SQLException e) {
            throw new DatabaseRepoException("Update Database Failed: " + e.getMessage());
        }
    }

    @Override
    public boolean delete(ID id) throws DatabaseRepoException {
        try (
                PreparedStatement ps = DatabaseConfig.getConnection().prepareStatement(
                        "DELETE FROM " + this.getTableName() + " WHERE id = ?"
                )
        ) {
            ps.setObject(1, id);
            int rowsAffected = ps.executeUpdate();

            return !(rowsAffected == 0);
        }
        catch (SQLException e) {
            throw new DatabaseRepoException("Delete From Database Failed: " + e.getMessage());
        }
    }

    public abstract String getTableName();
    public abstract String getColumnsName();
    public abstract String getColumnCountQuestionMark();
    public abstract void fillPreparedStatement(PreparedStatement ps, TYPE t) throws DatabaseRepoException;
    public abstract String getColumnNamesForUpdate();
    public abstract void fillPreparedStatementForUpdate(PreparedStatement ps, TYPE t) throws DatabaseRepoException;
    public abstract TYPE mapResultSetToEntity(ResultSet rs) throws DatabaseRepoException;
}
