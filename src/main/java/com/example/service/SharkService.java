package com.example.service;

import com.example.entity.Shark;

import java.util.List;

public interface SharkService {
    List<Shark> getAllSharks ();
    Shark getShark (Integer id);
    void createShark (Shark shark);
    void updateShark (Shark shark);
    void deleteShark (Shark shark);

}
