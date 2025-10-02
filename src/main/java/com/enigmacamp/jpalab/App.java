package com.enigmacamp.jpalab;

import com.enigmacamp.jpalab.config.JPAConfig;
import com.enigmacamp.jpalab.model.Project;
import com.enigmacamp.jpalab.model.Student;
import com.enigmacamp.jpalab.model.StudentProfile;
import jakarta.persistence.EntityManager;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
public class App {

    private static final Logger LOGGER = LoggerFactory.getLogger(App.class);

    public static void main(String[] args) {
        LOGGER.info("Starting Application...");

        try( var db = JPAConfig.connect()){
            db.getTransaction().begin();
//            createHandler(db, "Budia", "abud@mail.com", "Bandung", "088109283940");
//            listHandler(db);
//            groupAddressHandler(db);
//            projectHandler(db, 3L, new Project("Presentase Pengetahuan Murid SMP Kelas 8 Terhadap Teori Pythagoras"), new Project("Pengaruh Mata Kuliah Kalkulus terhadap Mahasiswa Semester 3"));

//            addNewStudents(db, "Jajang", "ujangkeseleo@mail.com");
//            projectHandler(db, 4, new Project("Dampak Mata Kuliah Kalkulus 2 Terhadap Mahasiswa Semester 3"), new Project("Pengelompokan Biji Kopi Menggunakan Artificial Nose dengan Raspberry PI"), new Project("Peran Orang Tua dalam Pertumbuh Kembangan Anak"), new Project("Presentase Anak Menjadi Broken Home Karena Orang Tua Beda Agama"), new Project("Persentase Kemungkinan Oshi Tercinta Kalian akan Graduate dengan Alasan Disagreement with Managerial"));
//            projectPerStudent(db);
//            groupProjectByStudent(db);
//            studentsWithMoreThan2Projects(db);
            db.getTransaction().commit();
        } catch(Exception e) {
            LOGGER.error("Could not connect to database... {}", e.getMessage());
        }

        LOGGER.info("Application Ended");
    }

    private static void createHandler(EntityManager db, String... strings) {
            LOGGER.info("Database connection established...{}", db.isOpen());

            var student = Student.builder()
                    .name(strings[0])
                    .email(strings[1])
                    .build();
            var studentProfile = StudentProfile.builder()
                    .address(strings[2])
                    .phoneNumber(strings[3])
                    .student(student)
                    .build();

            student.setProfile(studentProfile);

            db.persist(student);

    }

    private static void listHandler(EntityManager db) {
        List<Student> sList = db.createQuery("SELECT s FROM Student s", Student.class).getResultList();

        sList.stream().map(s -> String.format("Nama : %s, Email : %s, No. HP : %s, Alamat : %s",
                        s.getName(),
                        s.getEmail(),
                        s.getProfile().getPhoneNumber(),
                        s.getProfile().getAddress())
                ).forEach(System.out::println);
    }

    private static void groupAddressHandler(EntityManager db) {
        List<Student> students = db.createQuery("FROM Student", Student.class).getResultList();

        //Declare
        Map<String, List<Student>> grouped = students.stream()
                .collect(Collectors.groupingBy(s -> s.getProfile().getAddress()));

        grouped.forEach((address, list) -> {
            System.out.println("--------------------------------------------------------------------------");
            System.out.println(address + " : ");
            list.forEach(s -> System.out.println( "     - " + s.getName() ));
            System.out.println("--------------------------------------------------------------------------");
        });
    }
}
