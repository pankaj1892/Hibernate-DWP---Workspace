package com.service;

import java.util.List;

import com.model.Cheque;
import com.model.CreditCard;
import com.model.Payment;

public interface PaymentService {
	int addCheque(Cheque cheque);

	int addCreditCard(CreditCard card);

	int modifyCheque(Payment payment, Cheque cheque);

	int modifyCreditCard(Payment payment, CreditCard card);

	int removePayment(Integer id);

	Payment readCreditCard(Integer id);

	List<Payment> readOfAllPayment();

	List<Cheque> readOfAllCheque();

	List<CreditCard> readOfAllCreditcard();
}
