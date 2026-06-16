package com.betacom.jpa.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.ForeignKey;

@Entity
@Table(name = "bici")
@Getter
@Setter
public class Bici {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idBici;

    @OneToOne
    @JoinColumn(
        name = "id_veicolo",
        unique = true,
        foreignKey = @ForeignKey(name = "fk_bici_veicolo")
    )
    private Veicolo veicolo;

    private Boolean elettrica;

    private Integer numeroMarce;
}