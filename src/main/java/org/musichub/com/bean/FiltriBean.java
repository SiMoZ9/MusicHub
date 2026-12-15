package org.musichub.com.bean;

import org.musichub.com.enumerator.Generi;
import org.musichub.com.enumerator.Strumenti;

import java.time.LocalDate;

public class FiltriBean {
    private LocalDate data;
    private Strumenti strumento;
    private Generi genere;

    public FiltriBean(LocalDate data, Strumenti strumento, Generi genere) {
        this.data = data;
        this.strumento = strumento;
        this.genere = genere;
    }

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
