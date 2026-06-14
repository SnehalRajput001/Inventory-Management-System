package com.snehal.rawMaterial;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.springframework.stereotype.Component;

@Entity
@Table(name = "issuedRaw")
@Component
public class IssueRaw {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Use IDENTITY for auto-increment
    private int issuerawId;

    private int rawId;
    private String rawName;
    private String unit;
    private float quantity;
    private String issuername;
    private String issueDate; // Change to Date
    private String issueTime; // Change to Time

    // Getters and Setters
    public int getIssuerawId() {
        return issuerawId;
    }

    public void setIssuerawId(int issuerawId) {
        this.issuerawId = issuerawId;
    }

    public int getRawId() {
        return rawId;
    }

    public void setRawId(int rawId) {
        this.rawId = rawId;
    }

    public String getRawName() {
        return rawName;
    }

    public void setRawName(String rawName) {
        this.rawName = rawName;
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

    public void setQuantity(float quantity) {
        this.quantity = quantity;
    }

    public String getIssuername() {
        return issuername;
    }

    public void setIssuername(String issuername) {
        this.issuername = issuername;
    }

    public String getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(String issueDate) {
        this.issueDate = issueDate;
    }

    public String getIssueTime() {
        return issueTime;
    }

    public void setIssueTime(String issueTime) {
        this.issueTime = issueTime;
    }

    @Override
    public String toString() {
        return "IssueRaw [issuerawId=" + issuerawId + ", rawId=" + rawId + ", rawName=" + rawName + ", unit=" + unit
                + ", quantity=" + quantity + ", issuername=" + issuername
                + ", issueDate=" + issueDate + ", issueTime=" + issueTime + "]";
    }
}
