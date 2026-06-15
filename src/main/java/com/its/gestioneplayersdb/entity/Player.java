package com.its.gestioneplayersdb.entity;

import jakarta.persistence.*;
import lombok.*;

@Table(name= "Players")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String nome;
    private String cognome;
    private String squadra;
    private String ruolo;

    private String numero;
    private String nazione;

}
