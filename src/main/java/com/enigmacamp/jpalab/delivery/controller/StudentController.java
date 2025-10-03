package com.enigmacamp.jpalab.delivery.controller;

import com.enigmacamp.jpalab.model.Student;
import com.enigmacamp.jpalab.service.StudentService;

import java.util.Scanner;
public class StudentController {

    StudentService service;
    Scanner in = new Scanner(System.in);

    public StudentController(StudentService service){
        this.service = service;
    }

    public void createStudent(){
        System.out.println("Enter Student Name:");
        String name = in.nextLine();
        System.out.println("Enter Student Email:");
        String email = in.nextLine();
        System.out.println("Enter Student Phone Number:");
        String phone = in.nextLine();
        System.out.println("Enter Student Address:");
        String address = in.nextLine();

        try {
            service.createStudent(name,email,phone,address);
        }catch(Exception e){
            System.out.println("Error in creating student : " + e.getMessage());
        }
    }

    public void updateStudent(){
        System.out.println("Enter id of Student to update:");
        Long id = Long.parseLong(in.nextLine());
        System.out.println("Enter updated name: ");
        String name = in.nextLine();
        System.out.println("Enter updated email: ");
        String email = in.nextLine();

        try {
            service.updateStudent(id, name,email);
        } catch(Exception e){
            System.out.println("Error in updating student : " + e.getMessage());
        }
    }
    public void deleteStudent(){
        while(true) {
            System.out.println("Enter id of Student to delete:");
            Long id = Long.parseLong(in.nextLine());
            Student soonDel = service.getStudent(id);

            System.out.println("Are you sure you want to delete this student?");
            System.out.println(soonDel);
            System.out.print("Y/N : ");
            String answer = in.nextLine();
            if (answer.equalsIgnoreCase("Y")) {
                try {
                    service.deleteStudent(id);
                    return;
                } catch (Exception e) {
                    System.out.println("Error in deleting student : " + e.getMessage());
                }
            } else if (answer.equalsIgnoreCase("N")) {
                System.out.println("Cancelled");
            } else {
                System.out.println("Invalid input!");
                return;
            }
        }
    }

    public void getAllStudents(){
        service.listAllStudents();
    }

    public void getStudentById(){
        System.out.println("Enter student id: ");
        Long id = Long.parseLong(in.nextLine());
        System.out.println(service.getStudent(id) != null ? service.getStudent(id) : "Student not found");
    }
}
