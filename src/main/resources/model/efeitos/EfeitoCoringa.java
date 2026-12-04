package model.efeitos;

import java.util.List;

import model.GameState;
import model.cartas.Carta;
import model.contextos.ContextoMao;
import model.coringas.Coringa;
import model.coringas.DeckCoringa;
import model.enums.*;
import validation.ValidadorPoker;

/* 
 * Interface funcional e gerador de estratégias para os efeitos dos
 * Coringas.
 * Contém métodos estáticos que retornam lambdas com regras de cálculo de
 * multiplicador e outros efeitos variados.
 */
@FunctionalInterface
public interface EfeitoCoringa {

    ContextoMao aplicarEfeito(ContextoMao contextoMao);

    // Implementação do efeito de adicionar multiplicador caso a carta auxiliar
    // corresponda ao naipe especificado.
    // Passando o valor a adicionar ao multiplicador como parâmetro.
    static EfeitoCoringa addMultSeNaipe(Naipe naipe, int valor) {
        return ctx -> {
            if (ctx.getCartaAuxiliar().getNaipe().equals(naipe)) {
                ctx.adicionarMult(valor);
            }
            return ctx;
        };
    }

    // Implementação do efeito de adicionar multiplicador caso a carta auxiliar
    // corresponda ao naipe especificado.
    // Passando o valor padrão de 4 como multiplicador.
    static EfeitoCoringa addMultSeNaipe(Naipe naipe) {
        return ctx -> {
            if (ctx.getCartaAuxiliar().getNaipe().equals(naipe)) {
                ctx.adicionarMult(4); // Incrementa o valor padrão
            }
            return ctx;
        };
    }

    // Implementação do efeito de adicionar multiplicador caso a mão jogada
    // corresponda ao tipo especificado.
    static EfeitoCoringa addMultSeMaoPoker(int valor, MaoPoker maoPoker) {
        return ctx -> {
            if (ctx.getTipoMao() == maoPoker) {
                ctx.adicionarMult(valor);
            }
            return ctx;
        };
    }

    // Implementação do efeito de adicionar multiplicador.
    // Passando o valor a adicionar ao multiplicador como parâmetro.
    static EfeitoCoringa addMult(int valor) {
        return ctx -> {
            ctx.adicionarMult(valor);
            return ctx;
        };
    }

    // Implementação do efeito de adicionar ficha caso a mão jogada corresponda ao
    // tipo especificado.
    static EfeitoCoringa addFichaSeMaoPoker(int valor, MaoPoker maoPoker) {
        return ctx -> {
            if (ctx.getTipoMao() == maoPoker) {
                ctx.adicionarMult(valor);
            }
            return ctx;
        };
    }

    // Implementação do efeito de adicionar ficha.
    // Passando o valor a adicionar ao multiplicador como parâmetro.
    // Porém diminui a quantidade de vezes que a mãoJogada pode ser jogada.
    static EfeitoCoringa addFichaMenosMao(int ficha, int dimiMao) {
        return ctx -> {
            ctx.adicionarFicha(ficha);
            GameState.setTamanhoMao(GameState.getTamanhoMao() - dimiMao);
            return ctx;
        };
    }

    // Implementação de um bonûs para os números da sequência de Fibonacci
    // (primeiros 5).
    static EfeitoCoringa addFibNumeros() {
        return ctx -> {
            OrdemDeValor[] fibNumeros = { OrdemDeValor.AS, OrdemDeValor.DOIS, OrdemDeValor.TRES, OrdemDeValor.CINCO,
                    OrdemDeValor.OITO };
            for (OrdemDeValor fibNumerosAtual : fibNumeros) {
                if (ctx.getCartaAuxiliar().getOrdemDeValor() == fibNumerosAtual) {
                    ctx.getPontos().setMulti(ctx.getPontos().getMulti() + 8);
                    return ctx;
                }
            }
            return ctx;
        };
    }

    // Implementação do efeito de alterar o tamanho da sequência de poker.
    // Com esse valor qualquer sequência e flush será válida mesmo se jogada com 4
    // cartas ou mais.
    static EfeitoCoringa alterarTamSeqPoker() {
        int novoTamanho = 4;
        return ctx -> {
            ValidadorPoker.setTamSeqMaoPoker(novoTamanho);
            return ctx;
        };
    }

    // Implementação do efeito de alterar a quantidade de descartes da mão.
    // Zera a quantidade de descartes da mão e adiciona 3 vezes que a maoJogada pode
    // ser jogada.
    static EfeitoCoringa alterarDescartes() {
        return ctx -> {
            GameState.setQtdMaoDescarte(0);
            GameState.setQtdMao(GameState.getQtdMao() + 3);
            return ctx;
        };
    }

    // Implementação do efeito de multiplicar o multiplicador caso a carta auxiliar
    // seja um Q ou K.
    static EfeitoCoringa multiplicarQK() {
        return ctx -> {
            Carta cartaAux = ctx.getCartaAuxiliar();
            if (cartaAux.getOrdemDeValor() == OrdemDeValor.DAMA || cartaAux.getOrdemDeValor() == OrdemDeValor.REI) {
                ctx.getPontos().setMulti(ctx.getPontos().getMulti() * 2);
            }
            return ctx;
        };
    }

    // Implementação do efeito de multiplicar o multiplicador caso a mão jogada
    // seja de uma MaoPoker especifica (Carta alta,flush,full house,etc...).
    static EfeitoCoringa multiplicarMaoPoker(MaoPoker maoPoker, int multiplicador) {
        return ctx -> {
            if (ctx.getTipoMao() == maoPoker) {
                ctx.getPontos().setMulti(ctx.getPontos().getMulti() * multiplicador);
            }
            return ctx;
        };
    }

    // Implementação do efeito de multiplicar o multiplicador caso a carta auxiliar
    // seja de um naipe sorteado aleatoriamente.
    static EfeitoCoringa multiplicarPorNaipe() {
        return ctx -> {
            Naipe[] naipes = Naipe.values();
            Naipe naipeSorteado = naipes[GameState.getRandom().nextInt(4)];
            if (ctx.getCartaAuxiliar().getNaipe() == naipeSorteado) {
                ctx.getPontos().setMulti((int) (ctx.getPontos().getMulti() * 1.5));
            }
            return ctx;
        };
    }

    // Implementação de um efeito que multiplica o multiplicador da mão de poker
    // atual com base em um contador interno do Coringa.
    // Quando o contador atinge 6, o multiplicador é quadruplicado e o contador é
    // resetado.
    static EfeitoCoringa multiplicarPorMaoJogada() {
        return ctx -> {
            if (ctx.getCoringaAtual().getIncremento() == 6) {
                ctx.getPontos().setMulti(ctx.getPontos().getMulti() * 4);
                ctx.getCoringaAtual().setIncremento(0);
            } else {
                ctx.getCoringaAtual().setIncremento(ctx.getCoringaAtual().getIncremento() + 1);
            }

            return ctx;
        };
    }

    // Implementação de um efeito que aumenta o nível da mão de poker jogada,
    // melhorando seus atributos base.
    static EfeitoCoringa uparMaoPoker() {
        return ctx -> {
            int numRandom = GameState.getRandom().nextInt(4);
            // numeros de 0 a 4 para dar a sensação de 1/4 fiz se for um número 0 deu certo
            // a porcentagem
            if (numRandom == 0) {
                ValidadorPoker.getListaMaosPoker().get(ctx.getTipoMao()).uparMao();
            }
            return ctx;
        };
    }

    // Implementação de um efeito que repete o efeito de um Coringa específico
    // na mão de poker atual.
    // O parâmetro posCoringa indica a posição do Coringa na lista de coringas do
    // DeckCoringa.
    static EfeitoCoringa repetirCoringaEsp(int posCoringa) {
        return ctx -> {
            DeckCoringa.getMaoCoringa().get(posCoringa).efeitoCoringa(ctx);
            return ctx;
        };
    }

    // Implementação de um efeito que repete o efeito de todos os Coringas jogadas
    // caso a OrdemDeValor da cartaAuxiliar seja um Dois, Tres, Quatro ou Cinco.
    static EfeitoCoringa repetirCoringaXNum() {
        return ctx -> {
            List<Coringa> mao = DeckCoringa.getMaoCoringa();
            OrdemDeValor[] repNums = { OrdemDeValor.DOIS, OrdemDeValor.TRES, OrdemDeValor.QUATRO,
                    OrdemDeValor.CINCO };

            for (int i = 0; i < repNums.length; i++) {
                if (ctx.getCartaAuxiliar().getOrdemDeValor() == repNums[i]) {
                    for (int j = 0; j < repNums.length; j++) {
                        if (mao.get(j).getIdJoker() != ctx.getCoringaAtual().getIdJoker()) {
                            mao.get(j).efeitoCoringa(ctx);
                        }
                    }
                }
            }

            return ctx;
        };
    }

    // Implementação do efeito do coringa Adaga Afiada.
    // Que faz o seguinte retira o coringa a direita do coringa Adaga Afiada e
    // adiciona o valor dele ao incremento do coringa Adaga Afiada que o adiciona ao
    // multiplicador da mão de poker atual.
    static EfeitoCoringa deletarCorgDir() {
        return ctx -> {
            List<Coringa> mao = DeckCoringa.getMaoCoringa();
            int indexAdaga = 0;
            for (int i = 0; i < mao.size(); i++) {
                if (mao.get(i).getIdJoker() == 27) {
                    indexAdaga = i;
                    break;
                }
            }

            if (indexAdaga + 1 > mao.size()) {
                return ctx;
            }

            Coringa coringaAdaga = mao.get(indexAdaga);
            Coringa coringaADir = mao.get(indexAdaga + 1);
            if (coringaADir != null) {
                ctx.getPontos().setMulti(ctx.getPontos().getMulti() + coringaAdaga.getIncremento());
                coringaAdaga.setIncremento((int) (coringaADir.getPreco() + coringaAdaga.getIncremento()));
                mao.remove(indexAdaga + 1);
            }

            return ctx;
        };
    }

    // Implementação do efeito que retira um coringa aleatório da mão de coringas
    static EfeitoCoringa deletarCorgRandom() {
        return ctx -> {
            List<Coringa> mao = DeckCoringa.getMaoCoringa();
            int indexCorg = -1;
            for (int i = 0; i < mao.size(); i++) {
                if (mao.get(i).getIdJoker() == 27) {
                    indexCorg = i;
                    break;
                }
            }

            if (mao.size() == 1 && indexCorg == 0) {
                return ctx;
            }

            int numDeletar;
            do {
                numDeletar = GameState.getRandom().nextInt(mao.size());
            } while (numDeletar == indexCorg);

            mao.remove(numDeletar);
            ctx.getCoringaAtual().setIncremento(ctx.getCoringaAtual().getIncremento() + 1);
            return ctx;
        };
    }

    // Método que serve para indicar que não está feito o método.
    // É usado como um tapa buraco para efeitos que ainda não foram
    // implementados.
    static EfeitoCoringa TODO() {
        return ctx -> {
            return ctx;
        };
    }
}