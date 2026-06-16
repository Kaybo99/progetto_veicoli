package com.betacom.jpa.dto.input;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VeicoloReq {

    @NotNull
    private String tipoVeicolo;

    @NotNull
    @Min(value = 2, message = "Il numero minimo di ruote è 2")
    @Max(value = 4, message = "Il numero massimo di ruote è 4")
    private Integer numeroRuote;

    @NotNull
    @Min(value = 1900, message = "L'anno deve essere maggiore di 1900")
    private Integer annoProduzione;

    @NotNull
    private String modello;

    @NotNull
    private Integer coloreId;

    @NotNull
    private Integer marcaId;

    @NotNull
    private Integer alimentazioneId;
}