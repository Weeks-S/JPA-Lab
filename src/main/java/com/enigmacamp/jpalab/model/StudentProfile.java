package com.enigmacamp.jpalab.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "student_profiles")
@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter
@Builder
public class StudentProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String address;

    @Column(name = "phone_number", length= 20, nullable= false)
    private String phoneNumber;

    @OneToOne
    @JoinColumn(name = "student_id", unique = true)
    private Student student;

}
