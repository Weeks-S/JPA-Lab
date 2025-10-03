package com.enigmacamp.jpalab.dao;

import com.enigmacamp.jpalab.model.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

public class StudentDAO implements BaseDAO<Student,Long> {

    private final EntityManager em;

    public StudentDAO(EntityManager em) {
        this.em = em;
    }

    @Override
    public void create(Student student) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        em.persist(student);
        tx.commit();
    }

    @Override
    public void update(Student student) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        em.merge(student);
        tx.commit();
    }

    @Override
    public void delete(Long id) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        em.remove(em.find(Student.class,id));
        tx.commit();
    }

    @Override
    public Student getByID(Long id) {
        return em.find(Student.class, id);
    }

    @Override
    public List<Student> getAll() {
        return  em.createQuery("SELECT s FROM Student s", Student.class)
                .getResultList();
    }
}
