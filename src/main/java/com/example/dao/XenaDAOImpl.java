package com.example.dao;

import com.example.entity.Xena;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class XenaDAOImpl implements XenaDAO{

    private final SessionFactory sessionFactory;

    @Autowired
    public XenaDAOImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public List<Xena> getAllXenas () {
        return sessionFactory.getCurrentSession()
                .createQuery("from Xena", Xena.class)
                .getResultList();
    }

    public Xena getXena (Integer id) {
        return sessionFactory.getCurrentSession()
                .get(Xena.class, id);
    }

    public void createXena (Xena xena) {
        sessionFactory.getCurrentSession()
                .persist(xena);
    }

    public void deleteXena (Xena xena) {
        sessionFactory.getCurrentSession()
                .remove(xena);
    }

    public void updateXena (Xena xena) {
        sessionFactory.getCurrentSession()
                .merge(xena);
    }
}