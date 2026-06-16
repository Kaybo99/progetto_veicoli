package com.betacom.jpa.services.interfaces;

import java.util.List;

import com.betacom.jpa.dto.input.AutoReq;
import com.betacom.jpa.dto.input.MotoReq;
import com.betacom.jpa.dto.output.AutoDTO;
import com.betacom.jpa.dto.output.MotoDTO;

public interface IMotoService {

    void create(MotoReq req) throws Exception;

    List<MotoDTO> getAll();

    MotoDTO getById(Integer id);
    
    void update(Integer id, MotoReq req) throws Exception;

    void delete(Integer id);
}
