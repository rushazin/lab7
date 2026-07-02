<<<<<<< HEAD
package org.example.collectionClasses.models;
import java.io.Serializable;
import lombok.Setter;
import org.example.collectionClasses.app.managers.CollectionManager;
import org.example.collectionClasses.models.Address;
import org.example.collectionClasses.models.Coordinates;
import org.example.collectionClasses.models.Location;
import org.example.collectionClasses.models.Organization;
import org.example.collectionClasses.models.enums.OrganizationType;
import org.example.collectionClasses.models.enums.Status;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
=======
package org.example.models;

import lombok.Setter;
import org.example.models.enums.OrganizationType;
import org.example.models.enums.Status;

import java.time.LocalDateTime;
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
import java.time.ZonedDateTime;
import java.util.Date;

/**
 * Main class representing a Worker.
 */
<<<<<<< HEAD
public class Worker  implements Serializable{
    private static int idCounter = 0;
    private static final long serialVersionUID = 1L;
=======
public class Worker {
    private static int idCounter = 1;
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893

    @Setter
    private int id; // auto
    private String name;
<<<<<<< HEAD
    private org.example.collectionClasses.models.Coordinates coordinates;
=======
    private Coordinates coordinates;
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
    private LocalDateTime creationDate; // auto
    private Long salary;
    private Date startDate;
    private ZonedDateTime endDate;
    private Status status;
<<<<<<< HEAD
    private org.example.collectionClasses.models.Organization organization;


    public Worker(int id, String name, org.example.collectionClasses.models.Coordinates coordinates, LocalDateTime creationDate,
                  Long salary, Date startDate, ZonedDateTime endDate,
                  Status status, org.example.collectionClasses.models.Organization organization) {
=======
    private Organization organization;

    public Worker(int id, String name, Coordinates coordinates, LocalDateTime creationDate,
                  Long salary, Date startDate, ZonedDateTime endDate,
                  Status status, Organization organization) {
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
        if (id <= 0) throw new IllegalArgumentException("id must be > 0");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("name cannot be null or empty");
        if (coordinates == null) throw new IllegalArgumentException("coordinates cannot be null");
        if (creationDate == null) throw new IllegalArgumentException("creationDate cannot be null");
        if (startDate == null) throw new IllegalArgumentException("startDate cannot be null");
        if (status == null) throw new IllegalArgumentException("status cannot be null");

        this.id = id;
        this.name = name;
        this.coordinates = coordinates;
        this.creationDate = creationDate;
        this.salary = salary;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
        this.organization = organization;
    }

<<<<<<< HEAD
    public static Worker create(String name, org.example.collectionClasses.models.Coordinates coordinates, Long salary,
                                Date startDate, ZonedDateTime endDate,
                                Status status, org.example.collectionClasses.models.Organization organization) {
            return new Worker(idCounter++, name, coordinates, LocalDateTime.now(),
                salary, startDate, endDate, status, organization);
    }

    public static void updateIdCounter(long lastId) {
        if (lastId >= idCounter) {
            idCounter = (int) (lastId + 1);
        }
    }

=======
    public static Worker create(String name, Coordinates coordinates, Long salary,
                                Date startDate, ZonedDateTime endDate,
                                Status status, Organization organization) {
        return new Worker(idCounter++, name, coordinates, LocalDateTime.now(),
                salary, startDate, endDate, status, organization);
    }

>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
    public static Worker fromCSV(String csvLine) {
        try {
            String[] tokens = csvLine.split(",", -1);
            if (tokens.length != 16) {
                throw new IllegalArgumentException("Invalid CSV format for Worker");
            }

            int index = 0;
            int id = Integer.parseInt(tokens[index++]);
            String name = tokens[index++];
            int coordX = Integer.parseInt(tokens[index++]);
            double coordY = Double.parseDouble(tokens[index++]);
            LocalDateTime creationDate = LocalDateTime.parse(tokens[index++]);
            Long salary = tokens[index].isEmpty() ? null : Long.parseLong(tokens[index]);
            index++;
            Date startDate = new Date(Long.parseLong(tokens[index++]));
            ZonedDateTime endDate = tokens[index].isEmpty() ? null : ZonedDateTime.parse(tokens[index]);
            index++;
            Status status = Status.valueOf(tokens[index++]);
            Float turnover = Float.parseFloat(tokens[index++]);
            OrganizationType orgType = tokens[index].isEmpty() ? null : OrganizationType.valueOf(tokens[index]);
            index++;
            long locX = Long.parseLong(tokens[index++]);
            double locY = Double.parseDouble(tokens[index++]);
            Long locZ = Long.parseLong(tokens[index++]);
            String locName = tokens[index++];
            String street = tokens[index++];

<<<<<<< HEAD
            org.example.collectionClasses.models.Coordinates coordinates = new org.example.collectionClasses.models.Coordinates(coordX, coordY);
            org.example.collectionClasses.models.Location location = new org.example.collectionClasses.models.Location(locX, locY, locZ, locName);
            org.example.collectionClasses.models.Address address = new org.example.collectionClasses.models.Address(street, location);
            org.example.collectionClasses.models.Organization organization = new org.example.collectionClasses.models.Organization(turnover, orgType, address);
=======
            Coordinates coordinates = new Coordinates(coordX, coordY);
            Location location = new Location(locX, locY, locZ, locName);
            Address address = new Address(street, location);
            Organization organization = new Organization(turnover, orgType, address);
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893

            return new Worker(id, name, coordinates, creationDate, salary, startDate, endDate, status, organization);
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid CSV format for Worker", e);
        }
    }

    public String toCSV() {
        return id + "," +
                name + "," +
                coordinates.getX() + "," +
                coordinates.getY() + "," +
                creationDate + "," +
                (salary != null ? salary : "") + "," +
                startDate.getTime() + "," +
                (endDate != null ? endDate : "") + "," +
                status + "," +
                organization.getAnnualTurnover() + "," +
                (organization.getType() != null ? organization.getType() : "") + "," +
                organization.getOfficialAddress().getTown().getX() + "," +
                organization.getOfficialAddress().getTown().getY() + "," +
                organization.getOfficialAddress().getTown().getZ() + "," +
                (organization.getOfficialAddress().getTown().getName() != null ? organization.getOfficialAddress().getTown().getName() : "") + "," +
                (organization.getOfficialAddress().getStreet() != null ? organization.getOfficialAddress().getStreet() : "");
    }

    @Override
    public String toString() {
        return "Worker{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", coordinates=" + coordinates +
                ", creationDate=" + creationDate +
                ", salary=" + salary +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", status=" + status +
                ", organization=" + organization +
                '}';
    }
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

<<<<<<< HEAD
    public org.example.collectionClasses.models.Coordinates getCoordinates() {
=======
    public Coordinates getCoordinates() {
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
        return coordinates;
    }

    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    public Long getSalary() {
        return salary;
    }

    public Date getStartDate() {
        return startDate;
    }

    public ZonedDateTime getEndDate() {
        return endDate;
    }

    public Status getStatus() {
        return status;
    }

<<<<<<< HEAD
    public org.example.collectionClasses.models.Organization getOrganization() {
        return organization;
    }

    public static Worker fromDataArray(String[] tokens) {
        try {
            if (tokens.length < 16) {
                throw new IllegalArgumentException("Недостаточно данных для создания Worker");
            }

            int index = 0;

            // Обрабатываем пустые значения для числовых полей
            int id = parseIntWithEmpty(tokens[index++], "id");
            String name = tokens[index++];
            int coordX = parseIntWithEmpty(tokens[index++], "coordX");
            double coordY = parseDoubleWithEmpty(tokens[index++], "coordY");

            // Для даты создания
            LocalDateTime creationDate;
            String creationStr = tokens[index++];
            if (!creationStr.isEmpty()) {
                try {
                    long timestamp = Long.parseLong(creationStr);
                    creationDate = new Date(timestamp).toInstant()
                            .atZone(ZoneId.systemDefault())
                            .toLocalDateTime();
                } catch (NumberFormatException e) {
                    // Если не число, пробуем парсить как строку
                    creationDate = LocalDateTime.parse(creationStr);
                }
            } else {
                throw new IllegalArgumentException("Creation date cannot be empty");
            }

            // salary может быть пустым
            Long salary = null;
            String salaryStr = tokens[index++];
            if (!salaryStr.isEmpty()) {
                salary = Long.parseLong(salaryStr);
            }

            // start_date
            Date startDate;
            String startStr = tokens[index++];
            if (!startStr.isEmpty()) {
                long timestamp = Long.parseLong(startStr);
                startDate = new Date(timestamp);
            } else {
                throw new IllegalArgumentException("Start date cannot be empty");
            }

            // end_date может быть пустым
            ZonedDateTime endDate = null;
            String endStr = tokens[index++];
            if (!endStr.isEmpty()) {
                try {
                    // Пробуем парсить как timestamp (миллисекунды)
                    long timestamp = Long.parseLong(endStr);
                    endDate = Instant.ofEpochMilli(timestamp).atZone(ZoneId.systemDefault());
                } catch (NumberFormatException e) {
                    // Если не число, пробуем парсить как строку ZonedDateTime
                    endDate = ZonedDateTime.parse(endStr);
                }
            }

            Status status = Status.valueOf(tokens[index++]);

            Float turnover = parseFloatWithEmpty(tokens[index++], "turnover");

            OrganizationType orgType = null;
            String orgTypeStr = tokens[index++];
            if (!orgTypeStr.isEmpty()) {
                orgType = OrganizationType.valueOf(orgTypeStr);
            }

            long locX = parseLongWithEmpty(tokens[index++], "locX");
            double locY = parseDoubleWithEmpty(tokens[index++], "locY");
            Long locZ = parseLongWithEmpty(tokens[index++], "locZ");

            String locName = tokens[index++];
            if (locName.isEmpty()) locName = null;

            String street = tokens[index++];
            if (street.isEmpty()) street = null;

            org.example.collectionClasses.models.Coordinates coordinates = new Coordinates(coordX, coordY);
            org.example.collectionClasses.models.Location location = new Location(locX, locY, locZ, locName);
            org.example.collectionClasses.models.Address address = new Address(street, location);
            org.example.collectionClasses.models.Organization organization = new Organization(turnover, orgType, address);

            return new Worker(id, name, coordinates, creationDate, salary,
                    startDate, endDate, status, organization);

        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid data format for Worker: " + e.getMessage(), e);
        }
    }

    // Вспомогательные методы для обработки пустых строк
    private static int parseIntWithEmpty(String value, String fieldName) {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
        return Integer.parseInt(value);
    }

    private static long parseLongWithEmpty(String value, String fieldName) {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
        return Long.parseLong(value);
    }

    private static double parseDoubleWithEmpty(String value, String fieldName) {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
        return Double.parseDouble(value);
    }

    private static float parseFloatWithEmpty(String value, String fieldName) {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
        return Float.parseFloat(value);
    }
=======
    public Organization getOrganization() {
        return organization;
    }

>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
}
