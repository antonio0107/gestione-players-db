package com.its.gestioneplayersdb.controller;

import com.its.gestioneplayersdb.entity.Player;
import com.its.gestioneplayersdb.entitydto.PlayerDto;
import com.its.gestioneplayersdb.service.PlayerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/players")
public class PlayersController {

    @Autowired
    private PlayerService playerService;

    @GetMapping
    public ResponseEntity<List<PlayerDto>> get(@RequestParam(name = "id", required = false) Long id) {
        return ResponseEntity.ok(playerService.get(id));
    }

    @PostMapping("/aggiorna-lista")
    public String update(@RequestBody PlayerDto dto) {
        return playerService.update(dto);
    }
    @DeleteMapping("/cancella/{id}")
        public String delete(@PathVariable Long id){
        return playerService.delete(id);
    }
}
