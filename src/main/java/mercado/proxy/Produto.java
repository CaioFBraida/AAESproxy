package mercado.proxy;

import java.util.Arrays;
import java.util.List;

public class Produto implements IProduto {

    private Integer id;
    private String nome;
    private String categoria;
    private Float preco;

    // dados sensíveis
    private Float custo;
    private String fornecedor;

    public Produto(Integer id) {
        Produto obj = BD.getProduto(id);
        this.id = obj.id;
        this.nome = obj.nome;
        this.categoria = obj.categoria;
        this.preco = obj.preco;
        this.custo = obj.custo;
        this.fornecedor = obj.fornecedor;
    }

    public Produto(Integer id, String nome, String categoria, Float preco, Float custo, String fornecedor) {
        this.id = id;
        this.nome = nome;
        this.categoria = categoria;
        this.preco = preco;
        this.custo = custo;
        this.fornecedor = fornecedor;
    }

    public Integer getId() {
        return id;
    }

    @Override
    public List<String> obterDadosPublicos() {
        return Arrays.asList(this.nome, this.categoria, String.valueOf(this.preco));
    }

    @Override
    public List<String> obterDadosSensiveis(Funcionario funcionario) {
        return Arrays.asList(String.valueOf(this.custo), this.fornecedor);
    }
}
