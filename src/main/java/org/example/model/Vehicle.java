package org.example.model;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "vehicles")
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Enumerated(EnumType.STRING)
    private VehicleType type;
    private int weight;
    private int capacityLt;
    private String model;

    public Vehicle() {}
    public Vehicle(VehicleType type, int weight, int capacityLT, String model) {
        this.type = type;
        this.weight = weight;
        this.capacityLt = capacityLT;
        this.model = model;
    }
    public long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }
    public VehicleType getType() {
        return type;
    }
    public void setType(VehicleType type) {
        this.type = type;
    }
    public String getModel() {
        return model;
    }
    public void setModel(String model) {
        this.model = model;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public int getCapacityLt() {
        return capacityLt;
    }

    public void setCapacityLt(int capacityLt) {
        this.capacityLt = capacityLt;
    }
}
