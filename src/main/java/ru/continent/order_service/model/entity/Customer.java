package ru.continent.order_service.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
@Table(name = "customers")
@Entity
public class Customer {

    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    private UUID id;

    @Column(name = "name", nullable=false)
    private String name;

    @Column(name = "email", nullable=false)
    private String email;

    @Column(name = "company_name", nullable=false)
    private String companyName;

    @CreationTimestamp
    @Column(name = "create_date", nullable=false)
    private LocalDateTime createdAt;
}
