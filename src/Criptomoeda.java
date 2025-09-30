public class Criptomoeda {
    private String id;      // Sujeito a mudanca, a depender da API
    private String simbolo;    // Como "BTC"
    private String nome;    // Como "Bitcoin"
    private double precoAtual;

    public Criptomoeda(String id, String simbolo, String nome, double precoAtual) {
        this.id = id;
        this.simbolo = simbolo;
        this.nome = nome;
        this.precoAtual = precoAtual;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
       if (id != null && !id.isEmpty()){
            this.id = id;
        } else {
           throw new IllegalArgumentException("Id não pode ser null ou vazio");
       }
    }

    public String getSimbolo() {
        return simbolo;
    }

    public void setSimbolo(String simbolo) {
        if (simbolo != null && !simbolo.isEmpty()){
            this.simbolo = simbolo;
        } else {
            throw new IllegalArgumentException("Simbolo não pode ser null ou vazio");
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPrecoAtual() {
        return precoAtual;
    }

    public void setPrecoAtual(double precoAtual) {
        this.precoAtual = precoAtual;
    }
}
