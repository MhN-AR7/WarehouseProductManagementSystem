package ir.maktabsharif.warehouse.repository;

import ir.maktabsharif.warehouse.exception.DatabaseRepoException;
import ir.maktabsharif.warehouse.model.BaseModel;

import java.util.List;
import java.util.Optional;

public interface GenericRepo<TYPE extends BaseModel<ID>, ID> {
    ID insert(TYPE t) throws DatabaseRepoException;
    Optional<TYPE> findById(ID id) throws DatabaseRepoException;
    List<TYPE> findAll() throws DatabaseRepoException;
    boolean update(TYPE t) throws DatabaseRepoException;
    boolean delete(ID id) throws DatabaseRepoException;
}
