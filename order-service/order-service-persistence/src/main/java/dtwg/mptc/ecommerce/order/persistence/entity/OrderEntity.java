package dtwg.mptc.ecommerce.order.persistence.entity;


import dtwg.mptc.ecommerce.business.domain.valueobject.OrderStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "orders")
public class OrderEntity {

    @Id
//    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    private UUID customerId;

    private UUID businessId;

    @OneToOne(cascade = CascadeType.ALL)
    private OrderAddressEntity orderAddress;

    private BigDecimal price;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<OrderItemEntity> items;

    private  UUID trackingId;

    @Enumerated(EnumType.STRING)
    private OrderStatus orderStatus;

    // several failure messages are joined with "," and easily exceed the default 255
    @Column(length = 2000)
    private String failureMessages;



}

