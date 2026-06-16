package com.betacom.jpa.models;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.ForeignKey;

@Getter
@Setter
@Entity
@Table(name = "veicolo")

public class Veicolo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idVeicolo;

    private String tipoVeicolo;

    private Integer numeroRuote;

    private String categoria;

    private Integer annoProduzione;

    private String modello;

    // 🔥 RELAZIONI

    @ManyToOne
    @JoinColumn(
        name = "id_colore",
        foreignKey = @ForeignKey(name = "fk_veicolo_colore")
    )
    private Colore colore;

    @ManyToOne
    @JoinColumn(
        name = "id_marca",
        foreignKey = @ForeignKey(name = "fk_veicolo_marca")
    )
    private Marca marca;

    @ManyToOne
    @JoinColumn(
        name = "id_alimentazione",
        foreignKey = @ForeignKey(name = "fk_veicolo_alimentazione")
    )
    private Alimentazione alimentazione;
}