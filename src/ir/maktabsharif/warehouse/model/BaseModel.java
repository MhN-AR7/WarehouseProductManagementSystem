package ir.maktabsharif.warehouse.model;

public abstract class BaseModel<ID> {
    private ID id;

    public BaseModel(ID id) {
        this.id = id;
    }

    public BaseModel() {
    }

    public ID getId() {
        return id;
    }

    public void setId(ID id) {
        this.id = id;
    }
}
