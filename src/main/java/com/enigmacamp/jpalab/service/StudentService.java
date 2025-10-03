package com.enigmacamp.jpalab.service;

import com.enigmacamp.jpalab.StudentDTO;
import com.enigmacamp.jpalab.dao.StudentDAO;
import com.enigmacamp.jpalab.model.Student;
import com.enigmacamp.jpalab.model.StudentProfile;

import java.util.List;


public class StudentService {
    private final StudentDAO sd;

    public StudentService(StudentDAO sd) {
        this.sd = sd;
    }

    public void createStudent(String name, String email, String phoneNumber, String address) {
        if (name == null || name.isBlank() || email == null || email.isBlank()) {
            System.out.println("Name or email cannot be empty.");
            return;
        }
        if(isEmailExist(email)){
            throw new IllegalArgumentException("Email already exists." + email);
        }
        Student student = Student.builder()
                .name(name)
                .email(email)
                .profile(StudentProfile.builder()
                        .address(address)
                        .phoneNumber(phoneNumber)
                        .build())
                .build();
        sd.create(student);
        System.out.println("Student created with ID: " + student.getId());
    }

    public void updateStudent(Long id, String name, String email) {
            Student idUpdate = sd.getByID(id);

            if (idUpdate != null) {
                idUpdate.setName(name);
                if(isEmailExist(email)){
                    throw new IllegalArgumentException("Email already exists." + email);
                } else {
                    idUpdate.setEmail(email);
                    sd.update(idUpdate);
                    System.out.println("Student updated: " + idUpdate.getName());
                }
            } else  {
                throw new IllegalArgumentException("Student with ID: " + id + " does not exist.");
            }
    }

    public void deleteStudent(Long id) {
        sd.delete(id);
        System.out.println("Student deleted with ID: " + id);
    }

    public Student getStudent(Long id) {
        return sd.getByID(id);
    }

    public void listAllStudents() {
        List<Student> students = sd.getAll();
        students.forEach(s -> System.out.println(s.getId() + " - " + s.getName()));
    }

    private boolean isEmailExist(String email) {
        return sd.getAll().stream().anyMatch(s -> s.getEmail().equalsIgnoreCase(email));
    }
}
