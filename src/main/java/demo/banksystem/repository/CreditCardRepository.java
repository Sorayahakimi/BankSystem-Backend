package demo.banksystem.repository;

import demo.bank.banksystem.entity.CreditCard;
import org.springinitlializr.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CreditCardRepository extends JpaRepository<CreditCard, Long> {
}
