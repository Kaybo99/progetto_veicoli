package com.betacom.jpa.services.implementations;


import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.betacom.jpa.dto.input.AutoReq;
import com.betacom.jpa.dto.output.AutoDTO;
import com.betacom.jpa.dto.output.VeicoloDTO;
import com.betacom.jpa.mapping.AutoMap;
import com.betacom.jpa.models.Alimentazione;
import com.betacom.jpa.models.Auto;
import com.betacom.jpa.models.Colore;
import com.betacom.jpa.models.Marca;
import com.betacom.jpa.models.Veicolo;
import com.betacom.jpa.repositories.IAlimentazioneRepository;
import com.betacom.jpa.repositories.IAutoRepository;
import com.betacom.jpa.repositories.IColoreRepository;
import com.betacom.jpa.repositories.IMarcaRepository;
import com.betacom.jpa.repositories.IVeicoloRepository;
import com.betacom.jpa.services.interfaces.IAutoService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class AutoImpl implements IAutoService {

    private final IAutoRepository repA;
    private final IVeicoloRepository repV;
    private final IColoreRepository repC;
    private final IMarcaRepository repM;
    private final IAlimentazioneRepository repAl;

    @Transactional
    @Override
    public void create(AutoReq req) throws Exception {

        log.debug("create {}", req);

        
        if (repA.existsByTarga(req.getTarga()))
            throw new RuntimeException("targa già esistente");

  
        Colore colore = repC.findByNome(req.getColore())
                .orElseThrow(() -> new RuntimeException("colore non valido"));

        Marca marca = repM.findByNome(req.getMarca())
                .orElseThrow(() -> new RuntimeException("marca non valida"));

        Alimentazione alimentazione = repAl.findByTipo(req.getAlimentazione())
                .orElseThrow(() -> new RuntimeException("alimentazione non valida"));

      
        Veicolo v = new Veicolo();

        v.setTipoVeicolo("AUTO");
        v.setNumeroRuote(req.getNumeroRuote());
        v.setAnnoProduzione(req.getAnnoProduzione());
        v.setModello(req.getModello());
        v.setCategoria(req.getCategoria());

   
        v.setColore(colore);
        v.setMarca(marca);
        v.setAlimentazione(alimentazione);

        Veicolo savedV = repV.save(v);

    
        Auto a = new Auto();

        a.setVeicolo(savedV);
        a.setTarga(req.getTarga());
        a.setCilindrata(req.getCilindrata());
        a.setNumeroPorte(req.getNumeroPorte());

        repA.save(a);
    }

@Override
public AutoDTO getById(Integer id){

    log.debug("getById {}", id);

    Auto a = repA.findById(id)
            .orElseThrow(() -> new RuntimeException("auto non trovata"));

    return AutoMap.buildAutoDTO(a);
}

@Transactional
@Override
public void update(Integer id, AutoReq req) {

    log.debug("update {} {}", id, req);

    Auto a = repA.findById(id)
            .orElseThrow(() -> new RuntimeException("auto non trovata"));

    Veicolo v = a.getVeicolo();

 
    if (!a.getTarga().equals(req.getTarga())
            && repA.existsByTarga(req.getTarga())) {
        throw new RuntimeException("targa già esistente");
    }

  
    Colore colore = repC.findByNome(req.getColore())
            .orElseThrow(() -> new RuntimeException("colore non valido"));

    Marca marca = repM.findByNome(req.getMarca())
            .orElseThrow(() -> new RuntimeException("marca non valida"));

    Alimentazione alimentazione = repAl.findByTipo(req.getAlimentazione())
            .orElseThrow(() -> new RuntimeException("alimentazione non valida"));

 
    v.setNumeroRuote(req.getNumeroRuote());
    v.setAnnoProduzione(req.getAnnoProduzione());
    v.setModello(req.getModello());
    v.setCategoria(req.getCategoria());

    v.setColore(colore);
    v.setMarca(marca);
    v.setAlimentazione(alimentazione);

    // =========================
    // UPDATE AUTO
    // =========================
    a.setTarga(req.getTarga());
    a.setCilindrata(req.getCilindrata());
    a.setNumeroPorte(req.getNumeroPorte());

   
    repA.save(a);
}

@Transactional
@Override
public void delete(Integer id) {

    log.debug("delete {}", id);

    Auto a = repA.findById(id)
            .orElseThrow(() -> new RuntimeException("auto non trovata"));

  
    repA.delete(a);

    repV.delete(a.getVeicolo());
}

@Override
public List<AutoDTO> getAll() {

    log.debug("getAll");

    List<Auto> lA = repA.findAll();

    return AutoMap.buildAutoDTOList(lA);
}

}