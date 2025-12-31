package com.school.sms.core.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "payment_transactions")
public class PaymentTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private BigDecimal amount;
    private LocalDateTime transactionDate;
    private String paymentMethod; // CASH, CARD, ONLINE

    @ManyToOne
    @JoinColumn(name = "invoice_id")
    private Invoice invoice;
}
