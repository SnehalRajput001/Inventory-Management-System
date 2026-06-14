package com.snehal.processedMaterial;

import java.sql.Date;
import java.sql.Time;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.springframework.stereotype.Component;

@Entity
@Table(name="issuedProcessed")
@Component
public class IssueProcessed {

		public IssueProcessed() {
		super();
		// TODO Auto-generated constructor stub
	}
		@Id
		@GeneratedValue (strategy = GenerationType.AUTO)
		private int issueProcessedId;
		private int processedId;
		private String processedName,unit;
		private float quantity;
		private String issuername;
		private String issueDate;
		private String issueTime;
		public int getIssueProcessedId() {
			return issueProcessedId;
		}
		public void setIssueProcessedId(int issueProcessedId) {
			this.issueProcessedId = issueProcessedId;
		}
		public int getProcessedId() {
			return processedId;
		}
		public void setProcessedId(int processedId) {
			this.processedId = processedId;
		}
		public String getProcessedName() {
			return processedName;
		}
		public void setProcessedName(String processedName) {
			this.processedName = processedName;
		}
		public String getUnit() {
			return unit;
		}
	
		@Override
		public String toString() {
			return "IssueRaw [issueProcessedId=" + issueProcessedId + ", processedId=" + processedId
					+ ", processedName=" + processedName + ", unit=" + unit + ", quantity=" + quantity
					+ ", costPerUnit=" + issuername + ", issueDate=" + issueDate
					+ ", issueTime=" + issueTime + "]";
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

}
