package de.iufallstudie.ghost_net_fishing.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
public class GhostNet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Breitengrad ist erforderlich")
    private Double latitude;

    @NotNull(message = "Längengrad ist erforderlich")
    private Double longitude;

    private Double estimatedSize; // optional (m²)

    @Enumerated(EnumType.STRING)
    private Status status = Status.REPORTED;

    @ManyToOne
    private Person rescuer; // max. eine bergende Person

    public GhostNet() {}

    public GhostNet(Double latitude, Double longitude, Double estimatedSize) {
        this.latitude = latitude;
        this.longitude = longitude;
        this.estimatedSize = estimatedSize;
        this.status = Status.REPORTED;
    }

    public Long getId() { return id; }
    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }
    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }
    public Double getEstimatedSize() { return estimatedSize; }
    public void setEstimatedSize(Double estimatedSize) { this.estimatedSize = estimatedSize; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public Person getRescuer() { return rescuer; }
    public void setRescuer(Person rescuer) { this.rescuer = rescuer; }
}
