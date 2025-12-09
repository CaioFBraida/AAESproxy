package mercado.proxy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

class ProdutoProxyTest {

    @Test
    void deveRetornarDadosPublicos() {
        Produto produto = new Produto(1, "Arroz", "Alimentos", 25.0f, 15.0f, "Fornecedor A");
        BD.addProduto(produto);

        ProdutoProxy proxy = new ProdutoProxy(1);

        assertEquals(List.of("Arroz", "Alimentos", "25.0"), proxy.obterDadosPublicos());
    }

    @Test
    void deveRetornarDadosSensiveisParaGerente() {
        Produto produto = new Produto(2, "Carne", "Açougue", 50.0f, 30.0f, "Fornecedor B");
        BD.addProduto(produto);

        Funcionario gerente = new Funcionario("João", true);

        ProdutoProxy proxy = new ProdutoProxy(2);
        assertEquals(List.of("30.0", "Fornecedor B"), proxy.obterDadosSensiveis(gerente));
    }

    @Test
    void deveRetornarExcecaoParaNaoGerente() {
        Produto produto = new Produto(3, "Leite", "Laticínios", 7.0f, 4.0f, "Fornecedor C");
        BD.addProduto(produto);

        Funcionario vendedor = new Funcionario("Pedro", false);

        ProdutoProxy proxy = new ProdutoProxy(3);

        assertThrows(IllegalArgumentException.class, () -> {
            proxy.obterDadosSensiveis(vendedor);
        });
    }
}
