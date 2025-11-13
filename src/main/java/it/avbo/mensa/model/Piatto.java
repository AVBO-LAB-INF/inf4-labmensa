package it.avbo.mensa.model;

import java.util.Objects;

/**
 * Rappresenta un piatto del menu della mensa scolastica.
 */
public final class Piatto {

    private final String codice;
    private final String nome;
    private final double prezzo;
    private final String descrizione;

    public Piatto(String codice, String nome, double prezzo, String descrizione) {
        this.codice = Objects.requireNonNull(codice, "codice");
        this.nome = Objects.requireNonNull(nome, "nome");
        this.descrizione = Objects.requireNonNullElse(descrizione, "");
        this.prezzo = prezzo;
    }

    public String getCodice() {
        return codice;
    }

    public String getNome() {
        return nome;
    }

    public double getPrezzo() {
        return prezzo;
    }

    public String getDescrizione() {
        return descrizione;
    }

    @Override
    public String toString() {
        return codice + " - " + nome + " (" + String.format("%.2f", prezzo) + "€)";
    }
}

