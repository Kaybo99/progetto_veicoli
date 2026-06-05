package com.betacom.veicoli.models;

import lombok.Getter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@Getter
@ToString(callSuper = true)
@SuperBuilder
public class Auto extends Veicolo {

    private String targa;
    private int cilindrata;
    private int numeroPorte;

    @Override
    public String getTarga() {
        return targa;
    }
}