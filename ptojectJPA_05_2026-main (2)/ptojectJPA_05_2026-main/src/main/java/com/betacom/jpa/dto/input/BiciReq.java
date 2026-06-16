package com.betacom.jpa.dto.input;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BiciReq {

    private Integer veicoloId;

    private Boolean elettrica;
    private Integer numeroMarce;
    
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
