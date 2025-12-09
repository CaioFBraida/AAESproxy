package mercado.proxy;

public class Funcionario {
    private String nome;
    private boolean gerente;

    public Funcionario(String nome, boolean gerente) {
        this.nome = nome;
        this.gerente = gerente;
    }

    public boolean isGerente() {
        return gerente;
    }
}
