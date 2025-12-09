package mercado.proxy;

import java.util.List;

public interface IProduto {
    List<String> obterDadosPublicos();
    List<String> obterDadosSensiveis(Funcionario funcionario);
}
