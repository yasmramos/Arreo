package com.arreo.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a herd or group of animals.
 */
public class Herd {
    private String id;
    private String name;
    private List<Animal> animals;

    public Herd() {
        this.animals = new ArrayList<>();
    }

    public Herd(String id, String name) {
        this.id = id;
        this.name = name;
        this.animals = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Animal> getAnimals() {
        return animals;
    }

    public void setAnimals(List<Animal> animals) {
        this.animals = animals;
    }

    public void addAnimal(Animal animal) {
        this.animals.add(animal);
    }

    public void removeAnimal(Animal animal) {
        this.animals.remove(animal);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Herd herd = (Herd) o;
        return Objects.equals(id, herd.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Herd{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", animalCount=" + animals.size() +
                '}';
    }
}
