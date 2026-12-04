package factory;

import model.consumiveis.CatalogoConsumivel;
import model.consumiveis.Consumivel;

/**
 * Classe de fábrica (Factory Pattern) responsável pela criação e instanciação
 * dos objetos Consumível a partir das definições contidas no
 * CatalogoConsumivel.
 */
public class ConsumivelFactory {

    // Cria uma instância de Consumível a partir do catálogo de consumíveis.
    private static Consumivel criarConsumivel(CatalogoConsumivel consAux) {
        return new Consumivel(
                consAux.getIdIngameConsumivel(),
                consAux.getNomeConsumivel(),
                consAux.getTipoConsumivel(),
                consAux.getPrecoConsumivel(),
                consAux.getEfeitoConsumivel());
    }

    // Busca um Consumível pelo seu ID no catálogo e retorna uma nova instância
    // configurada.
    public static Consumivel criarConsumivelPorId(int idIngameConsumivel) {
        for (CatalogoConsumivel consumivel : CatalogoConsumivel.values()) {
            if (consumivel.getIdIngameConsumivel() == idIngameConsumivel) {
                return criarConsumivel(consumivel);
            }
        }

        throw new IllegalArgumentException("Consumível com ID " + idIngameConsumivel + " não encontrado no catálogo.");
    }
}
