package com.betacom.jpa.services.interfaces;

import java.util.List;

import com.betacom.jpa.dto.input.AutoReq;
import com.betacom.jpa.dto.input.BiciReq;
import com.betacom.jpa.dto.output.AutoDTO;
import com.betacom.jpa.dto.output.BiciDTO;

public interface IBiciService {
	
    void create(BiciReq req) throws Exception;

    List<BiciDTO> getAll();

    BiciDTO getById(Integer id);
    
    void update(Integer id, BiciReq req) throws Exception;

    void delete(Integer id);
}

