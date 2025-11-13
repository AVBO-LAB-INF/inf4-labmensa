package it.avbo.mensa.serv.prenotazioni;

import it.avbo.mensa.model.Prenotazione;
import it.avbo.mensa.model.Piatto;
import it.avbo.mensa.serv.menu.MenuService;
import it.avbo.mensa.serv.menu.PiattoNonTrovatoException;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.util.Objects;

/**
 * Implementazione del servizio di prenotazione basata su file di testo.
 */
public class PrenotazioneServiceFileImpl implements PrenotazioneService {

    private final MenuService menuService;
    private final Path filePrenotazioni;

    public PrenotazioneServiceFileImpl(MenuService menuService, Path filePrenotazioni) {
        this.menuService = Objects.requireNonNull(menuService, "menuService");
        this.filePrenotazioni = Objects.requireNonNull(filePrenotazioni, "filePrenotazioni");
    }

    @Override
    public Prenotazione registraPrenotazione(String codicePiatto, int quantita)
            throws DatiNonValidiException, PiattoNonTrovatoException, IOException {
        if (quantita <= 0) {
            throw new DatiNonValidiException("La quantità deve essere un numero positivo.");
        }

        Piatto piatto = menuService.cercaPerCodice(codicePiatto);
        Prenotazione prenotazione = new Prenotazione(LocalDate.now(), piatto, quantita);

        // Lasciamo propagare l'IOException così che il chiamante possa decidere come reagire.
        try (BufferedWriter writer = Files.newBufferedWriter(
                filePrenotazioni,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND)) {
            writer.write(prenotazione.toFileRecord());
            writer.newLine();
        }

        return prenotazione;
    }
}

