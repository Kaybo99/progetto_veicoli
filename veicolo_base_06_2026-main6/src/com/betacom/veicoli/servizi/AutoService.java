package com.betacom.veicoli.servizi;

import java.util.List;

import Dao.AutoDAO;
import com.betacom.veicoli.models.Auto;

public class AutoService {

    private AutoDAO autoDAO = new AutoDAO();

    public void insert(Auto auto) throws Exception {
        autoDAO.insert(auto);
    }

    public List<Auto> findAll() throws Exception {
        return autoDAO.findAll();
    }

    public Auto findById(int id) throws Exception {
        return autoDAO.findById(id);
    }

    public void delete(int id) throws Exception {
        autoDAO.delete(id);
    }

    public void update(Auto auto) throws Exception {
        autoDAO.update(auto);
    }
}