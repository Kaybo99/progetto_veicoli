package com.betacom.jpa.dto.output;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Builder
public class VeicoloDTO {

    private Integer id;

    private String tipoVeicolo;

    private Integer numeroRuote;

    private Integer annoProduzione;

    private String modello;

    private String categoria;

    private String colore;

    private String marca;

    private String alimentazione;
}