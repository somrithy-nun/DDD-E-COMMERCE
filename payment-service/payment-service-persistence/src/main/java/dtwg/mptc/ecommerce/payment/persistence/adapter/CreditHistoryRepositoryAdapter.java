package dtwg.mptc.ecommerce.payment.persistence.adapter;

import dtwg.mptc.ecommerce.business.domain.valueobject.CustomerId;
import dtwg.mptc.ecommerce.payment.domain.entity.CreditHistory;
import dtwg.mptc.ecommerce.payment.domain.output.CreditHistoryRepository;
import dtwg.mptc.ecommerce.payment.persistence.entity.CreditHistoryEntity;
import dtwg.mptc.ecommerce.payment.persistence.mapper.CreditHistoryPersistenceMapper;
import dtwg.mptc.ecommerce.payment.persistence.repository.CreditHistoryJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class CreditHistoryRepositoryAdapter implements CreditHistoryRepository {
  private final CreditHistoryJpaRepository creditHistoryJpaRepository;
  private final CreditHistoryPersistenceMapper creditHistoryPersistenceMapper;

  @Override
  public CreditHistory save(CreditHistory creditHistory) {
    CreditHistoryEntity creditHistoryEntity =
        creditHistoryPersistenceMapper.creditHistoryToCreditHistoryEntity(creditHistory);
    CreditHistoryEntity savedCreditHistoryEntity = creditHistoryJpaRepository.save(creditHistoryEntity);
    return creditHistoryPersistenceMapper.creditHistoryEntityToCreditHistory(savedCreditHistoryEntity);
  }

  @Override
  public Optional<List<CreditHistory>> findByCustomerId(CustomerId customerId) {
    return creditHistoryJpaRepository.findByCustomerId(customerId.value())
        .map(creditHistoryEntities -> creditHistoryEntities.stream()
            .map(creditHistoryPersistenceMapper::creditHistoryEntityToCreditHistory)
            .collect(Collectors.toList()));
  }
}
