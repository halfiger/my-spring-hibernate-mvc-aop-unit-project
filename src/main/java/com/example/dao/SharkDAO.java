package com.example.dao;

import com.example.entity.Shark;

import java.util.List;

public interface SharkDAO {
    List<Shark> getAllSharks ();
    Shark getShark (Integer id);
    void createShark (Shark shark);
    void updateShark (Shark shark);
    void deleteShark (Shark shark);
}
