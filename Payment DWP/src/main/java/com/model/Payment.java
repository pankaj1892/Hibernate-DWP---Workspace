package com.model;

import java.time.LocalDate;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;

@Entity
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class Payment {
	@Id
	private Integer id;
	private LocalDate payDate;
	private Double amt;

	public Payment(Integer id, LocalDate payDate, Double amt) {
		super();
		this.id = id;
		this.payDate = payDate;
		this.amt = amt;
	}

	public Payment() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public LocalDate getPayDate() {
		return payDate;
	}

	public void setPayDate(LocalDate payDate) {
		this.payDate = payDate;
	}

	public Double getAmt() {
		return amt;
	}

	public void setAmt(Double amt) {
		this.amt = amt;
	}

	@Override
	public String toString() {
		return "Payment [id=" + id + ", payDate=" + payDate + ", amt=" + amt + "]";
	}

}
