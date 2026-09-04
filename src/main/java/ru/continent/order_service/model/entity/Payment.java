package ru.continent.order_service.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import ru.continent.order_service.model.enums.PaymentStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Table(name = "payments")
@Builder
public class Payment {

//    id: UUID
//    orderId: UUID (not null) (foreign key on order)
//    amount: BigDecimal (precision=12, scale=2)
//    status: INITIATED | PAID | FAILED
//    createdAt: Instant
    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    private UUID id;

    @OneToOne
    @JoinColumn(name = "order_id")
    private Order order;

    @Column(name = "amount", nullable=false)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_status", nullable=false)
    private PaymentStatus paymentStatus;

    @CreationTimestamp
    @Column(name = "create_date")
    private LocalDateTime createdAt;



}
