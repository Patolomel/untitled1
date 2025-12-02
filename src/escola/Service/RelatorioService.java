package escola.Service;

import escola.model.Relatorio;
import java.util.List;

public class RelatorioService {

    public void imprimirRelatorios(List<? extends Relatorio> lista) {
        if (lista.isEmpty()) {
            System.out.println("Nenhum registro para gerar relatório.");
            return;
        }
        for (Relatorio item : lista) {
            item.gerarRelatorio();
        }
    }
}