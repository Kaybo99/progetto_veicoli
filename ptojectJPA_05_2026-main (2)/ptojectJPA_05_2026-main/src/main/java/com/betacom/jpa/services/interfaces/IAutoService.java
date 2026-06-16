package com.betacom.jpa.services.interfaces;

import java.util.List;

import com.betacom.jpa.dto.input.AutoReq;
import com.betacom.jpa.dto.input.VeicoloReq;
import com.betacom.jpa.dto.output.AutoDTO;
import com.betacom.jpa.dto.output.VeicoloDTO;

public interface IAutoService {

    void create(AutoReq req) throws Exception;

   List<AutoDTO> getAll();

    AutoDTO getById(Integer id);
    
    void update(Integer id, AutoReq req) throws Exception;

    void delete(Integer id);
}