package com.its.gestioneplayersdb.service.serviceimpl;

import com.its.gestioneplayersdb.entity.Player;
import com.its.gestioneplayersdb.entitydto.PlayerDto;
import com.its.gestioneplayersdb.error.RisorsaNonTrovataException;
import com.its.gestioneplayersdb.repository.PlayerRepository;
import com.its.gestioneplayersdb.service.PlayerMapper;
import com.its.gestioneplayersdb.service.PlayerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PlayerServiceImpl implements PlayerService {
    @Autowired
    PlayerRepository playerRepository;

    @Override
    public List<PlayerDto> get(Long id) {
        List<PlayerDto> listaProdottoDTO = new ArrayList<>();
        if (id == null) {
            List<Player> players = playerRepository.findAll();
            for (Player p : players) {
                listaProdottoDTO.add(PlayerMapper.toDTO(p));
            }
        } else {

            Player prod = playerRepository.findById(id)
                    .orElseThrow(() -> new RisorsaNonTrovataException("Player con ID " + id + " non trovato nel database."));
            listaProdottoDTO.add(PlayerMapper.toDTO(prod));
        }
        return listaProdottoDTO;
    }

    @Override
    public String update(PlayerDto dto) {
        String msg="";

        if (dto.getId()!=null){
            Optional<Player> playerX = playerRepository.findById(dto.getId());
            if (playerX.isPresent()) {
                Player p = playerX.get();
                p.setNome(dto.getNome());
                p.setCognome(dto.getCognome());
                p.setSquadra(dto.getSquadra());
                p.setRuolo((dto.getRuolo()));
                p.setNazione(dto.getNazione());
                p.setNumero(dto.getNumero());
                playerRepository.save(p);
                return "Player modificato con successo";
            }

        } else {
            if (dto.getNome() != null && dto.getCognome() != null &&
                    dto.getSquadra() != null && dto.getRuolo() != null
                    && dto.getNazione() != null && dto.getNumero() != null) {
                Player p = PlayerMapper.toEntity(dto);
                playerRepository.save(p);
                msg = "Player aggiunto con successo!";
            } else {
                msg = "Impossibile aggiungere player: valorizzare tutti i campi con valori validi !";
            }

            } return msg;
    }

    @Override
    public String delete(Long id) {
        if(playerRepository.existsById(id)){
            playerRepository.deleteById(id);
            return "Player eliminato con successo.";
        } else {
            return "Id Persona non presente.";
        }return "";
    }

}
