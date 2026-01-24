
package model;

public class Customer extends BaseEntity implements Validatable {
    private String email;
    private String phone;

    public Customer(int id, String name, String email, String phone) {
        super(id, name);
        this.email = email;
        this.phone = phone;
    }

    public String getEmail() { return email; }
    public String getPhone() { return phone; }

    @Override
    public String getEntityDetails() {
        return "Customer: " + name + ", Email: " + email;
    }

    @Override
    public String getTableName() { return "customers"; }

    @Override
    public boolean validate() {
        return email != null && email.contains("@");
    }
}