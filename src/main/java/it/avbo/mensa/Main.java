package it.avbo.mensa;

import it.avbo.mensa.model.Piatto;
import it.avbo.mensa.model.Prenotazione;
import it.avbo.mensa.serv.menu.MenuService;
import it.avbo.mensa.serv.menu.MenuServiceFileImpl;
import it.avbo.mensa.serv.menu.PiattoNonTrovatoException;
import it.avbo.mensa.serv.prenotazioni.DatiNonValidiException;
import it.avbo.mensa.serv.prenotazioni.PrenotazioneService;
import it.avbo.mensa.serv.prenotazioni.PrenotazioneServiceFileImpl;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

/**
 * Punto di ingresso dell'applicazione a riga di comando.
 */
public final class Main {

    private static final String DEFAULT_MENU_FILE = "menu.txt";
    private static final String DEFAULT_PRENOTAZIONI_FILE = "prenotazioni.txt";

    public static void main(String[] args) {
        Path menuPath = args.length > 0 ? Path.of(args[0]) : Path.of(DEFAULT_MENU_FILE);
        Path prenotazioniPath = args.length > 1 ? Path.of(args[1]) : Path.of(DEFAULT_PRENOTAZIONI_FILE);

        MenuService menuService = new MenuServiceFileImpl();
        try {
            menuService.caricaPiattiDaFile(menuPath);
        } catch (IOException e) {
            System.err.println("Impossibile caricare il menu dal file " + menuPath + ": " + e.getMessage());
            return;
        }

        PrenotazioneService prenotazioneService = new PrenotazioneServiceFileImpl(menuService, prenotazioniPath);

        System.out.println("=== Mensa scolastica ===");
        System.out.println("Comandi disponibili: MENU, CERCA <codice>, PRENOTA <codice> <quantita>, EXIT");
        System.out.println("File menu: " + menuPath.toAbsolutePath());
        System.out.println("File prenotazioni: " + prenotazioniPath.toAbsolutePath());

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                System.out.print("> ");
                String input = scanner.nextLine().trim();

                if (input.equalsIgnoreCase("EXIT")) {
                    running = false;
                } else if (input.equalsIgnoreCase("MENU")) {
                    stampaMenu(menuService.getPiatti());
                } else if (input.toUpperCase().startsWith("CERCA")) {
                    gestisciRicerca(menuService, input);
                } else if (input.toUpperCase().startsWith("PRENOTA")) {
                    gestisciPrenotazione(prenotazioneService, input);
                } else if (input.isBlank()) {
                    // ignora
                } else {
                    System.out.println("Comando non riconosciuto. Comandi: MENU, CERCA <codice>, PRENOTA <codice> <quantita>, EXIT.");
                }
            }
        }

        System.out.println("Chiusura applicazione. Arrivederci!");
    }

    private static void stampaMenu(List<Piatto> piatti) {
        if (piatti.isEmpty()) {
            System.out.println("Nessun piatto disponibile.");
            return;
        }
        System.out.println("--- Menu della mensa ---");
        for (Piatto piatto : piatti) {
            System.out.printf("%s - %s (%.2f €)%n", piatto.getCodice(), piatto.getNome(), piatto.getPrezzo());
        }
    }

    private static void gestisciRicerca(MenuService menuService, String input) {
        String[] tokens = input.split("\\s+");
        if (tokens.length < 2) {
            System.out.println("Uso corretto: CERCA <codice>");
            return;
        }
        String codice = tokens[1];
        try {
            Piatto piatto = menuService.cercaPerCodice(codice);
            System.out.println("Dettagli piatto:");
            System.out.println("Codice: " + piatto.getCodice());
            System.out.println("Nome: " + piatto.getNome());
            System.out.println("Prezzo: " + String.format("%.2f €", piatto.getPrezzo()));
            System.out.println("Descrizione: " + piatto.getDescrizione());
        } catch (PiattoNonTrovatoException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void gestisciPrenotazione(PrenotazioneService prenotazioneService, String input) {
        String[] tokens = input.split("\\s+");
        if (tokens.length < 3) {
            System.out.println("Uso corretto: PRENOTA <codice> <quantita>");
            return;
        }

        String codice = tokens[1];
        int quantita;
        try {
            quantita = Integer.parseInt(tokens[2]);
        } catch (NumberFormatException ex) {
            System.out.println("La quantità deve essere un numero intero.");
            return;
        }

        try {
            Prenotazione prenotazione = prenotazioneService.registraPrenotazione(codice, quantita);
            System.out.println("Prenotazione registrata: " + prenotazione.toFileRecord());
        } catch (DatiNonValidiException | PiattoNonTrovatoException ex) {
            System.out.println(ex.getMessage());
        } catch (IOException ex) {
            System.out.println("Errore durante il salvataggio della prenotazione: " + ex.getMessage());
        }
    }
}

