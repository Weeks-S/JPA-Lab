package com.enigmacamp.jpalab.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "student_profiles", indexes = {
        @Index(name = "idx_profile_phone_number", columnList = "phone_number")
})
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

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", unique = true)
    private Student student;

}
