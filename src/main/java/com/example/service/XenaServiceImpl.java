package com.example.service;

import com.example.dao.XenaDAO;
import com.example.entity.Xena;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class XenaServiceImpl implements XenaService {
    private final XenaDAO xenaDAO;

    @Autowired
    public XenaServiceImpl (XenaDAO xenaDAO) {
        this.xenaDAO=xenaDAO;
    }

    public List<Xena> getAllXenas () {
        return xenaDAO.getAllXenas();
    }

    public Xena getXena (Integer id) {
        return xenaDAO.getXena(id);
    }

    public void createXena (Xena xena) {
        xenaDAO.createXena(xena);
    }

    public void updateXena (Xena xena) {
        xenaDAO.updateXena(xena);
    }

    public void deleteXena (Xena xena) {
        xenaDAO.deleteXena(xena);
    }

}
