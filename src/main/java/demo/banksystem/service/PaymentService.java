package demo.banksystem.service;

import demo.bank.banksystem.dto.PaymentRequest;
import demo.bank.banksystem.entity.CreditCard;
import demo.bank.banksystem.entity.DebitCard;
import demo.bank.banksystem.repository.CreditCardRepository;
import demo.bank.banksystem.repository.DebitCardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class PaymentService {

  @Autowired
  private DebitCardRepository debitCardRepository;

  @Autowired
  private CreditCardRepository creditCardRepository;

  @Transactional
  public boolean withdraw(PaymentRequest request) {
    Long cardId = request.getSenderCardId();
    BigDecimal amount = request.getAmount();

    // Check DebitCard first
    Optional<DebitCard> debitOpt = debitCardRepository.findById(cardId);
    if (debitOpt.isPresent()) {
      DebitCard debit = debitOpt.get();
      if (debit.getBalance().compareTo(amount) >= 0) {
        debit.setBalance(debit.getBalance().subtract(amount));
        debitCardRepository.save(debit);
        return true;
      } else {
        return false; // insufficient balance
      }
    }

    // Check CreditCard if DebitCard not found
    Optional<CreditCard> creditOpt = creditCardRepository.findById(cardId);
    if (creditOpt.isPresent()) {
      CreditCard credit = creditOpt.get();
      if (credit.getBalance().compareTo(amount) >= 0) {
        credit.setBalance(credit.getBalance().subtract(amount));
        creditCardRepository.save(credit);
        return true;
      } else {
        return false; // insufficient balance
      }
    }

    // Card not found
    return false;
  }
}
