package com.snehal.processedMaterial;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.springframework.stereotype.Component;

@Entity
@Table(name = "processedMaterial")
@Component
public class ProcessedMaterial {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int proId;
    private String unit;
    private float quantity;
    private float costPerUnit;
    private String name;

    public ProcessedMaterial() {
        super();
    }

    @Override
    public String toString() {
        return "ProcessedMaterial [proId=" + proId + ", unit=" + unit + ", quantity=" + quantity + ", costPerUnit="
                + costPerUnit + ", name=" + name + "]";
    }

    public int getProId() {
        return proId;
    }

    public void setProId(int proId) {
        this.proId = proId;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public float getQuantity() {
        return quantity;
    }

    public void setQuantity(float newquantity) {
        this.quantity = newquantity;
    }

    public float getCostPerUnit() {
        return costPerUnit;
    }

    public void setCostPerUnit(float costPerUnit) {
        this.costPerUnit = costPerUnit;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
