package model;

public class Customer extends BaseEntity {
    private String email;
    private String phone;


    public Customer(int id, String name, String email, String phone) {
        super(id, name);
        this.email = email;
        this.phone = phone;
    }

    @Override
    public String getDetails() {
        return "Customer: " + getName() + " | Email: " + email + " | Phone: " + phone;
    }

    @Override
    public String getEntityType() {
        return "User";
    }


    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}