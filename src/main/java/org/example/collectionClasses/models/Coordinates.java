package org.example.collectionClasses.models;

import lombok.Getter;
import java.io.Serializable;
@Getter
public class Coordinates implements Serializable {
    private static final long serialVersionUID = 1L;
    private Integer x; // Max: 612, Cannot be null
    private double y;

    public Coordinates(Integer x, double y) {
        if (x == null) {
            throw new IllegalArgumentException("Coordinate x cannot be null.");
        }
        if (x > 612) {
            throw new IllegalArgumentException("Coordinate x cannot be greater than 612.");
        }
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return "Coordinates{x=" + x + ", y=" + y + "}";
    }
}
