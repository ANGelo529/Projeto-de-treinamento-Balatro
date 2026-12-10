
let partidaId = null;
let estadoPartida = null;
let usuarioAtual = null;
let carregando = false;
let itensLoja = [];
let dinheiroLoja = 0;

const API = "/api";
// REQUISIÇÕES
async function requisicaoAPI(rota, metodo = "GET", dados = null) {
    const configuracao = {
        method: metodo,
        headers: {
            "Content-Type": "application/json"
        }
    };

    if (dados !== null) {
        configuracao.body = JSON.stringify(dados);
    }

    let resposta;

    try {
        resposta = await fetch(API + rota, configuracao);
    } catch {
        throw new Error("Não foi possível conectar ao servidor.");
    }

    const texto = await resposta.text();

    if (!resposta.ok) {
        throw new Error(texto || `Erro HTTP ${resposta.status}`);
    }

    if (!texto) return null;

    try {
        return JSON.parse(texto);
    } catch {
        throw new Error("O servidor retornou uma resposta inválida.");
    }
}

// =========================
// LOGIN E CADASTRO
// =========================

function pegarDadosLogin() {
    const usuario = document.getElementById("inputUsuario").value.trim();
    const senha = document.getElementById("inputSenha").value;
    const mensagem = document.getElementById("mensagemLogin");

    if (!usuario || !senha) {
        mensagem.textContent = "Preencha usuário e senha.";
        return null;
    }

    mensagem.textContent = "";

    return { usuario, senha };
}

document.getElementById("formLogin").onsubmit = async function(event) {
    event.preventDefault(); //para nao atualizar a pagina

    const dados = pegarDadosLogin();
    if (!dados) return;

    try {
        const resposta = await requisicaoAPI("/login", "POST", dados);

        usuarioAtual = resposta.usuario.nome;

        document.getElementById("telaLogin").style.display = "none";
        document.getElementById("telaInicial").style.display = "block";

    } catch (erro) {
        document.getElementById("mensagemLogin").textContent = erro.message;
    }
};

document.getElementById("botaoCadastrar").onclick = async function() {
    const dados = pegarDadosLogin();
    if (!dados) return;

    try {
        const resposta = await requisicaoAPI("/usuarios", "POST", dados);
        alert(resposta.mensagem || "Cadastro realizado com sucesso!"); // alert abre uma janela de alerta com a mensagem do servidor
    } catch (erro) {
        document.getElementById("mensagemLogin").textContent = erro.message;
    }
};

// =========================
// NAVEGAÇÃO
// =========================

document.getElementById("botaocreditos").onclick = function() {
    document.getElementById("telaInicial").style.display = "none";
    document.getElementById("creditos").style.display = "block";
};

document.getElementById("botaoinstrucoes").onclick = function() {
    document.getElementById("telaInicial").style.display = "none";
    document.getElementById("instrucoes").style.display = "block";
};

document.getElementById("botaoVoltarI").onclick = function() {
    document.getElementById("instrucoes").style.display = "none";
    document.getElementById("telaInicial").style.display = "block";
};

document.getElementById("botaoVoltarC").onclick = function() {
    document.getElementById("creditos").style.display = "none";
    document.getElementById("telaInicial").style.display = "block";
};

document.getElementById("botaoVoltarJ").onclick = function() {
    document.getElementById("jogando").style.display = "none";
    document.getElementById("infoBlind").style.display = "none";
    document.getElementById("telaInicial").style.display = "block";
};

// =========================
// CARTAS
// =========================

function pegarCartasSelecionadas() {
    //acha as cartas selecionadas na mão do jogador e retorna um array com os ids dessas cartas
    const selecionadas = document.querySelectorAll(
        "#MaoCartas .selecionada"
    );

    return Array.from(selecionadas).map(carta =>
        Number(carta.dataset.id)
    );
}

function renderizarMao(cartas) {
    const mao = document.getElementById("MaoCartas");
    mao.innerHTML = "";

    if (!Array.isArray(cartas)) return;

    const simbolos = {
        espadas: "♠",
        ouros: "♦",
        paus: "♣",
        copas: "♥"
    };

    cartas.forEach(objetoCarta => {
        const visual = document.createElement("div");

        visual.classList.add("carta");
        visual.dataset.id = objetoCarta.id;

        visual.classList.add(
            objetoCarta.naipe === "espadas" ||
            objetoCarta.naipe === "paus"
                ? "preto"
                : "vermelho"
        );

        const numero = document.createElement("span");
        numero.textContent = objetoCarta.numero;

        const naipe = document.createElement("span");
        naipe.textContent = simbolos[objetoCarta.naipe] || "?";

        visual.appendChild(numero);
        visual.appendChild(naipe);

        visual.onclick = function() {
            if (carregando) return;

            const selecionadas = document.querySelectorAll(
                "#MaoCartas .selecionada"
            );

            if (visual.classList.contains("selecionada")) {
                visual.classList.remove("selecionada");
            } else if (selecionadas.length < 5) {
                visual.classList.add("selecionada");
            }
        };

        mao.appendChild(visual);
    });
}

function renderizarMesa(cartas) {
    const mesa = document.getElementById("mesaCentral");
    mesa.innerHTML = "";

    if (!Array.isArray(cartas)) return;

    const simbolos = {
        espadas: "♠",
        ouros: "♦",
        paus: "♣",
        copas: "♥"
    };

    cartas.forEach(objetoCarta => {
        const visual = document.createElement("div");

        visual.classList.add("carta");

        visual.classList.add(
            objetoCarta.naipe === "espadas" ||
            objetoCarta.naipe === "paus"
                ? "preto"
                : "vermelho"
        );

        const numero = document.createElement("span");
        numero.textContent = objetoCarta.numero;

        const naipe = document.createElement("span");
        naipe.textContent = simbolos[objetoCarta.naipe] || "?";

        visual.appendChild(numero);
        visual.appendChild(naipe);

        mesa.appendChild(visual);
    });
}

// CORINGAS

function renderizarCoringas(lista) {
    const area = document.getElementById("coringas");
    area.innerHTML = "";

    if (!Array.isArray(lista)) return;

    lista.forEach(coringa => {
        const visual = document.createElement("div");

        visual.classList.add("carta", "coringa");

        const nome = document.createElement("strong");
        nome.textContent = coringa.nome;

        const raridade = document.createElement("span");
        raridade.textContent = coringa.raridade || "";

        visual.appendChild(nome);
        visual.appendChild(raridade);

        area.appendChild(visual);
    });
}
// INFORMAÇÕES DA PARTIDA

function atualizarInfoBlind() {
    if (!estadoPartida || !estadoPartida.blind) return;

    const blind = estadoPartida.blind;
    const mao = estadoPartida.mao || {};

    document.getElementById("pontuacaoAtual").textContent =
        blind.pontuacaoAtual ?? 0;

    document.getElementById("metaBlind").textContent =
        blind.metaBlind ?? 0;

    document.getElementById("valorHands").textContent =
        blind.valorHands ?? 0;

    document.getElementById("valorDiscards").textContent =
        blind.valorDiscards ?? 0;

    document.getElementById("valorDinheiro").textContent =
        "$" + (blind.valorDinheiro ?? 0);

    document.getElementById("valorAnte").textContent =
        blind.ante ?? "-";

    document.getElementById("valorRound").textContent =
        blind.round ?? "-";

    document.getElementById("nomeMao").textContent =
        mao.nome || "Selecione cartas";

    document.getElementById("valorChips").textContent =
        mao.chips ?? 0;

    document.getElementById("valorMult").textContent =
        mao.mult ?? 0;
}

function atualizarInterface() {
    if (!estadoPartida) return;

    renderizarMao(estadoPartida.cartas || []);
    renderizarMesa(estadoPartida.mesa || []);
    renderizarCoringas(estadoPartida.coringas || []);

    atualizarInfoBlind();
}

// INICIAR PARTIDA

document.getElementById("botaoJogar").onclick = async function() {
    if (carregando) return;

    carregando = true;

    try {
        const resposta = await requisicaoAPI("/partidas", "POST", {});

        if (!resposta || !resposta.partidaId) {
            throw new Error("O servidor não retornou o ID da partida.");
        }

        partidaId = resposta.partidaId;
        estadoPartida = resposta;

        document.getElementById("telaInicial").style.display = "none";
        document.getElementById("jogando").style.display = "block";
        document.getElementById("infoBlind").style.display = "flex";

        atualizarInterface();

    } catch (erro) {
        alert("Erro ao iniciar partida: " + erro.message);
    } finally {
        carregando = false;
    }
};

// JOGAR MÃO

document.getElementById("btnJogarMao").onclick = async function() {
    if (!partidaId || carregando) return;

    const idsCartas = pegarCartasSelecionadas();

    if (idsCartas.length === 0) {
        alert("Selecione pelo menos uma carta!");
        return;
    }

    carregando = true;

    try {
        const resposta = await requisicaoAPI(
            `/partidas/${partidaId}/jogar`,
            "POST",
            { cartasSelecionadas: idsCartas }
        );

        estadoPartida = resposta;
        atualizarInterface();

        if (resposta.status === "vitoria") {
            alert("Você venceu o Blind!");
            await abrirLoja();
        } else if (resposta.status === "derrota") {
            alert("Você perdeu a rodada!");
        } else if (resposta.status === "jogo_concluido") {
            alert("Parabéns! Você terminou o jogo!");
            document.getElementById("jogando").style.display = "none";
            document.getElementById("telaInicial").style.display = "block";
        }

    } catch (erro) {
        alert("Erro ao jogar mão: " + erro.message);
    } finally {
        carregando = false;
    }
};

// DESCARTAR CARTAS


document.getElementById("btnDescartar").onclick = async function() {
    if (!partidaId || carregando) return;

    const idsCartas = pegarCartasSelecionadas();

    if (idsCartas.length === 0) {
        alert("Selecione cartas para descartar!");
        return;
    }

    carregando = true;

    try {
        const resposta = await requisicaoAPI(
            `/partidas/${partidaId}/descartar`,
            "POST",
            { cartasSelecionadas: idsCartas }
        );

        estadoPartida = resposta;
        atualizarInterface();

    } catch (erro) {
        alert("Erro ao descartar: " + erro.message);
    } finally {
        carregando = false;
    }
};


// LOJA


async function abrirLoja() {
    try {
        const resposta = await requisicaoAPI("/loja");

        itensLoja = resposta.ofertas || [];
        dinheiroLoja = resposta.dinheiro ?? 0;

        document.getElementById("jogando").style.display = "none";
        document.getElementById("telaLoja").style.display = "flex";

        document.getElementById("mensagemLoja").textContent = "";

        atualizarLoja();

    } catch (erro) {
        alert("Erro ao abrir loja: " + erro.message);
    }
}

function atualizarLoja() {
    document.getElementById("valorDinheiroLoja").textContent =
        "$" + dinheiroLoja;

    const area = document.getElementById("itensLoja");
    area.innerHTML = "";

    itensLoja.forEach(coringa => {
        const item = document.createElement("div");
        item.classList.add("itemLoja");

        const nome = document.createElement("h3");
        nome.textContent = coringa.nome;

        const raridade = document.createElement("p");
        raridade.textContent = "Raridade: " + coringa.raridade;

        const preco = document.createElement("p");
        preco.textContent = "Preço: $" + coringa.preco;

        const botao = document.createElement("button");
        botao.type = "button";
        botao.textContent = "Comprar";

        botao.onclick = function() {
            comprarCoringa(coringa.id);
        };

        item.appendChild(nome);
        item.appendChild(raridade);
        item.appendChild(preco);
        item.appendChild(botao);

        area.appendChild(item);
    });
}

async function comprarCoringa(idCoringa) {
    if (carregando) return;

    carregando = true;

    try {
        const resposta = await requisicaoAPI(
            "/loja/comprar",
            "POST",
            { idCoringa: idCoringa }
        );

        itensLoja = resposta.ofertas || [];
        dinheiroLoja = resposta.dinheiro ?? 0;

        if (estadoPartida) {
            estadoPartida.blind.valorDinheiro = dinheiroLoja;
            estadoPartida.coringas = resposta.coringasPossuidos || [];
            atualizarInterface();
        }

        document.getElementById("mensagemLoja").textContent =
            resposta.mensagem || "Coringa comprado!";

        atualizarLoja();

    } catch (erro) {
        document.getElementById("mensagemLoja").textContent =
            erro.message;
    } finally {
        carregando = false;
    }
}

// Rolar loja

document.getElementById("botaoRolarLoja").onclick = async function() {
    if (carregando) return;

    carregando = true;

    try {
        const resposta = await requisicaoAPI(
            "/loja/rolar",
            "POST",
            {}
        );

        itensLoja = resposta.ofertas || [];
        dinheiroLoja = resposta.dinheiro ?? 0;

        if (estadoPartida) {
            estadoPartida.blind.valorDinheiro = dinheiroLoja;
            atualizarInfoBlind();
        }

        document.getElementById("mensagemLoja").textContent =
            resposta.mensagem || "";

        atualizarLoja();

    } catch (erro) {
        document.getElementById("mensagemLoja").textContent =
            erro.message;
    } finally {
        carregando = false;
    }
};

// Próxima rodada

document.getElementById("botaoProximaRodada").onclick = async function() {
    if (!partidaId || carregando) return;

    carregando = true;

    try {
        const resposta = await requisicaoAPI(
            `/partidas/${partidaId}/proxima-rodada`,
            "POST",
            {}
        );

        if (
            resposta.status === "fim_jogo" ||
            resposta.status === "jogo_concluido"
        ) {
            alert("Parabéns! Você terminou todos os Ante!");

            document.getElementById("telaLoja").style.display = "none";
            document.getElementById("telaInicial").style.display = "block";

            return;
        }

        estadoPartida = resposta;

        document.getElementById("telaLoja").style.display = "none";
        document.getElementById("jogando").style.display = "block";
        document.getElementById("infoBlind").style.display = "flex";

        atualizarInterface();

    } catch (erro) {
        alert("Erro ao iniciar próxima rodada: " + erro.message);
    } finally {
        carregando = false;
    }
};
