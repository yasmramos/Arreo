package com.arreo.domain;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Represents an individual animal in the herd.
 */
public class Animal {
    private String id;
    private String earTag;
    private String species;
    private String breed;
    private LocalDate dateOfBirth;

    public Animal() {
    }

    public Animal(String id, String earTag, String species, String breed, LocalDate dateOfBirth) {
        this.id = id;
        this.earTag = earTag;
        this.species = species;
        this.breed = breed;
        this.dateOfBirth = dateOfBirth;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEarTag() {
        return earTag;
    }

    public void setEarTag(String earTag) {
        this.earTag = earTag;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Animal animal = (Animal) o;
        return Objects.equals(id, animal.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Animal{" +
                "id='" + id + '\'' +
                ", earTag='" + earTag + '\'' +
                ", species='" + species + '\'' +
                ", breed='" + breed + '\'' +
                ", dateOfBirth=" + dateOfBirth +
                '}';
    }
}
