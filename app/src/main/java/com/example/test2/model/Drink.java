package com.example.test2.model;

import com.google.gson.annotations.SerializedName;

public class Drink {
    @SerializedName("id")
    private int id;

    @SerializedName("name")
    private String name;

    @SerializedName("description")
    private String description;

    @SerializedName("strength")
    private String strength;

    public Drink() {}

    public Drink(int id, String name, String description, String strength) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.strength = strength;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getStrength() { return strength; }
    public void setStrength(String strength) { this.strength = strength; }
}
