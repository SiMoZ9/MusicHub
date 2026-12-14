package bean;

import enumerator.Generi;
import enumerator.Strumenti;

import java.time.LocalDate;

public class FiltriBean {
    private LocalDate data;
    private Strumenti strumento;
    private Generi genere;

    public FiltriBean() {}

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public Strumenti getStrumento() {
        return strumento;
    }

    public void setStrumento(Strumenti strumento) {
        this.strumento = strumento;
    }

    public Generi getGenere() {
        return genere;
    }

    public void setGenere(Generi genere) {
        this.genere = genere;
    }
}
