package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class Multiplex {
    private final String id;
    private String name;
    private String location;
    private String city;

    public Multiplex(String name, String location, String city) {
        this.id = IDGenerator.generateID();
        this.name = name;
        this.location = location;
        this.city = city;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public String getCity() { return city; }
}
