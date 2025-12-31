package com.school.sms.core.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "sections")
public class Section {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sectionName; // e.g., "A", "B"

    @ManyToOne
    @JoinColumn(name = "class_room_id")
    private ClassRoom classRoom;
}
