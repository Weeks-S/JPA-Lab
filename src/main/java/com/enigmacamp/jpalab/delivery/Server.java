package com.enigmacamp.jpalab.delivery;

import com.enigmacamp.jpalab.config.JPAConfig;
import com.enigmacamp.jpalab.dao.StudentDAO;
import com.enigmacamp.jpalab.delivery.controller.StudentController;
import com.enigmacamp.jpalab.service.StudentService;
import jakarta.persistence.EntityManager;

import java.util.Scanner;

public class Server {

    private final StudentController sc;
    private final Scanner in = new Scanner(System.in);

    public Server(StudentController sc) {
        this.sc = sc;
    }

    public void run() {
        while (true) {
            System.out.println("=============== Student PathFinder ===============");
            System.out.println("1. Add Student");
            System.out.println("2. Update Student");
            System.out.println("3. Delete Student");
            System.out.println("4. View All Students");
            System.out.println("5. View Student by Id");
            System.out.println("6. Exit");

            int choice = Integer.parseInt(in.nextLine());
            switch(choice){
                case 1 -> sc.createStudent();
                case 2 -> sc.updateStudent();
                case 3 -> sc.deleteStudent();
                case 4 -> sc.getAllStudents();
                case 5 -> sc.getStudentById();
                case 6 -> {
                    System.out.println("Good Bye!");
                    JPAConfig.disconnect();
                    return;
                }
            }
        }
    }

    public static Server start(){
        EntityManager em = JPAConfig.connect();
        StudentDAO studentDAO = new StudentDAO(em);
        StudentService studentService = new StudentService(studentDAO);
        StudentController studentController = new StudentController(studentService);
        return new Server(studentController);
    }
}
