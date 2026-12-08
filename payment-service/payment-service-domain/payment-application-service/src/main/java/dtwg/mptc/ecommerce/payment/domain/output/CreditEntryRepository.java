package dtwg.mptc.ecommerce.payment.domain.output;

import dtwg.mptc.ecommerce.business.domain.valueobject.CustomerId;
import dtwg.mptc.ecommerce.payment.domain.entity.CreditEntry;

import java.util.Optional;

public interface CreditEntryRepository {

    CreditEntry save(CreditEntry creditEntry);

    Optional<CreditEntry> findByCustomerId(CustomerId customerId);

}
