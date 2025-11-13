package it.avbo.mensa.serv.menu;

/**
 * Eccezione personalizzata lanciata quando non viene trovato un piatto.
 */
public class PiattoNonTrovatoException extends Exception {

    public PiattoNonTrovatoException(String codice) {
        super("Nessun piatto trovato con codice: " + codice);
    }
}

