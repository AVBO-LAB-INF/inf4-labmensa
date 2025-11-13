package it.avbo.mensa.serv.prenotazioni;

import it.avbo.mensa.model.Prenotazione;
import it.avbo.mensa.serv.menu.PiattoNonTrovatoException;

import java.io.IOException;

/**
 * Gestisce la registrazione delle prenotazioni.
 */
public interface PrenotazioneService {

    /**
     * Registra una prenotazione per il piatto specificato.
     *
     * @param codicePiatto codice del piatto
     * @param quantita     quantità richiesta
     * @return la prenotazione creata
     * @throws DatiNonValidiException     se la quantità non è valida
     * @throws PiattoNonTrovatoException  se il piatto non esiste
     * @throws IOException                se avvengono errori durante la scrittura su file
     */
    Prenotazione registraPrenotazione(String codicePiatto, int quantita)
            throws DatiNonValidiException, PiattoNonTrovatoException, IOException;
}

