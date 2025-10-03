package com.enigmacamp.jpalab.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "students",indexes = {
        @Index(name = "idx_student_email", columnList = "email"),
        @Index(name = "idx_student_name", columnList = "name")}
)
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
@ToString(exclude = {"skills", "profile"})
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;

    @OneToOne(mappedBy = "student", cascade = CascadeType.ALL)
    private StudentProfile profile;

    public void setProfile(StudentProfile profile) {
        if (profile != null) {
            this.profile = profile;
        }
    }

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
    private List<Project> projects = new ArrayList<>();

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            //Add New Conjunction Table
            name = "student_skills",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns =  @JoinColumn(name = "skill_id")
    )
    private List<Skill> skills = new ArrayList<>();

    //Owning
    //Inverse

    public  void addSkill(Skill skill) {
        skills.add(skill);
        skill.getStudents().add(this);
    }

    public void addProject(Project p){
        projects.add(p);
        p.setStudent(this);
    }

}
