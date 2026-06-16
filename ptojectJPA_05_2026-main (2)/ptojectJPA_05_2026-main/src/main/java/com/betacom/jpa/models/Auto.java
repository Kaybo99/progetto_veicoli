package com.betacom.jpa.models;

import jakarta.persistence.Column;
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
@Table(name = "auto")
@Getter
@Setter
public class Auto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idAuto;

    @OneToOne
    @JoinColumn(
        name = "id_veicolo",
        unique = true,
        foreignKey = @ForeignKey(name = "fk_auto_veicolo")
    )
    private Veicolo veicolo;

    @Column(nullable = false, unique = true)
    private String targa;

    private Integer cilindrata;

    private Integer numeroPorte;
}