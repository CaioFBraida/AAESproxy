package mercado.proxy;

import java.util.List;

public class ProdutoProxy implements IProduto {

    private Integer id;
    private Produto produto;

    public ProdutoProxy(Integer id) {
        this.id = id;
    }

    @Override
    public List<String> obterDadosPublicos() {
        if (produto == null) {
            produto = new Produto(id);
        }
        return produto.obterDadosPublicos();
    }

    @Override
    public List<String> obterDadosSensiveis(Funcionario funcionario) {
        if (!funcionario.isGerente()) {
            throw new IllegalArgumentException("Funcionário não autorizado");
        }
        if (produto == null) {
            produto = new Produto(id);
        }
        return produto.obterDadosSensiveis(funcionario);
    }
}
