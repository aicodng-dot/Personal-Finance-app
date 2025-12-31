package com.school.sms.core.entity.finance;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payment_transactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "invoice_id", nullable = false)
    private Invoice invoice;

    @Column(nullable = false)
    private BigDecimal amount;

    private LocalDateTime transactionDate;

    private String paymentMethod; // Cash, Card, Bank Transfer
    private String transactionReference; // e.g., Receipt No. or Bank Ref

    @PrePersist
    protected void onPay() {
        transactionDate = LocalDateTime.now();
    }
}
