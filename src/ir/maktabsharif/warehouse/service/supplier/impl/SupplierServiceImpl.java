package ir.maktabsharif.warehouse.service.supplier.impl;

import ir.maktabsharif.warehouse.exception.InvalidDataException;
import ir.maktabsharif.warehouse.exception.SupplierNotFoundException;
import ir.maktabsharif.warehouse.model.Supplier;
import ir.maktabsharif.warehouse.repository.supplier.SupplierRepo;
import ir.maktabsharif.warehouse.repository.supplier.impl.SupplierRepoImpl;
import ir.maktabsharif.warehouse.service.supplier.SupplierService;
import ir.maktabsharif.warehouse.util.Rule;

import java.util.List;

public class SupplierServiceImpl implements SupplierService {
    SupplierRepo supplierRepo = new SupplierRepoImpl();

    @Override
    public Long register(Supplier supplier) {
        validateData(supplier);

        return supplierRepo.insert(supplier);
    }

    @Override
    public Supplier getById(Long id) {
        Rule.check(
                id <= 0,
                InvalidDataException::new,
                "ID Must be Positive!"
        );

        return supplierRepo.findById(id)
                .orElseThrow(() -> new SupplierNotFoundException("Supplier Not Found!"));
    }

    @Override
    public List<Supplier> getAll() {
        List<Supplier> suppliers = supplierRepo.findAll();

        if (suppliers.isEmpty()) throw new SupplierNotFoundException("Supplier List is Empty!");
        return suppliers;
    }

    @Override
    public Supplier change(Supplier supplier) {
        validateData(supplier);

        Rule.check(
                !supplierRepo.update(supplier),
                SupplierNotFoundException::new,
                "Supplier Not Found!"
        );

        return supplierRepo.findById(supplier.getId())
                .orElseThrow(() -> new SupplierNotFoundException("Supplier Not Found!"));
    }

    @Override
    public Long delete(Long id) {
        Rule.check(
                id <= 0,
                InvalidDataException::new,
                "ID Must be Positive!"
        );

        Rule.check(
                !supplierRepo.delete(id),
                SupplierNotFoundException::new,
                "Supplier Not Found!"
        );

        return id;
    }

    @Override
    public void validateData(Supplier supplier) {
        Rule.check(
                supplier.getCompanyName() == null || supplier.getCompanyName().isBlank(),
                InvalidDataException::new,
                "Supplier's Company Name Cannot be Null or Empty!"
        );

        Rule.check(
                supplier.getPhone() == null || supplier.getPhone().isBlank(),
                InvalidDataException::new,
                "Supplier's Phone Number Cannot be Null or Empty!"
        );
    }
}
