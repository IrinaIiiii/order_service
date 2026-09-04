package ru.continent.order_service.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import ru.continent.order_service.model.enums.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Currency;
import java.util.List;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
@Table(name = "orders")
@Entity
public class Order {

//    id: UUID
//    orderNumber: String (human-readable)
//    userId: UUID (ссылка на User Service)
//    items: List<OrderItem> (OneToMany, cascade)
//    totalAmount: BigDecimal
//    currency: String
//    status: enum {CREATED, RESERVED, PAID, SHIPPED, CANCELLED, FAILED}
//    createdAt, updatedAt
//    shippingAddress: Address (embeddable)
//    paymentInfo: PaymentInfo (embeddable or placeholder


//    create table if not exists orders(
//            id UUID primary key default gen_random_uuid(),
//    customer_id UUID not null,
//    total_amount numeric,
//    create_date timestamp not null,
//    update_date timestamp,
//    order_status varchar(20) not null,
//
//    FOREIGN KEY (customer_id) REFERENCES customer(id)

    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @OneToMany(mappedBy = "order",  cascade = {CascadeType.ALL})
    private List<OrderItem> listOrderItems;

    @Column(name = "total_amount", nullable=false)
    private BigDecimal totalAmount;

    @CreationTimestamp
    @Column(name = "create_date")
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "update_date")
    private LocalDateTime updatedAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "order_status")
    private OrderStatus orderStatus;

}



