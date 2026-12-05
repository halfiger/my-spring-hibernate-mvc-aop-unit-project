package com.example.service;

import com.example.dao.SharkDAO;
import com.example.entity.Shark;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional

public class SharkServiceImpl implements SharkService{
    private final SharkDAO sharkDAO;
    @Autowired
    public SharkServiceImpl (SharkDAO sharkDAO) {
        this.sharkDAO = sharkDAO;
    }

    public List<Shark> getAllSharks () {
        return sharkDAO.getAllSharks();
    }

    public Shark getShark (Integer id) {
        return sharkDAO.getShark(id);
    }

    public void createShark (Shark shark) {
        sharkDAO.createShark(shark);
    }

    public void updateShark (Shark shark) {
        sharkDAO.updateShark(shark);
    }

    public void deleteShark (Shark shark) {
        sharkDAO.deleteShark(shark);
    }
}
