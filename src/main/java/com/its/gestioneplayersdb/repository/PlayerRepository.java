package com.its.gestioneplayersdb.repository;

import com.its.gestioneplayersdb.entity.Player;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerRepository extends JpaRepository<Player, Long> {
}
