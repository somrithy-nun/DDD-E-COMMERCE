package dtwg.mptc.ecommerce.payment.domain.entity;

import dtwg.mptc.ecommerce.business.domain.entity.BaseEntity;
import dtwg.mptc.ecommerce.business.domain.valueobject.CreditEntryId;
import dtwg.mptc.ecommerce.business.domain.valueobject.CustomerId;
import dtwg.mptc.ecommerce.business.domain.valueobject.Money;

public class CreditEntry extends BaseEntity<CreditEntryId> {

    private final CustomerId customerId;
    private Money totalCreditAmount;

    public CustomerId getCustomerId() {
        return customerId;
    }

    public Money getTotalCreditAmount() {
        return totalCreditAmount;
    }

    // បន្ថែមលុយចូល credit
    public void addCreditAmount(Money amount) {
        totalCreditAmount = totalCreditAmount.add(amount);
    }

    // ដកលុយចេញពី credit (credit មិនគ្រប់ → PaymentDomainService បន្ថែម failure message)
    public void subtractCreditAmount(Money amount) {
        totalCreditAmount = totalCreditAmount.subtract(amount);
    }

    private CreditEntry(Builder builder) {
        super.setId(builder.id);
        customerId = builder.customerId;
        totalCreditAmount = builder.totalCreditAmount;
    }


    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private CreditEntryId id;
        private CustomerId customerId;
        private Money totalCreditAmount;

        private Builder() {
        }


        public Builder id(CreditEntryId val) {
            id = val;
            return this;
        }

        public Builder customerId(CustomerId val) {
            customerId = val;
            return this;
        }

        public Builder totalCreditAmount(Money val) {
            totalCreditAmount = val;
            return this;
        }

        public CreditEntry build() {
            return new CreditEntry(this);
        }
    }
}
