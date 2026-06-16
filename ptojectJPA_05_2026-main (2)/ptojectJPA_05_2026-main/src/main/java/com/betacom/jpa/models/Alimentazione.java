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

@Entity
@Table(name = "alimentazione")
@Getter
@Setter
public class Alimentazione {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idAlimentazione;

    @Column(unique = true, nullable = false)
    private String tipo;
}

