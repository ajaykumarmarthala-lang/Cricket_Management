package com.cricketer;


public class Cricket {
	private int jersyNo;
	private String CricketerName;
	private String dob;
	private double country;
	private String style;

	
	public void displayCricketInfo() {
		System.out.println("Cricket [CricketerJersyNo=" + jersyNo + ", CricketerName=" + CricketerName + ", dateOfBirth=" + dob + ", CRicketerCountry="
				+ country + ", Style=" + style + "]");
	}


	public Cricket(int jersyNo, String CricketerName, String dob, double country, String style) {
		
		this.jersyNo = jersyNo;
		this.CricketerName = CricketerName;
		this.dob = dob;
		this.country = country;
		this.style = style;
	}


	public int getJersyNo() {
		return jersyNo;
	}


	public void setJersyNo(int jersyNo) {
		this.jersyNo = jersyNo;
	}


	public String getCricketerName() {
		return CricketerName;
	}


	public void setCricketerName(String cricketerName) {
		CricketerName = cricketerName;
	}


	public String getDob() {
		return dob;
	}


	public void setDob(String dob) {
		this.dob = dob;
	}


	public double getCountry() {
		return country;
	}


	public void setCountry(double country) {
		this.country = country;
	}


	public String getStyle() {
		return style;
	}


	public void setStyle(String style) {
		this.style = style;
	}

	
	
}
