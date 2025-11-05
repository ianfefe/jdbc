package classes;

public class Carro {
    private Integer id;
    private String placa;

    public Carro(int id, String nome, String placa, Comprador c) {
        this.id = id;
        this.nome = nome;
        this.placa = placa;
        this.comprador = c;
    }

    public Carro() {

    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Comprador getComprador() {
        return comprador;
    }

    public void setComprador(Comprador comprador) {
        this.comprador = comprador;
    }

    private String nome;
    private Comprador comprador;
}
