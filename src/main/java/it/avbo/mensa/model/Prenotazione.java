package it.avbo.mensa.model;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Modello che rappresenta una prenotazione effettuata da uno studente.
 */
public final class Prenotazione {

    private final LocalDate data;
    private final Piatto piatto;
    private final int quantita;

    public Prenotazione(LocalDate data, Piatto piatto, int quantita) {
        this.data = Objects.requireNonNull(data, "data");
        this.piatto = Objects.requireNonNull(piatto, "piatto");
        this.quantita = quantita;
    }

    public LocalDate getData() {
        return data;
    }

    public Piatto getPiatto() {
        return piatto;
    }

    public int getQuantita() {
        return quantita;
    }

    /**
     * Restituisce una rappresentazione compatibile con il formato di salvataggio su file.
     */
    public String toFileRecord() {
        return data + ";" + piatto.getCodice() + ";" + quantita;
    }
}

