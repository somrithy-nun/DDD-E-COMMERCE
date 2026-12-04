package dtwg.mptc.ecommerce.order.domain.port.output.repository;


import dtwg.mptc.ecommerce.order.domain.entity.Business;

import java.util.Optional;

public interface BusinessRepository {
    Optional<Business> findBusiness(Business business);
}
