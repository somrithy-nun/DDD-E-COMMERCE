package dtwg.mptc.ecommerce.payment.persistence.adapter;

import dtwg.mptc.ecommerce.business.domain.valueobject.CustomerId;
import dtwg.mptc.ecommerce.payment.domain.entity.CreditEntry;
import dtwg.mptc.ecommerce.payment.domain.output.CreditEntryRepository;
import dtwg.mptc.ecommerce.payment.persistence.entity.CreditEntryEntity;
import dtwg.mptc.ecommerce.payment.persistence.mapper.CreditEntryPersistenceMapper;
import dtwg.mptc.ecommerce.payment.persistence.repository.CreditEntryJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class CreditEntryRepositoryAdapter implements CreditEntryRepository {
  private final CreditEntryJpaRepository creditEntryJpaRepository;
  private final CreditEntryPersistenceMapper creditEntryPersistenceMapper;

  @Override
  public CreditEntry save(CreditEntry creditEntry) {
    CreditEntryEntity creditEntryEntity = creditEntryPersistenceMapper.creditEntryToCreditEntryEntity(creditEntry);
    CreditEntryEntity savedCreditEntryEntity = creditEntryJpaRepository.save(creditEntryEntity);
    return creditEntryPersistenceMapper.creditEntryEntityToCreditEntry(savedCreditEntryEntity);
  }

  @Override
  public Optional<CreditEntry> findByCustomerId(CustomerId customerId) {
    return creditEntryJpaRepository.findByCustomerId(customerId.value())
        .map(creditEntryPersistenceMapper::creditEntryEntityToCreditEntry);
  }
}
