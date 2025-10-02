package com.enigmacamp.jpalab;

import com.enigmacamp.jpalab.model.Project;
import com.enigmacamp.jpalab.model.Student;
import jakarta.persistence.EntityManager;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TaskFile {
    //    TASKS
    // NO. 1
    private static void addNewStudents (EntityManager db, String name, String email) {
        Student student = Student.builder()
                .name(name)
                .email(email)
                .build();
        db.persist(student);

        System.out.printf("""
                New Student Added!
                Name : %s
                Email : %s
                Project : Empty!
                """, student.getName(), student.getEmail());
    }
    //No. 2
    private static void projectHandler(EntityManager db,long id, List<Project> projects) {
        // Find Student
        Student student = db.find(Student.class, id);
        if(student == null) {
            System.out.println("Student with id " + id + " not found!");
            return;
        }
        if(projects.size() >= 5) {
            db.getTransaction().begin();
            projects.forEach(p -> {
                db.persist(p);
                student.addProject(p);
            });
            db.getTransaction().commit();
        } else System.out.println("You must enter at least 5 Projects");
    }
    private static void projectHandler(EntityManager db,long id, Project... projects) {
        Student student = db.find(Student.class, id);
        if(student == null) {
            System.out.println("Student with id " + id + " not found!");
            return;
        }
        if (projects.length >= 5) {
            List<Project> persistProject = Arrays.stream(projects)
                    .map(project -> {
                        db.persist(project);
                        return project;
                    })
                    .toList();
            persistProject.forEach(student::addProject);
        } else
            System.out.println("You must enter 5 or more Projects!");
    }
    //No. 3
    private static void projectPerStudent(EntityManager db){
        List<Student> sList = db.createQuery("SELECT s FROM Student s left join fetch s.projects", Student.class).getResultList();

        sList.forEach(s -> System.out.printf("%s : %s \n",
                s.getName(), s.getProjects().isEmpty() ? " No Projects" : s.getProjects().size() + " Project(s)"));
    }
    //No. 4
    private static void groupProjectByStudent(EntityManager db) {
        List<Student> sList = db.createQuery("SELECT s FROM Student s LEFT JOIN FETCH s.projects", Student.class).getResultList();

        Map<Long, List<Student>> grouped = sList.stream()
                .collect(Collectors.groupingBy(Student::getId));

        grouped.forEach((id, list) -> {
            System.out.println(id + " : ");
            list.forEach(s -> System.out.println(
                    s.getProjects().isEmpty() ? "       - No Project" : (
                            s.getProjects().stream().map(title -> "      - " +  title.getTitle())
                                    .collect(Collectors.joining("\n--------------------------------------------------------------------------"))
                    ))
            );
        });
    }

    //No. 5
    private static void studentsWithMoreThan2Projects(EntityManager db) {

        List<Long> studentIds = db.createQuery(
                "SELECT s.id FROM Student s JOIN s.projects p " +
                        "GROUP BY s.id HAVING COUNT(p) >= 2",
                Long.class
        ).getResultList();

        List<Student> students = db.createQuery(
                        "SELECT s FROM Student s LEFT JOIN FETCH s.projects " +
                                "WHERE s.id IN :ids",
                        Student.class
                ).setParameter("ids", studentIds)
                .getResultList();

        students.forEach(s -> System.out.print(s.getName() + " have " +  s.getProjects().size() + " Projects | "));

    }
}
