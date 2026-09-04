package ru.continent.order_service.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class OrderItemDto {

//    id: UUID
//    productId: UUID
//    sku: String
//    productName: String
//    quantity: int (>0)
//    price: BigDecimal (price at order time)

    private UUID id;
    private UUID productId;
    private String sku;
    private String productName;
    private  Integer quantity;
    private BigDecimal price;
    private UUID orderId;

}
