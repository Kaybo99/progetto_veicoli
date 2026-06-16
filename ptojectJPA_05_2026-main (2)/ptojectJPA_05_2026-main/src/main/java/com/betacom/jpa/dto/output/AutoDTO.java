package com.betacom.jpa.dto.output;

import java.time.LocalDate;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Builder
public class AutoDTO {

    private Integer idAuto;

    private String targa;

    private Integer cilindrata;

    private Integer numeroPorte;

    // dati veicolo
    private String modello;
    private Integer annoProduzione;
    private Integer numeroRuote;

    private String colore;
    private String marca;
    private String alimentazione;
    private VeicoloDTO veicolo;
}