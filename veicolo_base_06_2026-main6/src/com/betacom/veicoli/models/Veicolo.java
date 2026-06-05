package com.betacom.veicoli.models;

import lombok.Getter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@Getter
@ToString
@SuperBuilder
public abstract class Veicolo {

    protected int id;

    protected String tipoVeicolo;

    protected int numeroRuote;

    protected int idAlimentazione;
    protected int idColore;
    protected int idMarca;

    protected String categoria;
    protected int annoProduzione;
    protected String modello;

    public abstract String getTarga();
}

