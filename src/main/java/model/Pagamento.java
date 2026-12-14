package model;

import java.time.LocalDate;

public class Pagamento {
    private LocalDate data;
    private Double importo;
    private Integer pagamentoID;
    private Integer lezioneID;

    public Pagamento(LocalDate data, Double importo, Lezione lezione) {
        this.data = data;
        this.importo = importo;
        this.pagamentoID = 10;
        this.lezioneID = lezione.getLezioneID();
    }

}
