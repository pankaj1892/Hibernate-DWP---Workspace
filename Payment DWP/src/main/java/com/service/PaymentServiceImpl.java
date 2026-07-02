package com.service;

import java.util.List;

import com.dao.PaymentDAOImpl;
import com.model.Cheque;
import com.model.CreditCard;
import com.model.Payment;

public class PaymentServiceImpl implements PaymentService {
	PaymentDAOImpl dao = new PaymentDAOImpl();

	@Override
	public int addCheque(Cheque cheque) {

		return dao.saveCheque(cheque);
	}

	@Override
	public int addCreditCard(CreditCard card) {

		return dao.saveCreditCard(card);
	}

	@Override
	public int modifyCheque(Payment payment, Cheque cheque) {
		return dao.updateCheque(payment, cheque);
	}

	@Override
	public int modifyCreditCard(Payment payment, CreditCard card) {

		return dao.updateCreditCard(payment, card);
	}

	@Override
	public int removePayment(Integer id) {
		return dao.deletePayment(id);
	}

	@Override
	public Payment readCreditCard(Integer id) {
		return dao.showCreditCard(id);
	}

	@Override
	public List<Payment> readOfAllPayment() {
		return dao.listOfAllPayment();
	}

	@Override
	public List<Cheque> readOfAllCheque() {

		return dao.listOfAllCheque();
	}

	@Override
	public List<CreditCard> readOfAllCreditcard() {
		return dao.listOfAllCreditCard();
	}

}
