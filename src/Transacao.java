import java.time.LocalDateTime;
import java.util.ArrayList;

public class Transacao {
    private tipoTransacao tipoTransacao;
    private int idTransacao;
    private Criptomoeda criptomoeda;
    private double quantidade;
    private double precoUnitario;
    private LocalDateTime data;


    public Transacao(tipoTransacao tipoTransacao, Criptomoeda criptomoeda, double quantidade, double precoUnitario) {
        this.tipoTransacao = tipoTransacao;
        this.criptomoeda = criptomoeda;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
        this.data = LocalDateTime.now();
    }



    public tipoTransacao getTipoTransacao() {
        return tipoTransacao;
    }

    public void setTipoTransacao(tipoTransacao tipoTransacao) {
        this.tipoTransacao = tipoTransacao;
    }

    public int getIdTransacao() {
        return idTransacao;
    }

    public void setIdTransacao(int idTransacao) {
        this.idTransacao = idTransacao;
    }

    public Criptomoeda getCriptomoeda() {
        return criptomoeda;
    }

    public void setCriptomoeda(Criptomoeda criptomoeda) {
        this.criptomoeda = criptomoeda;
    }

    public double getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(double quantidade) {
        this.quantidade = quantidade;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(double precoUnitario) {
        this.precoUnitario = precoUnitario;
    }

    public LocalDateTime getData() {
        return data;
    }

    public void setData(LocalDateTime data) {
        this.data = data;
    }

    public String toString() {
        return "Transacao{" +
                "tipo=" + tipoTransacao +
                ", id=" + idTransacao +
                ", criptomoeda=" + criptomoeda.getSimbolo() +
                ", quantidade=" + quantidade +
                ", precoUnitario=" + precoUnitario +
                ", data=" + data +
                '}';
    }

}
