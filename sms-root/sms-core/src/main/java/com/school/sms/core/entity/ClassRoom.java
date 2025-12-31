package com.school.sms.core.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Data
@Table(name = "class_rooms")
public class ClassRoom {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String className; // e.g., "Grade 10"

    @OneToMany(mappedBy = "classRoom")
    private List<Section> sections;
}
