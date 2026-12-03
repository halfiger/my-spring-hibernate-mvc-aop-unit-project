package com.example.service;

import com.example.entity.Xena;

import java.util.List;

public interface XenaService {
    List<Xena> getAllXenas();
    Xena getXena(Integer id);
    void createXena (Xena xena);
    void updateXena (Xena xena);
    void deleteXena (Xena xena);
}
