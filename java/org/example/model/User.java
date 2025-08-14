package org.example.model;

public class User {
    private final String id;
    private String name;
    private String email;
    private String phone;

    public User(String name, String email, String phone) {
        this.id = IDGenerator.generateID();
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
}
