package it.avbo.mensa.serv.menu;

import it.avbo.mensa.model.Piatto;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Implementazione basata su file del {@link MenuService}.
 */
public class MenuServiceFileImpl implements MenuService {

    private final List<Piatto> piatti = new ArrayList<>();

    @Override
    public void caricaPiattiDaFile(Path path) throws IOException {
        // Uso esplicitamente Reader/Writer (anziché stream binari) perché il dominio è testuale.
        // Il try-with-resources garantisce la chiusura della risorsa, in modo da evitare leak.
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            piatti.clear();
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank() || line.startsWith("#")) {
                    continue;
                }
                String[] parti = line.split(";");
                if (parti.length < 4) {
                    System.err.println("Formato riga non valido: " + line);
                    continue;
                }
                String codice = parti[0].trim();
                String nome = parti[1].trim();
                double prezzo;
                try {
                    prezzo = Double.parseDouble(parti[2].trim());
                } catch (NumberFormatException ex) {
                    // Gestiamo localmente per isolare l'eccezione unchecked e fornire una traccia utile.
                    System.err.println("Prezzo non numerico per il piatto " + codice + ": " + parti[2]);
                    continue;
                }
                String descrizione = parti[3].trim();
                piatti.add(new Piatto(codice, nome, prezzo, descrizione));
            }
        }
    }

    @Override
    public List<Piatto> getPiatti() {
        return Collections.unmodifiableList(piatti);
    }

    @Override
    public Piatto cercaPerCodice(String codice) throws PiattoNonTrovatoException {
        return piatti.stream()
                .filter(p -> p.getCodice().equalsIgnoreCase(codice))
                .findFirst()
                .orElseThrow(() -> new PiattoNonTrovatoException(codice));
    }
}

