package it.avbo.mensa.serv.menu;

import it.avbo.mensa.model.Piatto;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

/**
 * Definisce le operazioni principali per la gestione del menu della mensa.
 */
public interface MenuService {

    /**
     * Carica l'elenco dei piatti dal file indicato.
     *
     * @param path percorso del file di testo contenente i piatti
     * @throws IOException se si verificano problemi di I/O durante la lettura
     */
    void caricaPiattiDaFile(Path path) throws IOException;

    /**
     * @return elenco immutabile dei piatti attualmente caricati.
     */
    List<Piatto> getPiatti();

    /**
     * Cerca il piatto associato al codice specificato.
     *
     * @throws PiattoNonTrovatoException se nessun piatto corrisponde al codice
     */
    Piatto cercaPerCodice(String codice) throws PiattoNonTrovatoException;
}

