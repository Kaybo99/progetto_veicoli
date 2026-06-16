package com.betacom.jpa.services.implementations;

import java.util.List;

import org.springframework.stereotype.Service;

import com.betacom.jpa.dto.input.BiciReq;
import com.betacom.jpa.dto.output.BiciDTO;
import com.betacom.jpa.mapping.BiciMap;
import com.betacom.jpa.models.Alimentazione;
import com.betacom.jpa.models.Bici;
import com.betacom.jpa.models.Colore;
import com.betacom.jpa.models.Marca;
import com.betacom.jpa.models.Veicolo;
import com.betacom.jpa.repositories.IAlimentazioneRepository;
import com.betacom.jpa.repositories.IBiciRepositoy;
import com.betacom.jpa.repositories.IColoreRepository;
import com.betacom.jpa.repositories.IMarcaRepository;
import com.betacom.jpa.repositories.IVeicoloRepository;
import com.betacom.jpa.services.interfaces.IBiciService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class BiciImpl implements IBiciService {

    private final IBiciRepositoy repB;
    private final IVeicoloRepository repV;
    private final IColoreRepository repC;
    private final IMarcaRepository repM;
    private final IAlimentazioneRepository repAl;

    // =========================
    // CREATE
    // =========================
    @Transactional
    @Override
    public void create(BiciReq req) throws Exception {

        log.debug("create bici {}", req);

        Colore colore = repC.findByNome(req.getColore())
                .orElseThrow(() -> new RuntimeException("colore non valido"));

        Marca marca = repM.findByNome(req.getMarca())
                .orElseThrow(() -> new RuntimeException("marca non valida"));

        Alimentazione alimentazione = repAl.findByTipo(req.getAlimentazione())
                .orElseThrow(() -> new RuntimeException("alimentazione non valida"));

        Veicolo v = new Veicolo();

        v.setTipoVeicolo("BICI");
        v.setNumeroRuote(req.getNumeroRuote());
        v.setAnnoProduzione(req.getAnnoProduzione());
        v.setModello(req.getModello());
        v.setCategoria(req.getCategoria());

        v.setColore(colore);
        v.setMarca(marca);
        v.setAlimentazione(alimentazione);

        Veicolo savedV = repV.save(v);

        Bici b = new Bici();

        b.setVeicolo(savedV);
     

        repB.save(b);
    }

    // =========================
    // GET ALL
    // =========================
    @Override
    public List<BiciDTO> getAll() {

        log.debug("getAll");

        List<Bici> list = repB.findAll();

        return BiciMap.buildBiciDTOList(list);
    }

    // =========================
    // GET BY ID
    // =========================
    @Override
    public BiciDTO getById(Integer id) {

        log.debug("getById {}", id);

        Bici b = repB.findById(id)
                .orElseThrow(() -> new RuntimeException("bici non trovata"));

        return BiciMap.buildBiciDTO(b);
    }

    // =========================
    // UPDATE
    // =========================
    @Transactional
    @Override
    public void update(Integer id, BiciReq req) throws Exception {

        log.debug("update {} {}", id, req);

        Bici b = repB.findById(id)
                .orElseThrow(() -> new RuntimeException("bici non trovata"));

        Veicolo v = b.getVeicolo();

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



        repB.save(b);
    }

    // =========================
    // DELETE
    // =========================
    @Transactional
    @Override
    public void delete(Integer id) {

        log.debug("delete {}", id);

        Bici b = repB.findById(id)
                .orElseThrow(() -> new RuntimeException("bici non trovata"));

        repB.delete(b);

        repV.delete(b.getVeicolo());
    }
}