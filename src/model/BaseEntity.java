package model;

public abstract class BaseEntity {
    private int id;
    private String name;

    protected BaseEntity(int id, String name) {
        this.id = id;
        this.name = name;
    }

    //abstract methods
    public abstract String getType();
    public abstract String getDetails();

    //Concrete method
    public String basicInfo() {
        return id + ": " + name;
    }

    //Full encapsulation
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}