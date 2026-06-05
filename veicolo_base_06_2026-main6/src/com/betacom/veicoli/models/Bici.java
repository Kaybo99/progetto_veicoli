package com.betacom.veicoli.models;

import lombok.Getter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@Getter
@ToString(callSuper = true)
@SuperBuilder
public class Bici extends Veicolo {

    private boolean elettrica;
    private int numeroMarce;

    @Override
    public String getTarga() {
        return "N/A";
    }
}

