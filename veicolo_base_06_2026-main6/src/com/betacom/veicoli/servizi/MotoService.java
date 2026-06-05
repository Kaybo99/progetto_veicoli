package com.betacom.veicoli.servizi;


import java.util.List;

import Dao.MotoDAO;
import com.betacom.veicoli.models.Moto;

public class MotoService {

    private MotoDAO motoDAO = new MotoDAO();

    public void insert(Moto moto) throws Exception {
        motoDAO.insert(moto);
    }

    public List<Moto> findAll() throws Exception {
        return motoDAO.findAll();
    }

    public Moto findById(int id) throws Exception {
        return motoDAO.findById(id);
    }

    public void delete(int id) throws Exception {
        motoDAO.delete(id);
    }

    public void update(Moto moto) throws Exception {
        motoDAO.update(moto);
    }
}