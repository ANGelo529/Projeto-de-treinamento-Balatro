package factory;

import model.coringas.CatalogoCoringa;
import model.coringas.Coringa;
import model.enums.Gatilho;

/**
 * Classe de fábrica (Factory Pattern) responsável pela criação e instanciação
 * dos objetos Coringa a partir das definições contidas no CatalogoCoringa.
 */
public class CoringaFactory {

    // Cria uma instância de Coringa a partir do catálogo de coringas.
    // Usando como padrão o tempo de ativação PORCARTA, que é o mais comum para a
    // maioria dos coringas.
    private static Coringa criarCoringa(CatalogoCoringa coringaAux) {
        return new Coringa(
                coringaAux.getIdJoker(),
                coringaAux.getNome(),
                coringaAux.getRaridade(),
                coringaAux.getPreco(),
                coringaAux.getEfeitoCoringa());
    }

    // Cria uma instância de Coringa a partir do catálogo de coringas, mas com
    // tempo de ativação específico, útil para coringas que não seguem o padrão
    // PORCARTA.
    private static Coringa criarCoringaTempoDeAtivacao(CatalogoCoringa coringa) {
        return new Coringa(
                coringa.getIdJoker(),
                coringa.getNome(),
                coringa.getRaridade(),
                coringa.getTempoDeAtivicao(),
                coringa.getPreco(),
                coringa.getEfeitoCoringa());
    }

    // Busca um Coringa pelo seu ID no catálogo e retorna uma nova instância
    // configurada.
    public static Coringa getCoringaPorId(int id) {
        for (CatalogoCoringa coringa : CatalogoCoringa.values()) {
            if (coringa.getIdJoker() == id) {
                if (coringa.getTempoDeAtivicao().equals(Gatilho.PORCARTA)) {
                    return criarCoringa(coringa);
                } else {
                    return criarCoringaTempoDeAtivacao(coringa);
                }
            }
        }

        throw new IllegalArgumentException("Coringa não encontrado com ID: " + id);
    }
}