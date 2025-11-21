package com.gst.gstEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "gst_details")
public class Gst {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int gstId;
	private int gstHsnCode;
	private int taxPercentage;
	public int getGstId() {
		return gstId;
	}
	public void setGstId(int gstId) {
		this.gstId = gstId;
	}
	public int getGstHsnCode() {
		return gstHsnCode;
	}
	public void setGstHsnCode(int gstHsnCode) {
		this.gstHsnCode = gstHsnCode;
	}
	public int getTaxPercentage() {
		return taxPercentage;
	}
	public void setTaxPercentage(int taxPercentage) {
		this.taxPercentage = taxPercentage;
	}
	
	
}
