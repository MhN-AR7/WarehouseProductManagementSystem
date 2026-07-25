package ir.maktabsharif.warehouse.service;

import ir.maktabsharif.warehouse.model.BaseModel;

import java.util.List;

public interface GenericService<TYPE extends BaseModel<ID>, ID> {
    ID register(TYPE t) ;
    TYPE getById(ID id);
    List<TYPE> getAll();
    TYPE change(TYPE t);
    ID delete(ID id);
    void validateData(TYPE t);
}
