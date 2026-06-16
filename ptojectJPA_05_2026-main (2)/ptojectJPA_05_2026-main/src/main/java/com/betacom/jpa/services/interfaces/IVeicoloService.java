package com.betacom.jpa.services.interfaces;

import java.util.List;

import com.betacom.jpa.dto.input.VeicoloReq;
import com.betacom.jpa.dto.output.VeicoloDTO;

public interface IVeicoloService {

    void create(VeicoloReq req) throws Exception;

    List<VeicoloDTO> getAll();

    VeicoloDTO getById(Integer id);
    
    void update(Integer id, VeicoloReq req) throws Exception;

    void delete(Integer id);
}