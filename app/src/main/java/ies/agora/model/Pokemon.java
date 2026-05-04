package ies.agora.model;

import java.io.Serializable;

public class Pokemon implements Serializable {
    private int id;
    private String name;
    private int imageRes;
    private String type1;
    private String type2;
    private String description;
    private int generation;
    private boolean isInTeam;

    public Pokemon(int id, String name, int imageRes, String type1, String type2, String description, int generation) {
        this.id = id;
        this.name = name;
        this.imageRes = imageRes;
        this.type1 = type1;
        this.type2 = type2;
        this.description = description;
        this.generation = generation;
        this.isInTeam = false;
    }

    // Getters y Setters
    public int getId() { return id; }
    public String getName() { return name; }
    public int getImageRes() { return imageRes; }
    public String getType1() { return type1; }
    public String getType2() { return type2; }
    public String getDescription() { return description; }
    public int getGeneration() { return generation; }

    public boolean isInTeam() { return isInTeam; }
    public void setInTeam(boolean inTeam) { isInTeam = inTeam; }
}