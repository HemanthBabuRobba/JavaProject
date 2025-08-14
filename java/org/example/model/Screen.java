package org.example.model;

public class Screen {
    private final String id;
    private String name;
    private Multiplex multiplex;
    private int capacity;

    public Screen(String name, Multiplex multiplex, int capacity) {
        this.id = IDGenerator.generateID();
        this.name = name;
        this.multiplex = multiplex;
        this.capacity = capacity;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public Multiplex getMultiplex() { return multiplex; }
    public int getCapacity() { return capacity; }
}
