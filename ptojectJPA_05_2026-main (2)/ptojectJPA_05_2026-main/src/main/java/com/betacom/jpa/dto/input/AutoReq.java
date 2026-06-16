package com.betacom.jpa.dto.input;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AutoReq {

    // =====================
    // AUTO
    // =====================

    @NotNull(message = "targa obbligatoria")
    private String targa;

    @NotNull(message = "cilindrata obbligatoria")
    @Positive(message = "La cilindrata deve essere maggiore di 0")
    private Integer cilindrata;

    @NotNull(message = "numero porte obbligatorio")
    @Min(value = 2, message = "Numero porte minimo 2")
    @Max(value = 5, message = "Numero porte massimo 5")
    private Integer numeroPorte;

    // =====================
    // VEICOLO
    // =====================

    @NotNull(message = "tipoVeicolo obbligatorio")
    private String tipoVeicolo;

    @NotNull(message = "numeroRuote obbligatorio")
    @Min(value = 2, message = "Numero ruote minimo 2")
    @Max(value = 4, message = "Numero ruote massimo 4")
    private Integer numeroRuote;

    @NotNull(message = "annoProduzione obbligatorio")
    @Min(value = 1900, message = "Anno produzione minimo 1900")
    private Integer annoProduzione;

    @NotNull(message = "modello obbligatorio")
    private String modello;

    @NotNull(message = "categoria obbligatoria")
    private String categoria;

    @NotNull(message = "colore obbligatorio")
    private String colore;

    @NotNull(message = "marca obbligatoria")
    private String marca;

    @NotNull(message = "alimentazione obbligatoria")
    private String alimentazione;
}