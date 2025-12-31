package com.school.sms.core.entity.finance;

import com.school.sms.core.entity.student.ClassRoom;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;

@Entity
@Table(name = "fee_structures")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FeeStructure {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String feeType; // e.g., "Tuition Fee", "Lab Fee"

    @Column(nullable = false)
    private BigDecimal amount;

    // Fees might differ per class/grade
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "class_room_id")
    private ClassRoom classRoom;
}
