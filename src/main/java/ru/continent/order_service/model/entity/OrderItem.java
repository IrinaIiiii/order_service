package ru.continent.order_service.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
@Table(name = "order_items")
@Entity
public class OrderItem {

//
//    id: UUID
//    productId: UUID
//    sku: String
//    productName: String
//    quantity: int (>0)
//    price: BigDecimal (price at order time)

//      id UUID primary key default gen_random_uuid(),
//      product_id UUID not null,
//      sku varchar(100) not null,
//      product_name varchar(100) not null,
//      quantity bigint not null,
//      price numeric,
//      order_id UUID not null,

      @Id
      @GeneratedValue(strategy= GenerationType.UUID)
      private UUID id;

      @Column(name = "product_id", nullable=false)
      private UUID productId;

      @Column(name = "sku", nullable=false, unique=true)
      private String sku;

      @Column(name = "product_name", nullable=false)
      private String productName;

      @Column(name = "quantity", nullable=false)
      private  Integer quantity;

      @Column(name = "price", nullable=false)
      private BigDecimal price;

      @ManyToOne
      @JoinColumn(name = "order_id")
      private Order order;



}
