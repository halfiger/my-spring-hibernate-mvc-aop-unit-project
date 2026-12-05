package com.example.dao;

import com.example.entity.Shark;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class SharkDAOImpl implements SharkDAO {
    private final SessionFactory sessionFactory;
    @Autowired
    public SharkDAOImpl (SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public List<Shark> getAllSharks () {
        return sessionFactory
                .getCurrentSession()
                .createQuery("from Shark", Shark.class)
                .getResultList();
    }

    public Shark getShark (Integer id) {
        return sessionFactory.getCurrentSession().get(Shark.class, id);
    }

    public void createShark (Shark shark) {
        sessionFactory.getCurrentSession().persist(shark);
    }

    public void updateShark (Shark shark) {
        sessionFactory.getCurrentSession().merge(shark);
    }

    public void deleteShark (Shark shark) {
        sessionFactory.getCurrentSession().remove(shark);
    }


}
