package com.vivekSpringBoot.db2.model2;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "student_011224")
public class Student {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int studid;
	private String studname;
	private int studrollno;
	private String studaddress;
	
	public int getStudid() {
		return studid;
	}
	public void setStudid(int studid) {
		this.studid = studid;
	}
	public String getStudname() {
		return studname;
	}
	public void setStudname(String studname) {
		this.studname = studname;
	}
	public int getStudrollno() {
		return studrollno;
	}
	public void setStudrollno(int studrollno) {
		this.studrollno = studrollno;
	}
	public String getStudaddress() {
		return studaddress;
	}
	public void setStudaddress(String studaddress) {
		this.studaddress = studaddress;
	}
	
	
	
}
