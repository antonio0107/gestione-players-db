package com.its.gestioneplayersdb.error;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * L'annotazione @Hidden dice a Swagger: "Ignora questa classe, non scansionarla!"
 * L'annotazione @ResponseStatus associa direttamente lo stato 404 a questa eccezione.
 */

@ResponseStatus(HttpStatus.NOT_FOUND)
public class RisorsaNonTrovataException extends RuntimeException {
    public RisorsaNonTrovataException(String messaggio) {
        super(messaggio);
    }
}
