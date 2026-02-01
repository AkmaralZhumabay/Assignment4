package model;
import interfaces.Printable;

public class Student extends BaseEntity implements Printable {
    private String email;
    private Address address; // composition

    public Student(int id, String name, String email, Address address) {
        super(id, name);
        this.email = email;
        this.address = address;
    }

    @Override
    public String getType() { return "Student"; }

    @Override
    public String getDetails() {
        return getName() + " (" + email + ")" + (address != null ? " | " + address : "");
    }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }

    @Override
    public String toPrintString() {
        return getDetails();
    }
}