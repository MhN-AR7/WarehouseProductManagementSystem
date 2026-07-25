package ir.maktabsharif.warehouse.repository;

import ir.maktabsharif.warehouse.exception.DatabaseRepoException;
import ir.maktabsharif.warehouse.model.BaseModel;

import java.util.List;
import java.util.Optional;

public interface GenericRepo<TYPE extends BaseModel<ID>, ID> {
    ID insert(TYPE t);
    Optional<TYPE> findById(ID id);
    List<TYPE> findAll();
    boolean update(TYPE t);
    boolean delete(ID id);
}
