package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class customer {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long cid;
	private String name;
	private String Email;
	private long phone;
	private long In_amount;
	@Enumerated(EnumType.STRING)
    private RiskProfile riskProfile;
	
	public long getCid() {
		return cid;
	}
	public void setCid(long cid) {
		this.cid = cid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return Email;
	}
	public void setEmail(String email) {
		Email = email;
	}
	public long getPhone() {
		return phone;
	}
	public void setPhone(long phone) {
		this.phone = phone;
	}
	public long getIn_amount() {
		return In_amount;
	}
	public void setIn_amount(long in_amount) {
		In_amount = in_amount;
	}
	public RiskProfile getRiskProfile() {
		return riskProfile;
	}
	public void setRiskProfile(RiskProfile riskProfile) {
		this.riskProfile = riskProfile;
	}
	
	@Override
	public String toString() {
		return "customer [cid=" + cid + ", name=" + name + ", Email=" + Email + ", phone=" + phone + ", In_amount="
				+ In_amount + "]";
	}
	
	public enum RiskProfile{
		Convervation,
		Moderate,
		Aggressive
	}

	
}
