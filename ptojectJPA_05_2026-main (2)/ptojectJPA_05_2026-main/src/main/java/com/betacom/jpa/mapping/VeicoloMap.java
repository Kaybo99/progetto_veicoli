package com.betacom.jpa.mapping;

import java.util.List;

import com.betacom.jpa.dto.output.VeicoloDTO;
import com.betacom.jpa.models.Veicolo;

public class VeicoloMap {

    public static List<VeicoloDTO> buildVeicoloDTOList(List<Veicolo> lV){

        return lV.stream()
                .map(v -> buildVeicoloDTO(v))
                .toList();
    }

    public static VeicoloDTO buildVeicoloDTO(Veicolo v) {

        return VeicoloDTO.builder()
                .id(v.getIdVeicolo())
                .tipoVeicolo(v.getTipoVeicolo())
                .numeroRuote(v.getNumeroRuote())
                .annoProduzione(v.getAnnoProduzione())
                .modello(v.getModello())
                .categoria(v.getCategoria())
                .colore(v.getColore() == null ? null : v.getColore().getNome())
                .marca(v.getMarca() == null ? null : v.getMarca().getNome())
                .alimentazione(v.getAlimentazione() == null ? null : v.getAlimentazione().getTipo())
                .build();
    }
}