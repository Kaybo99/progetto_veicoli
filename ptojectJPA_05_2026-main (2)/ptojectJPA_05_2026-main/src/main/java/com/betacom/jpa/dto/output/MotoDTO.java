package com.betacom.jpa.dto.output;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class MotoDTO {

    private Integer idMoto;

    private String targa;

    private Integer cilindrata;

    // veicolo
    private String modello;
    private Integer annoProduzione;
    private Integer numeroRuote;

    private String colore;
    private String marca;
    private String alimentazione;
    private VeicoloDTO veicolo;
}