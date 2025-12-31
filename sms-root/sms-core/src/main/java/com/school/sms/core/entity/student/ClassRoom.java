package com.school.sms.core.entity.student;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.List;

@Entity
@Table(name = "class_rooms")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClassRoom {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name; // e.g., "Grade 10", "1st Standard"

    // One ClassRoom has many Sections
    @OneToMany(mappedBy = "classRoom", cascade = CascadeType.ALL)
    private List<Section> sections;
}
