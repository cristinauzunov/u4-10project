package cristinauzunov.entities;

import cristinauzunov.exceptions.DuplicateException;
import cristinauzunov.exceptions.NotFoundException;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Collezione {

    private List<Gioco> giochi;

    public Collezione() {
        this.giochi = new ArrayList<>();
    }

    public void aggiungiGioco(Gioco gioco) throws DuplicateException {
        boolean esiste = giochi.stream()
                .anyMatch(g -> g.getIdGioco().equals(gioco.getIdGioco()));

        if (esiste) {
            throw new DuplicateException("Esiste già un gioco con ID: " + gioco.getIdGioco());
        }

        giochi.add(gioco);
    }

    public Gioco cercaPerId(String id) throws NotFoundException {
        return giochi.stream()
                .filter(g -> g.getIdGioco().equals(id))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Nessun gioco trovato con ID: " + id));
    }

    public List<Gioco> cercaPerPrezzo(double prezzoMax) {
        return giochi.stream()
                .filter(g -> g.getPrezzo() < prezzoMax)
                .collect(Collectors.toList());
    }

    public List<Gioco> cercaPerNumeroGiocatori(int numeroGiocatori) {
        return giochi.stream()
                .filter(g -> g instanceof GiocoDaTavolo)
                .map(g -> (GiocoDaTavolo) g)
                .filter(g -> g.getNumeroGiocatori() == numeroGiocatori)
                .collect(Collectors.toList());
    }

    public void rimuoviGioco(String id) throws NotFoundException {
        Gioco gioco = cercaPerId(id);
        giochi.remove(gioco);
    }

    public void aggiornaGioco(String id, Gioco giocoAggiornato) throws NotFoundException {
        Gioco gioco = cercaPerId(id);
        int index = giochi.indexOf(gioco);
        giochi.set(index, giocoAggiornato);
    }

    public void stampaStatistiche() {
        long numeroVideogiochi = giochi.stream()
                .filter(g -> g instanceof Videogioco)
                .count();

        long numeroGiochiTavolo = giochi.stream()
                .filter(g -> g instanceof GiocoDaTavolo)
                .count();

        Gioco giocoPiuCaro = giochi.stream()
                .max((g1, g2) -> Double.compare(g1.getPrezzo(), g2.getPrezzo()))
                .orElse(null);

        double mediaPrezzi = giochi.stream()
                .mapToDouble(Gioco::getPrezzo)
                .average()
                .orElse(0);

        System.out.println("Numero videogiochi: " + numeroVideogiochi);
        System.out.println("Numero giochi da tavolo: " + numeroGiochiTavolo);
        System.out.println("Gioco con prezzo più alto: " + giocoPiuCaro);
        System.out.println("Media prezzi: " + mediaPrezzi);
    }

    public List<Gioco> getGiochi() {
        return giochi;
    }
}