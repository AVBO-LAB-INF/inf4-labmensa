
# Esercitazione mensa scolastica

## Obiettivo

Realizzare in Java una semplice applicazione a riga di comando che simuli la gestione semplificata di una mensa scolastica, applicando le nozioni teoriche viste a lezione:

1. Uso delle **interfacce** per modularizzare il codice e separare il contratto dalle implementazioni concrete.
2. Gestione delle **eccezioni**, sia standard che **personalizzate**.
3. Lettura e scrittura di dati da e verso **file di testo**.

## Specifiche

Si supponga che la scuola desideri un programma per gestire i piatti disponibili alla mensa e registrare le prenotazioni giornaliere.

Il programma dovrà:

- Caricare da file l’elenco dei piatti disponibili.
- Permettere di visualizzare il menu e cercare un piatto per codice.
- Registrare le prenotazioni degli studenti.
- Salvare le prenotazioni su file.

### Caricamento piatti da file
All’avvio, il programma deve leggere da un file (es. `menu.txt`) i piatti disponibili.

Ogni riga del file ha formato:

```
codice;nome;prezzo;descrizione
```
Ad esempio:
 ```
P01;Gnocchi al ragù;4.50;Gnocchi di patate con ragù alla bolognese
P02;Trofie al pesto;4.20;Pasta fresca con pesto alla genovese senz'aglio
```

- Se il file non esiste o non è leggibile, l’errore deve essere gestito correttamente.

### Visualizzazione del menu e ricerca per codice
L’utente deve poter visualizzare tutti i piatti (codice, nome, prezzo).

Se l’utente inserisce un codice, il programma mostra i dettagli del piatto, compresa la descrizione.
Se invece il codice non esiste, viene lanciata un’eccezione personalizzata (`PiattoNonTrovatoException`).


### Registrazione di una prenotazione
L'utente seleziona un piatto e indica la quantità da prenotare, inserendo:
`CODICE,QTA`, ad esempio `P01, 2`.

Il programma a questo punto deve salvare **in append** la prenotazione su file (`prenotazioni.txt`) nel formato:

```
data;codicePiatto;quantita
```

Se la quantità è non valida, deve essere generata un’eccezione personalizzata (`DatiNonValidiException`).

### Chiusura del programma
Il programma deve terminare solo quando l'utente digita `EXIT`, effettuando quindi una scelta esplicita di terminazione del proigramma.

Quando viene richiesta la terminazione del programma, **tutte** le risorse devono essere rilasciate correttamente.

---

## Requisiti tecnici obbligatori

### 1. Interfacce e modularizzazione

Deve esistere almeno **una interfaccia** che definisca le operazioni principali sulla collezione di piatti.  
Ad esempio -- NON COPIARE/INCOLLARE:

```java
public interface GestorePiatti {
    void caricaDaFile(String nomeFile) throws ...
    void aggiungiPiatto(Piatto piatto) throws ...
    Piatto cercaPerCodice(String codice) throws ...
    void stampaTuttiIPiatti();
}
```

### 2. Eccezioni personalizzate

Devono essere definite almeno **due** eccezioni personalizzate, specifiche del dominio dell'applicazione.

Le eccezioni devono estendere `Exception` (o una sottoclasse) ed essere **lanciate** e **gestite** tramite `try/catch`.

Occorre decidere dove gestire le eccezioni e dove invece rilanciarle: motivare in opportuni commenti le scelte effettuate.

### 3. Gestione delle eccezioni standard

Oltre alle eccezioni personalizzate, devono essere gestite correttamente le altre eccezioni "standard", come ad esempio `IOException` oppure `NumberFormatException`.

Attenzione alle eccezioni *unchecked*: ove possibile scrivere codice con opportune guardie affinché non si verifichino eccezioni unchecked e dove questo non sia possibile, limitare la gestione solo a tali porzioni di codice, per non appesantire eccessivamente il programma.

### 4. I/O su file

Utilizzare le API fornite dal package `java.io` per effettuare operazioni di I/O su file.

Scegliere se utilizzare le API `Reader`/`Writer` oppure se optare per le API `InputStream`/`OutputStream`, motivando le proprie scelte.

**Attenzione alle risorse**: devono essere sempre chiuse/rilasciate correttamente.

## Struttura del progetto

Suddividere il progetto in più packages, come dal seguente schema:

![](mensa.png)


```
it.avbo.mensa.model
```
Dovrà contenere le classi del dominio (e.g. `Piatto`, `Prenotazione`, ...)
```
it.avbo.mensa.serv.menu
```
Dovrà contenere interfacce, implementazioni ed eccezioni personalizzate del servizio di visualizzazione e ricerca piatti dal menu.
```
it.avbo.mensa.serv.prenotazioni
```
Dovrà contenere interfacce, implementazioni ed eccezioni personalizzate del servizio di prenotazione piatti dal menu.

```
it.avbo.mensa
```
Package principale che contiene la classe `Main` dell'applicazione ed eventuali altre classi di supporto.

