package com.betacom.jpa.dto.input;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
@Getter
@Setter
public class MotoReq {

    private Integer veicoloId;

    private String targa;
    @NotNull
    @Positive(message = "La cilindrata deve essere maggiore di 0")
    private Integer cilindrata;
    
    @NotNull(message = "colore obbligatorio")
    private String colore;
    
    @NotNull(message = "marca obbligatoria")
    private String marca;

    @NotNull(message = "alimentazione obbligatoria")
    private String alimentazione;
    
    @NotNull(message = "annoProduzione obbligatorio")
    @Min(value = 1900, message = "Anno produzione minimo 1900")
    private Integer annoProduzione;

    @NotNull(message = "modello obbligatorio")
    private String modello;

    @NotNull(message = "categoria obbligatoria")
    private String categoria;

}