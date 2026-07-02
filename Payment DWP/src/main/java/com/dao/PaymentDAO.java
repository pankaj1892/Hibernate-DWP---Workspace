package com.dao;

import java.util.List;

import com.model.Cheque;
import com.model.CreditCard;
import com.model.Payment;

public interface PaymentDAO {
	int saveCheque(Cheque cheque);

	int saveCreditCard(CreditCard card);

	int updateCheque(Payment payment, Cheque cheque);

	int updateCreditCard(Payment payment, CreditCard card);

	int deletePayment(Integer id);

	Payment showCreditCard(Integer id);

	List<Payment> listOfAllPayment();

	List<CreditCard> listOfAllCreditCard();

	List<Cheque> listOfAllCheque();

}
