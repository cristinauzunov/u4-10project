package cristinauzunov.entities;

public class GiocoDaTavolo extends Gioco {

    private int numeroGiocatori;
    private int durataPartita;

    public GiocoDaTavolo(String idGioco, String titolo, int annoPubblicazione, double prezzo,
                         int numeroGiocatori, int durataPartita) {
        super(idGioco, titolo, annoPubblicazione, prezzo);
        this.numeroGiocatori = numeroGiocatori;
        this.durataPartita = durataPartita;
    }

    public int getNumeroGiocatori() {
        return numeroGiocatori;
    }

    public void setNumeroGiocatori(int numeroGiocatori) {
        this.numeroGiocatori = numeroGiocatori;
    }

    public int getDurataPartita() {
        return durataPartita;
    }

    public void setDurataPartita(int durataPartita) {
        this.durataPartita = durataPartita;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Numero giocatori: " + numeroGiocatori +
                ", Durata partita: " + durataPartita + " minuti";
    }
}
