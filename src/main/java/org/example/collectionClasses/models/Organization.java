package org.example.collectionClasses.models;
import java.io.Serializable;

import org.example.collectionClasses.models.Address;
import org.example.collectionClasses.models.enums.OrganizationType;

public class Organization  implements Serializable{
    private static final long serialVersionUID = 1L;
    private final Float annualTurnover;
    private final OrganizationType type;
    private final org.example.collectionClasses.models.Address officialAddress;

    public Organization(Float annualTurnover, OrganizationType type, org.example.collectionClasses.models.Address officialAddress) {
        if (annualTurnover == null || annualTurnover <= 0) {
            throw new IllegalArgumentException("Annual turnover must be greater than 0 and not null.");
        }
        if (officialAddress == null) {
            throw new IllegalArgumentException("Official address cannot be null.");
        }
        this.annualTurnover = annualTurnover;
        this.type = type;
        this.officialAddress = officialAddress;
    }

    public Float getAnnualTurnover() {
        return annualTurnover;
    }

    public OrganizationType getType() {
        return type;
    }

    public Address getOfficialAddress() {
        return officialAddress;
    }

    @Override
    public String toString() {
        return "Organization{" +
                "annualTurnover=" + annualTurnover +
                ", type=" + type +
                ", officialAddress=" + officialAddress +
                '}';
    }
}
