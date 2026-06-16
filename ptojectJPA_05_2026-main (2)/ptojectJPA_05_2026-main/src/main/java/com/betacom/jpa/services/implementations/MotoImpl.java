package com.betacom.jpa.services.implementations;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.betacom.jpa.dto.input.MotoReq;
import com.betacom.jpa.dto.output.MotoDTO;
import com.betacom.jpa.mapping.MotoMap;
import com.betacom.jpa.models.Alimentazione;
import com.betacom.jpa.models.Colore;
import com.betacom.jpa.models.Marca;
import com.betacom.jpa.models.Moto;
import com.betacom.jpa.models.Veicolo;
import com.betacom.jpa.repositories.IAlimentazioneRepository;
import com.betacom.jpa.repositories.IColoreRepository;
import com.betacom.jpa.repositories.IMotoRepository;
import com.betacom.jpa.repositories.IMarcaRepository;
import com.betacom.jpa.repositories.IVeicoloRepository;
import com.betacom.jpa.services.interfaces.IMotoService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class MotoImpl implements IMotoService {

    private final IMotoRepository repM;
    private final IVeicoloRepository repV;
    private final IColoreRepository repC;
    private final IMarcaRepository repMa;
    private final IAlimentazioneRepository repAl;


    @Transactional
    @Override
    public void create(MotoReq req) throws Exception {

        log.debug("create moto {}", req);

        // FK ENTITIES
        Colore colore = repC.findByNome(req.getColore())
                .orElseThrow(() -> new RuntimeException("colore non valido"));

        Marca marca = repMa.findByNome(req.getMarca())
                .orElseThrow(() -> new RuntimeException("marca non valida"));

        Alimentazione alimentazione = repAl.findByTipo(req.getAlimentazione())
                .orElseThrow(() -> new RuntimeException("alimentazione non valida"));

        
        Veicolo v = new Veicolo();

        v.setTipoVeicolo("MOTO");
        v.setNumeroRuote(2);
        v.setAnnoProduzione(req.getAnnoProduzione());
        v.setModello(req.getModello());
        v.setCategoria(req.getCategoria());

        v.setColore(colore);
        v.setMarca(marca);
        v.setAlimentazione(alimentazione);

        Veicolo savedV = repV.save(v);

        // =========================
        // MOTO
        // =========================
        Moto m = new Moto();

        m.setVeicolo(savedV);
        m.setTarga(req.getTarga());
        m.setCilindrata(req.getCilindrata());

        repM.save(m);
    }

    
    @Override
    public List<MotoDTO> getAll() {

        List<Moto> list = repM.findAll();
        return MotoMap.buildMotoDTOList(list);
    }

   
    @Override
    public MotoDTO getById(Integer id) {

        Moto m = repM.findById(id)
                .orElseThrow(() -> new RuntimeException("moto non trovata"));

        return MotoMap.buildMotoDTO(m);
    }

  
    @Transactional
    @Override
    public void update(Integer id, MotoReq req) throws Exception {

        Moto m = repM.findById(id)
                .orElseThrow(() -> new RuntimeException("moto non trovata"));

        Veicolo v = m.getVeicolo();

        Colore colore = repC.findByNome(req.getColore())
                .orElseThrow(() -> new RuntimeException("colore non valido"));

        Marca marca = repMa.findByNome(req.getMarca())
                .orElseThrow(() -> new RuntimeException("marca non valida"));

        Alimentazione alimentazione = repAl.findByTipo(req.getAlimentazione())
                .orElseThrow(() -> new RuntimeException("alimentazione non valida"));

        v.setAnnoProduzione(req.getAnnoProduzione());
        v.setModello(req.getModello());
        v.setCategoria(req.getCategoria());

        v.setColore(colore);
        v.setMarca(marca);
        v.setAlimentazione(alimentazione);

        m.setTarga(req.getTarga());
        m.setCilindrata(req.getCilindrata());

        repM.save(m);
    }

  
    @Transactional
    @Override
    public void delete(Integer id) {

        Moto m = repM.findById(id)
                .orElseThrow(() -> new RuntimeException("moto non trovata"));

        repM.delete(m);
        repV.delete(m.getVeicolo());
    }
}