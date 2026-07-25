package ir.maktabsharif.warehouse.model;

public class Supplier extends BaseModel<Long> {
    private String companyName;
    private String phone;

    public Supplier(Long id, String companyName, String phone) {
        super(id);
        this.companyName = companyName;
        this.phone = phone;
    }

    public Supplier(String companyName, String phone) {
        this.companyName = companyName;
        this.phone = phone;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return String.format("""
                ID: %d | Company Name: %s | Phone: %s
                """, this.getId(), companyName, phone);
    }
}
