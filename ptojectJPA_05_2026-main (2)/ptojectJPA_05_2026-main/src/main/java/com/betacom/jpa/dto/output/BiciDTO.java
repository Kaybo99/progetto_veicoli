package com.betacom.jpa.dto.output;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class BiciDTO {

    private Integer idBici;

    private Boolean elettrica;

    private Integer numeroMarce;

    // veicolo
    private String modello;
    private Integer annoProduzione;
    private Integer numeroRuote;

    private String colore;
    private String marca;
    private String alimentazione;
    private VeicoloDTO veicolo;
}