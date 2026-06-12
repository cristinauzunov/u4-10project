package cristinauzunov;

import cristinauzunov.entities.*;
import cristinauzunov.exceptions.DuplicateException;
import cristinauzunov.exceptions.NotFoundException;

import java.util.List;
import java.util.Scanner;

public class Application {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Collezione collezione = new Collezione();
        int scelta;

        do {
            System.out.println("1. Aggiungi gioco");
            System.out.println("2. Cerca per ID");
            System.out.println("3. Cerca per prezzo");
            System.out.println("4. Cerca per numero giocatori");
            System.out.println("5. Rimuovi gioco");
            System.out.println("6. Aggiorna gioco");
            System.out.println("7. Statistiche");
            System.out.println("0. Esci");

            scelta = Integer.parseInt(scanner.nextLine());

            switch (scelta) {

                case 1:
                    System.out.println("1 Videogioco, 2 Gioco da tavolo");
                    int tipo = Integer.parseInt(scanner.nextLine());

                    System.out.print("ID: ");
                    String id = scanner.nextLine();

                    System.out.print("Titolo: ");
                    String titolo = scanner.nextLine();

                    System.out.print("Anno: ");
                    int anno = Integer.parseInt(scanner.nextLine());

                    System.out.print("Prezzo: ");
                    double prezzo = Double.parseDouble(scanner.nextLine());

                    if (tipo == 1) {
                        System.out.print("Piattaforma: ");
                        String piattaforma = scanner.nextLine();

                        System.out.print("Durata in ore: ");
                        int durata = Integer.parseInt(scanner.nextLine());

                        System.out.print("Genere: ");
                        Genere genere = Genere.valueOf(scanner.nextLine().toUpperCase());

                        Videogioco v = new Videogioco(id, titolo, anno, prezzo, piattaforma, durata, genere);

                        try {
                            collezione.aggiungiGioco(v);
                        } catch (DuplicateException e) {
                            System.out.println(e.getMessage());
                        }

                    } else {
                        System.out.print("Numero giocatori: ");
                        int numGiocatori = Integer.parseInt(scanner.nextLine());

                        System.out.print("Durata partita: ");
                        int durataPartita = Integer.parseInt(scanner.nextLine());

                        GiocoDaTavolo gdt = new GiocoDaTavolo(id, titolo, anno, prezzo, numGiocatori, durataPartita);

                        try {
                            collezione.aggiungiGioco(gdt);
                        } catch (DuplicateException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    break;

                case 2:
                    System.out.print("ID: ");
                    String idCerca = scanner.nextLine();

                    try {
                        System.out.println(collezione.cercaPerId(idCerca));
                    } catch (NotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 3:
                    System.out.print("Prezzo massimo: ");
                    double prezzoMax = Double.parseDouble(scanner.nextLine());

                    List<Gioco> lista1 = collezione.cercaPerPrezzo(prezzoMax);
                    for (Gioco g : lista1) {
                        System.out.println(g);
                    }
                    break;

                case 4:
                    System.out.print("Numero giocatori: ");
                    int num = Integer.parseInt(scanner.nextLine());

                    List<Gioco> lista2 = collezione.cercaPerNumeroGiocatori(num);
                    for (Gioco g : lista2) {
                        System.out.println(g);
                    }
                    break;

                case 5:
                    System.out.print("ID da rimuovere: ");
                    String idRimuovi = scanner.nextLine();

                    try {
                        collezione.rimuoviGioco(idRimuovi);
                    } catch (NotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 6:
                    System.out.print("ID da aggiornare: ");
                    String idAgg = scanner.nextLine();

                    try {
                        Gioco g = collezione.cercaPerId(idAgg);

                        System.out.print("Nuovo titolo: ");
                        String nuovoTitolo = scanner.nextLine();

                        System.out.print("Nuovo prezzo: ");
                        double nuovoPrezzo = Double.parseDouble(scanner.nextLine());

                        g.setTitolo(nuovoTitolo);
                        g.setPrezzo(nuovoPrezzo);

                        collezione.aggiornaGioco(idAgg, g);

                    } catch (NotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 7:
                    collezione.stampaStatistiche();
                    break;

                default:
                    System.out.println("Scelta non valida");
            }

        } while (scelta != 0);

        scanner.close();
    }
}