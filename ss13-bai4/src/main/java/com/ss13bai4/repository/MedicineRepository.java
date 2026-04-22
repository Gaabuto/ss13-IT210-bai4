package com.ss13bai4.repository;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import java.util.List;

public class MedicineRepository {

    private SessionFactory sessionFactory;

    public MedicineRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public List<Medicine> findAll() {
        Session session = sessionFactory.getCurrentSession();

        String hql = "from Medicine";
        Query<Medicine> query = session.createQuery(hql, Medicine.class);

        return query.getResultList();
    }

    public List<Medicine> findByName(String name) {
        Session session = sessionFactory.getCurrentSession();

        String hql = "from Medicine where name = :name";

        Query<Medicine> query = session.createQuery(hql, Medicine.class);
        query.setParameter("name", name);

        return query.getResultList();
    }

    public Medicine findById(Long id) {
        Session session = sessionFactory.getCurrentSession();

        String hql = "from Medicine where id = :id";

        Query<Medicine> query = session.createQuery(hql, Medicine.class);
        query.setParameter("id", id);

        return query.uniqueResult();
    }
}