package com.its.gestioneplayersdb.entitydto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PlayerDto {

    private Long id;
    private String nome;
    private String cognome;
    private String squadra;
    private String ruolo;
    private String numero;
    private String nazione;
}
