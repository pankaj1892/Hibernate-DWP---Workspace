package com.model;

import java.time.LocalDate;

import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Table(name = "ChequeTable")
public class Cheque extends Payment {
	
	private Integer chNo;
	private String chType;

	public Cheque() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Cheque(Integer id, LocalDate payDate, Double amt) {
		super(id, payDate, amt);
		// TODO Auto-generated constructor stub
	}

	public Cheque(Integer id, LocalDate payDate, Double amt, Integer chNo, String chType) {
		super(id, payDate, amt);
		this.chNo = chNo;
		this.chType = chType;
	}

	public Integer getChNo() {
		return chNo;
	}

	public void setChNo(Integer chNo) {
		this.chNo = chNo;
	}

	public String getChType() {
		return chType;
	}

	public void setChType(String chType) {
		this.chType = chType;
	}

	@Override
	public String toString() {
		return "Cheque [chNo=" + chNo + ", chType=" + chType + "]";
	}

}
