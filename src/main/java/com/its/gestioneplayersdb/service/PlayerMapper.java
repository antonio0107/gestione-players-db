package com.its.gestioneplayersdb.service;

import com.its.gestioneplayersdb.entity.Player;
import com.its.gestioneplayersdb.entitydto.PlayerDto;

public class PlayerMapper {

    // Da Entity a DTO (Uscita verso il client)
    public static PlayerDto toDTO(Player player) {
        if (player == null) return null;
        return PlayerDto.builder()
                .id(player.getId())
                .nome(player.getNome())
                .cognome(player.getCognome())
                .squadra(player.getSquadra())
                .ruolo(player.getRuolo())
                .numero(null)
                .nazione(null)
                .build();
    }

    // Da DTO a Entity (Ingresso dal client)
    public static Player toEntity(PlayerDto dto) {
        if (dto == null) return null;
        return Player.builder()
                .id(dto.getId())
                .nome(dto.getNome())
                .cognome(dto.getCognome())
                .squadra(dto.getSquadra())
                .ruolo(dto.getRuolo())
                .numero(dto.getNumero())
                .nazione(dto.getNazione())
                // I campi sensibili rimarranno null o gestiti dal database
                .build();
    }
}
