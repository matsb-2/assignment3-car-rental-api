package model;


public abstract class BaseEntity {

    private int id;
    private String name;

    public BaseEntity(int id, String name) {
        this.id = id;
        this.name = name;
    }


    public void printSystemLog() {
        System.out.println("[LOG] Entity: " + name + " (ID: " + id + ") | Type: " + getEntityType());
    }




    public abstract String getDetails();


    public abstract String getEntityType();


    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}