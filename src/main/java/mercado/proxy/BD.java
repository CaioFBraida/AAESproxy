package mercado.proxy;

import java.util.HashMap;
import java.util.Map;

public class BD {

    private static Map<Integer, Produto> produtos = new HashMap<>();

    public static Produto getProduto(Integer id) {
        return produtos.get(id);
    }

    public static void addProduto(Produto produto) {
        produtos.put(produto.getId(), produto);
    }
}
