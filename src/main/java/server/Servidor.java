
package server;

import io.javalin.Javalin;
import io.javalin.http.staticfiles.Location;

import jdbc.UsuarioDAO;
import jdbc.GameStateDAO;
import jdbc.DeckCartaDao;
import jdbc.DeckCoringaDAO;

import model.GameState;
import model.ShopState;
import model.blinds.Ante;
import model.blinds.Blind;
import model.cartas.Carta;
import model.cartas.DeckCarta;
import model.contextos.ContextoMao;
import model.coringas.Coringa;
import model.coringas.DeckCoringa;
import model.usuario.Usuario;

import factory.CoringaFactory;
import validation.ValidadorPoker;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.HashSet;

public class Servidor {

    private static boolean blindVencido = false;
    private static List<Carta> mesaAtual = new ArrayList<>();
    private static List<Coringa> ofertasLoja = new ArrayList<>();

    private static String nomeMao = "Selecione cartas";
    private static long fichas = 0;
    private static long multiplicador = 0;

    public static void main(String[] args) {

        Javalin app = Javalin.create(config -> {

            config.staticFiles.add(
                "Projeto-de-treinamento-Balatro/frontend/views",
                Location.EXTERNAL
            ); //configurando o caminho para os arquivos estáticos do frontend

            
            // login
            config.routes.post("/api/login", ctx -> {
                try {
                    Map<String, Object> dados = ctx.bodyAsClass(Map.class);

                    String nome = String.valueOf(dados.get("usuario"));
                    String senha = String.valueOf(dados.get("senha"));

                    Usuario usuario = UsuarioDAO.selectUnico(nome, senha);

                    if (usuario == null) {
                        ctx.status(401).json(Map.of(
                            "mensagem", "Usuário ou senha incorretos."
                        ));
                        return;
                    }

                    GameState.setUsuario(usuario);

                    if (GameStateDAO.verificarGameStateExistente(usuario)) {
                        GameState.inicializarDados();
                    } else {
                        GameState.iniciarSeed("MVP2026");
                        GameStateDAO.inserirGeral(usuario);
                        GameState.inicializarDados();
                    }

                    DeckCoringaDAO.receberDados(GameState.getIdGameState());

                    Ante.setBlindsAtuais(
                        Ante.atualizarBlind(GameState.getAnteAtual())
                    );

                    blindVencido = false;
                    mesaAtual.clear();

                    ctx.json(Map.of(
                        "mensagem", "Login realizado!",
                        "usuario", Map.of(
                            "id", usuario.getId_Usuario(),
                            "nome", usuario.getNome()
                        )
                    ));

                } catch (Exception e) {
                    ctx.status(500).json(Map.of(
                        "erro", e.getMessage()
                    ));
                }
            });


            // Ccadastro
            config.routes.post("/api/usuarios", ctx -> {
                try {
                    Map<String, Object> dados = ctx.bodyAsClass(Map.class);

                    String nome = String.valueOf(dados.get("usuario"));
                    String senha = String.valueOf(dados.get("senha"));

                    if (nome.isBlank() || senha.isBlank()) {
                        ctx.status(400).json(Map.of(
                            "mensagem", "Preencha usuário e senha."
                        ));
                        return;
                    }

                    Usuario usuario = new Usuario(nome, senha, false);
                    UsuarioDAO.inserir(usuario);

                    ctx.json(Map.of(
                        "mensagem", "Cadastro realizado com sucesso!"
                    ));

                } catch (Exception e) {
                    ctx.status(400).json(Map.of(
                        "erro", e.getMessage()
                    ));
                }
            });
            // iniciar partida
            config.routes.post("/api/partidas", ctx -> {
                try {
                    if (GameState.getUsuario() == null) {
                        ctx.status(401).json(Map.of(
                            "erro", "Faça login primeiro."
                        ));
                        return;
                    }

                    GameState.iniciarRodada();

                    blindVencido = false;
                    mesaAtual.clear();

                    nomeMao = "Selecione cartas";
                    fichas = 0;
                    multiplicador = 0;

                    GameStateDAO.update();

                    ctx.json(respostaPartida("em_andamento"));

                } catch (Exception e) {
                    ctx.status(500).json(Map.of(
                        "erro", e.getMessage()
                    ));
                }
            });
            // jogar cartas

            config.routes.post("/api/partidas/{id}/jogar", ctx -> {
                try {
                    validarPartida(ctx);

                    if (blindVencido) {
                        ctx.status(400).json(Map.of(
                            "erro", "Você já venceu este Blind."
                        ));
                        return;
                    }

                    if (GameState.getQtdMao() <= 0) {
                        ctx.status(400).json(Map.of(
                            "erro", "Você não tem mais mãos disponíveis."
                        ));
                        return;
                    }

                    List<Integer> ids = pegarIdsCartas(ctx);

                    if (ids.isEmpty() || ids.size() > 5) {
                        ctx.status(400).json(Map.of(
                            "erro", "Selecione entre 1 e 5 cartas."
                        ));
                        return;
                    }

                    Integer[] posicoes = converterIdsParaPosicoes(ids);

                    ContextoMao contexto = new ContextoMao();

                    contexto.setCartasJogadas(
                        DeckCarta.jogarCartas(posicoes)
                    );

                    contexto.setPontos(
                        ValidadorPoker.calcularJogada(contexto)
                    );

                    DeckCoringa.verificarCoringa(
                        contexto,
                        DeckCoringa.getMaoCoringa()
                    );

                    fichas = contexto.getFichas();
                    multiplicador = contexto.getMulti();

                    nomeMao = contexto.getPontos()
                        .getNomeMaoJogada()
                        .getNomeExibicao();

                    long pontuacao = fichas * multiplicador;

                    GameState.setpontosAtuais(pontuacao);
                    GameState.setQtdMao(GameState.getQtdMao() - 1);

                    mesaAtual = new ArrayList<>(
                        contexto.getCartasJogadas()
                    );

                    DeckCartaDao.updateCartasJogadas();
                    DeckCarta.getCartasDescartadas().clear();

                    DeckCarta.adicionarCartas(
                        DeckCarta.getMaoJogador()
                    );

                    DeckCartaDao.updateMaoJogador();

                    DeckCoringaDAO.updateCoringa(
                        GameState.getIdGameState(),
                        DeckCoringa.getMaoCoringa()
                    );

                    Blind blind = blindAtual();

                    String status;

                    if (pontuacao >= blind.getValorBlind()) {

                        blindVencido = true;

                        GameState.setDinheiro(
                            GameState.getDinheiro()
                            + blind.getDinheiroAoGanhar()
                        );

                        if (
                            GameState.getAnteAtual() >= 8
                            && GameState.getPosBlindAtual() >= 2
                        ) {
                            status = "jogo_concluido";
                        } else {
                            status = "vitoria";
                        }

                    } else if (GameState.getQtdMao() <= 0) {
                        status = "derrota";
                    } else {
                        status = "em_andamento";
                    }

                    GameStateDAO.update();

                    ctx.json(respostaPartida(status));

                } catch (Exception e) {
                    ctx.status(400).json(Map.of(
                        "erro", e.getMessage()
                    ));
                }
            });

            //descartar cartas

            config.routes.post("/api/partidas/{id}/descartar", ctx -> {
                try {
                    validarPartida(ctx);

                    if (blindVencido) {
                        ctx.status(400).json(Map.of(
                            "erro", "Você já venceu este Blind."
                        ));
                        return;
                    }

                    if (GameState.getQtdMaoDescarte() <= 0) {
                        ctx.status(400).json(Map.of(
                            "erro", "Você não tem mais descartes."
                        ));
                        return;
                    }

                    List<Integer> ids = pegarIdsCartas(ctx);

                    if (ids.isEmpty() || ids.size() > 5) {
                        ctx.status(400).json(Map.of(
                            "erro", "Selecione entre 1 e 5 cartas."
                        ));
                        return;
                    }

                    Integer[] posicoes = converterIdsParaPosicoes(ids);

                    DeckCarta.jogarCartas(posicoes);

                    DeckCartaDao.updateCartasDescartadas();
                    DeckCarta.getCartasDescartadas().clear();

                    DeckCarta.adicionarCartas(
                        DeckCarta.getMaoJogador()
                    );

                    DeckCartaDao.updateMaoJogador();

                    GameState.setQtdMaoDescarte(
                        GameState.getQtdMaoDescarte() - 1
                    );

                    GameStateDAO.update();

                    ctx.json(respostaPartida("em_andamento"));

                } catch (Exception e) {
                    ctx.status(400).json(Map.of(
                        "erro", e.getMessage()
                    ));
                }
            });


            // abrir loha

            config.routes.get("/api/loja", ctx -> {
                try {
                    if (!blindVencido) {
                        ctx.status(400).json(Map.of(
                            "erro", "Você precisa vencer o Blind primeiro."
                        ));
                        return;
                    }

                    if (ofertasLoja.isEmpty()) {
                        sortearOfertas();
                    }

                    ctx.json(respostaLoja(
                        "Loja aberta."
                    ));

                } catch (Exception e) {
                    ctx.status(500).json(Map.of(
                        "erro", e.getMessage()
                    ));
                }
            });

            // Comprar coringa

            config.routes.post("/api/loja/comprar", ctx -> {
                try {
                    Map<String, Object> dados = ctx.bodyAsClass(Map.class);

                    int idCoringa = ((Number) dados.get("idCoringa")).intValue();

                    Coringa escolhido = null;

                    for (Coringa coringa : ofertasLoja) {
                        if (coringa.getIdJoker() == idCoringa) {
                            escolhido = coringa;
                            break;
                        }
                    }

                    if (escolhido == null) {
                        ctx.status(400).json(Map.of(
                            "erro", "Esse coringa não está mais disponível."
                        ));
                        return;
                    }

                    if (
                        DeckCoringa.getMaoCoringa().size()
                        >= GameState.getLimiteCoringas()
                    ) {
                        ctx.status(400).json(Map.of(
                            "erro", "Você atingiu o limite de coringas."
                        ));
                        return;
                    }

                    if (GameState.getDinheiro() < escolhido.getPreco()) {
                        ctx.status(400).json(Map.of(
                            "erro", "Dinheiro insuficiente."
                        ));
                        return;
                    }

                    GameState.gastarDinheiro(escolhido.getPreco());

                    DeckCoringa.getMaoCoringa().add(escolhido);

                    DeckCoringaDAO.inserirCoringa(
                        GameState.getIdGameState(),
                        List.of(escolhido)
                    );

                    ofertasLoja.remove(escolhido);

                    GameStateDAO.update();

                    ctx.json(respostaLoja(
                        "Coringa comprado com sucesso!"
                    ));

                } catch (Exception e) {
                    ctx.status(400).json(Map.of(
                        "erro", e.getMessage()
                    ));
                }
            });


            // rolar loja

            config.routes.post("/api/loja/rolar", ctx -> {
                try {
                    if (GameState.getDinheiro() < 5) {
                        ctx.status(400).json(Map.of(
                            "erro", "Você precisa de $5 para rolar a loja."
                        ));
                        return;
                    }

                    GameState.gastarDinheiro(5);

                    sortearOfertas();

                    GameStateDAO.update();

                    ctx.json(respostaLoja(
                        "Loja atualizada!"
                    ));

                } catch (Exception e) {
                    ctx.status(400).json(Map.of(
                        "erro", e.getMessage()
                    ));
                }
            });

            //proxima rodada
            config.routes.post(
                "/api/partidas/{id}/proxima-rodada",
                ctx -> {
                    try {
                        validarPartida(ctx);

                        if (!blindVencido) {
                            ctx.status(400).json(Map.of(
                                "erro", "Você precisa vencer o Blind primeiro."
                            ));
                            return;
                        }

                        if (
                            GameState.getAnteAtual() >= 8
                            && GameState.getPosBlindAtual() >= 2
                        ) {
                            ctx.json(Map.of(
                                "status", "jogo_concluido"
                            ));
                            return;
                        }

                        GameState.resetarValores();
                        DeckCarta.getCartasDescartadas().clear();

                        mesaAtual.clear();
                        ofertasLoja.clear();

                        GameState.iniciarRodada();

                        blindVencido = false;

                        nomeMao = "Selecione cartas";
                        fichas = 0;
                        multiplicador = 0;

                        GameStateDAO.update();

                        ctx.json(respostaPartida("em_andamento"));

                    } catch (Exception e) {
                        ctx.status(400).json(Map.of(
                            "erro", e.getMessage()
                        ));
                    }
                }
            );

        });

        app.start(7000);
    }

    //auxiliares

    private static void validarPartida(
        io.javalin.http.Context ctx
    ) {
        int id = Integer.parseInt(ctx.pathParam("id"));

        if (id != GameState.getIdGameState()) {
            throw new IllegalArgumentException(
                "Partida inválida."
            );
        }
    }

    private static Blind blindAtual() {
        return Ante.getBlindsAtuais()[
            GameState.getPosBlindAtual()
        ];
    }

    private static List<Integer> pegarIdsCartas(
        io.javalin.http.Context ctx
    ) {
        Map<String, Object> dados = ctx.bodyAsClass(Map.class);

        List<?> recebidos = (List<?>) dados.get("cartasSelecionadas");

        List<Integer> ids = new ArrayList<>();

        if (recebidos == null) {
            return ids;
        }

        for (Object valor : recebidos) {
            ids.add(((Number) valor).intValue());
        }

        return ids;
    }

    private static Integer[] converterIdsParaPosicoes(
        List<Integer> ids
    ) {
        List<Integer> posicoes = new ArrayList<>();
        Set<Integer> idsUnicos = new HashSet<>();

        for (Integer id : ids) {

            if (!idsUnicos.add(id)) {
                throw new IllegalArgumentException(
                    "Carta selecionada mais de uma vez."
                );
            }

            int posicao = -1;

            for (int i = 0; i < DeckCarta.getMaoJogador().size(); i++) {
                if (
                    DeckCarta.getMaoJogador()
                        .get(i)
                        .getIdCarta() == id
                ) {
                    posicao = i;
                    break;
                }
            }

            if (posicao == -1) {
                throw new IllegalArgumentException(
                    "Uma das cartas selecionadas não está na sua mão."
                );
            }

            posicoes.add(posicao);
        }

        return posicoes.toArray(new Integer[0]);
    }

    private static List<Map<String, Object>> serializarCartas(
        List<Carta> cartas
    ) {
        List<Map<String, Object>> resultado = new ArrayList<>();

        for (Carta carta : cartas) {
            Map<String, Object> item = new HashMap<>();

            item.put("id", carta.getIdCarta());

            item.put(
                "numero",
                carta.getOrdemDeValor().getNomeSimplificado()
            );

            item.put(
                "naipe",
                carta.getNaipe().getNomeExibicao().toLowerCase()
            );

            resultado.add(item);
        }

        return resultado;
    }

    private static List<Map<String, Object>> serializarCoringas(
        List<Coringa> coringas
    ) {
        List<Map<String, Object>> resultado = new ArrayList<>();

        if (coringas == null) {
            return resultado;
        }

        for (Coringa coringa : coringas) {
            Map<String, Object> item = new HashMap<>();

            item.put("id", coringa.getIdJoker());
            item.put("nome", coringa.getNome());
            item.put(
                "raridade",
                coringa.getRaridade().name()
            );
            item.put("preco", coringa.getPreco());

            resultado.add(item);
        }

        return resultado;
    }

    private static Map<String, Object> respostaPartida(
        String status
    ) {
        Blind blind = blindAtual();

        Map<String, Object> dadosBlind = new HashMap<>();

        dadosBlind.put("pontuacaoAtual", GameState.getpontosAtuais());
        dadosBlind.put("metaBlind", blind.getValorBlind());
        dadosBlind.put("valorHands", GameState.getQtdMao());
        dadosBlind.put("valorDiscards", GameState.getQtdMaoDescarte());
        dadosBlind.put("valorDinheiro", GameState.getDinheiro());
        dadosBlind.put("ante", GameState.getAnteAtual() + "/8");
        dadosBlind.put("round", GameState.getPosBlindAtual() + 1);
        dadosBlind.put("nome", blind.getNome());

        Map<String, Object> dadosMao = new HashMap<>();

        dadosMao.put("nome", nomeMao);
        dadosMao.put("chips", fichas);
        dadosMao.put("mult", multiplicador);

        Map<String, Object> resposta = new HashMap<>();

        resposta.put("partidaId", GameState.getIdGameState());
        resposta.put("status", status);
        resposta.put("cartas", serializarCartas(
            DeckCarta.getMaoJogador()
        ));
        resposta.put("mesa", serializarCartas(mesaAtual));
        resposta.put("coringas", serializarCoringas(
            DeckCoringa.getMaoCoringa()
        ));
        resposta.put("blind", dadosBlind);
        resposta.put("mao", dadosMao);

        return resposta;
    }
    // LOJA

    private static void sortearOfertas() {
        ofertasLoja.clear();

        Random random = GameState.getRandom();

        for (int i = 0; i < 5; i++) {

            double sorteio = random.nextDouble();
            int id;

            if (sorteio < 0.50) {
                id = random.nextInt(1, 16);
            } else if (sorteio < 0.80) {
                id = random.nextInt(16, 31);
            } else if (sorteio < 0.9995) {
                id = random.nextInt(31, 41);
            } else {
                id = random.nextInt(41, 46);
            }

            ofertasLoja.add(
                CoringaFactory.getCoringaPorId(id)
            );
        }
    }

    private static Map<String, Object> respostaLoja(
        String mensagem
    ) {
        Map<String, Object> resposta = new HashMap<>();

        resposta.put("mensagem", mensagem);
        resposta.put("dinheiro", GameState.getDinheiro());
        resposta.put("ofertas", serializarCoringas(ofertasLoja));
        resposta.put(
            "coringasPossuidos",
            serializarCoringas(DeckCoringa.getMaoCoringa())
        );

        return resposta;
    }
}
