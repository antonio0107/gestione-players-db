package com.its.gestioneplayersdb.service;

import com.its.gestioneplayersdb.entity.Player;
import com.its.gestioneplayersdb.entitydto.PlayerDto;

import java.util.List;

public interface PlayerService {
    List<PlayerDto> get(Long id);

    String update(PlayerDto dto);

    String delete(Long id);
}
