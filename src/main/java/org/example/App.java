package org.example;

import model.Cohort;
import model.Teacher;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.HashSet;
import java.util.Set;

public class App {

    public static void main(String[] args) {
        manyToMany();
    }

    public static void manyToMany() {
        try (SessionFactory factory = new Configuration().configure().buildSessionFactory();
             Session session = factory.openSession()) {

            Transaction transaction = session.beginTransaction();

            Cohort class1 = new Cohort("Java Developer", "14 weeks");
            Cohort class2 = new Cohort("FullStack Developer", "7 weeks");
            Cohort class3 = new Cohort("Python Developer", "12 weeks");

            session.persist(class1);
            session.persist(class2);
            session.persist(class3);

            Set<Cohort> classSet1 = new HashSet<>();
            classSet1.add(class1);
            classSet1.add(class2);
            classSet1.add(class3);

            Set<Cohort> classSet2 = new HashSet<>();
            classSet2.add(class1);
            classSet2.add(class2);

            Set<Cohort> classSet3 = new HashSet<>();
            classSet3.add(class2);
            classSet3.add(class3);

            Teacher t1 = new Teacher("100", "Haseeb", classSet1);
            Teacher t2 = new Teacher("200", "Jenny", classSet2);
            Teacher t3 = new Teacher("300", "Charlie", classSet3);

            session.persist(t1);
            session.persist(t2);
            session.persist(t3);

            transaction.commit();

            System.out.println("Saved teachers, cohorts, and teacher_cohort links.");
        }
    }
}

