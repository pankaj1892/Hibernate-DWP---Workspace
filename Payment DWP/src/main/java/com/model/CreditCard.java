package com.model;

import java.time.LocalDate;

import javax.persistence.Entity;

import javax.persistence.Table;

@Entity
@Table(name = "CreditCardTable")  
public class CreditCard extends Payment {

	private Integer CCNo;
	private String cardType;

	public CreditCard() {
		super();
		// TODO Auto-generated constructor stub
	}

	public CreditCard(Integer id, LocalDate payDate, Double amt, Integer cCNo, String cardType) {
		super(id, payDate, amt);
		CCNo = cCNo;
		this.cardType = cardType;
	}

	public Integer getCCNo() {
		return CCNo;
	}

	public void setCCNo(Integer cCNo) {
		CCNo = cCNo;
	}

	public String getCardType() {
		return cardType;
	}

	public void setCardType(String cardType) {
		this.cardType = cardType;
	}

	@Override
	public String toString() {
		return "CreditCard [CCNo=" + CCNo + ", cardType=" + cardType + "]";
	}

}
