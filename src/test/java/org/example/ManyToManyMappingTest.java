package org.example;

import model.Cohort;
import model.Teacher;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ManyToManyMappingTest {

    @Test
    void persistsJoinTableRowsForTeacherCohortAssociation() {
        try (SessionFactory factory = new Configuration().configure().buildSessionFactory();
             Session session = factory.openSession()) {

            Transaction transaction = session.beginTransaction();

            Cohort java = new Cohort("Java Developer", "14 weeks");
            Cohort fullstack = new Cohort("FullStack Developer", "7 weeks");
            Cohort python = new Cohort("Python Developer", "12 weeks");

            session.persist(java);
            session.persist(fullstack);
            session.persist(python);

            Teacher haseeb = new Teacher("100", "Haseeb", Set.of(java, fullstack, python));
            Teacher jenny = new Teacher("200", "Jenny", Set.of(java, fullstack));
            Teacher charlie = new Teacher("300", "Charlie", Set.of(fullstack, python));

            session.persist(haseeb);
            session.persist(jenny);
            session.persist(charlie);

            transaction.commit();

            Long joinRowCount = ((Number) session.createNativeQuery("select count(*) from teacher_cohort")
                    .getSingleResult()).longValue();

            assertEquals(7L, joinRowCount);
        }
    }
}

