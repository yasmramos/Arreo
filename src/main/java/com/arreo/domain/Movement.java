package com.arreo.domain;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

/**
 * Represents a movement record of animals from one location to another.
 */
public class Movement {
    private String id;
    private Location origin;
    private Location destination;
    private LocalDateTime dateTime;
    private String type; // e.g., "TRANSFER", "GRAZING", "VETERINARY"
    private List<Animal> animals;
    private String notes;

    public Movement() {
    }

    public Movement(String id, Location origin, Location destination, LocalDateTime dateTime, 
                    String type, List<Animal> animals, String notes) {
        this.id = id;
        this.origin = origin;
        this.destination = destination;
        this.dateTime = dateTime;
        this.type = type;
        this.animals = animals;
        this.notes = notes;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Location getOrigin() {
        return origin;
    }

    public void setOrigin(Location origin) {
        this.origin = origin;
    }

    public Location getDestination() {
        return destination;
    }

    public void setDestination(Location destination) {
        this.destination = destination;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<Animal> getAnimals() {
        return animals;
    }

    public void setAnimals(List<Animal> animals) {
        this.animals = animals;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Movement movement = (Movement) o;
        return Objects.equals(id, movement.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Movement{" +
                "id='" + id + '\'' +
                ", origin=" + (origin != null ? origin.getName() : "null") +
                ", destination=" + (destination != null ? destination.getName() : "null") +
                ", dateTime=" + dateTime +
                ", type='" + type + '\'' +
                ", animalCount=" + (animals != null ? animals.size() : 0) +
                '}';
    }
}
