package com.betacom.veicoli.servizi;

import java.util.List;

import Dao.BiciDAO;
import com.betacom.veicoli.models.Bici;

public class BiciService {

    private BiciDAO biciDAO = new BiciDAO();

    public void insert(Bici bici) throws Exception {
        biciDAO.insert(bici);
    }

    public List<Bici> findAll() throws Exception {
        return biciDAO.findAll();
    }

    public Bici findById(int id) throws Exception {
        return biciDAO.findById(id);
    }

    public void delete(int id) throws Exception {
        biciDAO.delete(id);
    }

    public void update(Bici bici) throws Exception {
        biciDAO.update(bici);
    }
}