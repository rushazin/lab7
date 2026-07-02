package org.example.collectionClasses.models;

import lombok.Getter;
import org.example.collectionClasses.models.Location;

import java.io.Serializable;
@Getter
public class Address  implements Serializable{
    private static final long serialVersionUID = 1L;
    private final String street;
    private final org.example.collectionClasses.models.Location town;

    public Address(String street, Location town) {
        if (town == null) throw new IllegalArgumentException("Town must not be null");
        if (street != null && street.isBlank()) throw new IllegalArgumentException("Street must not be empty if set");
        this.street = street;
        this.town = town;
    }

    @Override
    public String toString() {
        return "Address{street='" + street + "', town=" + town + '}';
    }
}
