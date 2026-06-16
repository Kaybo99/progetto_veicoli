package com.betacom.jpa.mapping;


import java.util.List;

import com.betacom.jpa.dto.output.BiciDTO;
import com.betacom.jpa.models.Bici;

public class BiciMap {

    public static List<BiciDTO> buildBiciDTOList(List<Bici> lB){

        return lB.stream()
                .map(b -> buildBiciDTO(b))
                .toList();
    }

    public static BiciDTO buildBiciDTO(Bici b) {

        return BiciDTO.builder()
                .idBici(b.getIdBici())
                .elettrica(b.getElettrica())
                .numeroMarce(b.getNumeroMarce())
                .veicolo(VeicoloMap.buildVeicoloDTO(b.getVeicolo()))
                .build();
    }
}
