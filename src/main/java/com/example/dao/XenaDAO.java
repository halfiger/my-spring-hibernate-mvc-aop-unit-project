package com.example.dao;

import com.example.entity.Xena;

import java.util.List;

public interface XenaDAO {
public List<Xena> getAllXenas();
public Xena getXena(Integer id);
public void createXena (Xena xena);
public void updateXena (Xena xena);
public void deleteXena (Xena xena);
}
