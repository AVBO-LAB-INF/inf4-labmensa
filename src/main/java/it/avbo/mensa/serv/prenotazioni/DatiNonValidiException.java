package it.avbo.mensa.serv.prenotazioni;

/**
 * Eccezione personalizzata lanciata quando i dati inseriti dall'utente non sono validi.
 */
public class DatiNonValidiException extends Exception {

    public DatiNonValidiException(String message) {
        super(message);
    }
}

