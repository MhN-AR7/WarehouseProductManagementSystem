package ir.maktabsharif.warehouse.service.impl;

import ir.maktabsharif.warehouse.model.BaseModel;
import ir.maktabsharif.warehouse.service.GenericService;

import java.util.List;

public class GenericServiceImpl<TYPE extends BaseModel<ID>, ID> implements GenericService<TYPE, ID> {
    @Override
    public ID register(TYPE t) {
        return null;
    }

    @Override
    public TYPE getById(ID id) {
        return null;
    }

    @Override
    public List<TYPE> getAll() {
        return List.of();
    }

    @Override
    public TYPE change(TYPE t) {
        return null;
    }

    @Override
    public void delete(ID id) {

    }


}
