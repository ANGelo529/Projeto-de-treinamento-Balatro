let partidaId = null;
let estadoPartida = null;
let usuarioAtual = null;
let carregando = false;
let itensLoja = [];
let dinheiroLoja = 0;

const API = "/api";
const dadosCoringas = {
  1: {
    descricao: "+4 de Mult por carta de Ouros pontuada.",
    imagem: "Greedy_Joker.webp",
  },
  2: {
    descricao: "+4 de Mult por carta de Copas pontuada.",
    imagem: "Lusty_Joker.webp",
  },
  3: {
    descricao: "+4 de Mult por carta de Espadas pontuada.",
    imagem: "Wrathful_Joker.webp",
  },
  4: {
    descricao: "+4 de Mult por carta de Paus pontuada.",
    imagem: "Gluttonous_Joker.webp",
  },
  5: { descricao: "+4 de Mult.", imagem: "Joker.webp" },
  6: { descricao: "+8 de Mult ao formar um Par.", imagem: "Jolly_Joker.webp" },
  7: {
    descricao: "+12 de Mult ao formar uma Trinca.",
    imagem: "Zany_Joker.webp",
  },
  8: {
    descricao: "+10 de Mult ao formar Dois Pares.",
    imagem: "Mad_Joker.webp",
  },
  9: {
    descricao: "+12 de Mult ao formar uma Sequência.",
    imagem: "Crazy_Joker.webp",
  },
  10: {
    descricao: "+10 de Mult ao formar um Flush.",
    imagem: "Droll_Joker.webp",
  },
  11: { descricao: "+50 de Mult ao formar um Par.", imagem: "Sly_Joker.webp" },
  12: {
    descricao: "+100 de Mult ao formar uma Trinca.",
    imagem: "Wily_Joker.webp",
  },
  13: {
    descricao: "+80 de Mult ao formar Dois Pares.",
    imagem: "Clever_Joker.webp",
  },
  14: {
    descricao: "+100 de Mult ao formar uma Sequência.",
    imagem: "Devious_Joker.webp",
  },
  15: {
    descricao: "+80 de Mult ao formar um Flush.",
    imagem: "Crafty_Joker.webp",
  },
  16: {
    descricao: "Permite Sequências e Flushes com 4 ou mais cartas.",
    imagem: "Four_Fingers.webp",
  },
  17: {
    descricao:
      "Remove o coringa à direita e acumula o preço dele como bônus de Mult.",
    imagem: "Ceremonial_Dagger.webp",
  },
  18: {
    descricao: "Quadruplica o Mult depois de acumular 6 ativações.",
    imagem: "Loyalty_Card.webp",
  },
  19: {
    descricao: "+8 de Mult por carta pontuada: Ás, 2, 3, 5 ou 8.",
    imagem: "Fibonacci.webp",
  },
  20: {
    descricao: "Cartas 2, 3, 4 ou 5 repetem os efeitos dos outros coringas.",
    imagem: "Hack.webp",
  },
  21: {
    descricao: "Efeito ainda não implementado.",
    imagem: "Pareidolia.webp",
  },
  22: {
    descricao: "Tem 1 chance em 4 de aumentar o nível da mão jogada.",
    imagem: "Space_Joker.webp",
  },
  23: {
    descricao: "Efeito ainda não implementado.",
    imagem: "Blackboard.webp",
  },
  24: {
    descricao: "Zera os descartes e concede mais 3 mãos.",
    imagem: "Burglar.webp",
  },
  25: { descricao: "Efeito ainda não implementado.", imagem: "Hiker.webp" },
  26: {
    descricao: "Efeito ainda não implementado.",
    imagem: "Card_Sharp.webp",
  },
  27: {
    descricao: "Remove um coringa aleatório e acumula um bônus.",
    imagem: "Madness.webp",
  },
  28: { descricao: "Efeito ainda não implementado.", imagem: "Rocket.webp" },
  29: {
    descricao: "Efeito ainda não implementado.",
    imagem: "To_the_Moon.webp",
  },
  30: { descricao: "Efeito ainda não implementado.", imagem: "Bull.webp" },
  31: {
    descricao: "+250 fichas e reduz o tamanho da mão em 2.",
    imagem: "Stuntman.webp",
  },
  32: {
    descricao: "Repete o efeito do coringa à esquerda.",
    imagem: "Blueprint.webp",
  },
  33: {
    descricao: "Repete o efeito do coringa à direita.",
    imagem: "Brainstorm.webp",
  },
  34: {
    descricao: "Cartas do naipe sorteado recebem x1,5 Mult.",
    imagem: "Ancient_Joker.webp",
  },
  35: { descricao: "Efeito ainda não implementado.", imagem: "Vagabond.webp" },
  36: {
    descricao: "Multiplica o Mult por 2 se a mão tiver um Par.",
    imagem: "The_Duo.webp",
  },
  37: {
    descricao: "Multiplica o Mult por 3 se a mão tiver uma Trinca.",
    imagem: "The_Trio.webp",
  },
  38: {
    descricao: "Multiplica o Mult por 4 se a mão tiver uma Quadra.",
    imagem: "The_Family.webp",
  },
  39: {
    descricao: "Multiplica o Mult por 3 se a mão tiver uma Sequência.",
    imagem: null,
  },
  40: {
    descricao: "Multiplica o Mult por 2 se a mão tiver um Flush.",
    imagem: null,
  },
  41: { descricao: "Efeito ainda não implementado.", imagem: "Canio.webp" },
  42: {
    descricao: "Reis e Damas pontuados duplicam o Mult.",
    imagem: "Triboulet.webp",
  },
  43: { descricao: "Efeito ainda não implementado.", imagem: "Yorick.webp" },
  44: { descricao: "Efeito ainda não implementado.", imagem: "Chicot.webp" },
  45: { descricao: "Efeito ainda não implementado.", imagem: "Perkeo.webp" },
};

// REQUISIÇÕES
async function requisicaoAPI(rota, metodo = "GET", dados = null) {
  const configuracao = {
    method: metodo,
    headers: {
      "Content-Type": "application/json",
    },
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
// LOGIN E CADASTRO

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

document.getElementById("formLogin").onsubmit = async function (event) {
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

document.getElementById("botaoCadastrar").onclick = async function () {
  const dados = pegarDadosLogin();
  if (!dados) return;

  try {
    const resposta = await requisicaoAPI("/usuarios", "POST", dados);
    alert(resposta.mensagem || "Cadastro realizado com sucesso!"); // alert abre uma janela de alerta com a mensagem do servidor
  } catch (erro) {
    document.getElementById("mensagemLogin").textContent = erro.message;
  }
};
// NAVEGAÇÃO

document.getElementById("botaocreditos").onclick = function () {
  document.getElementById("telaInicial").style.display = "none";
  document.getElementById("creditos").style.display = "block";
};

document.getElementById("botaoinstrucoes").onclick = function () {
  document.getElementById("telaInicial").style.display = "none";
  document.getElementById("instrucoes").style.display = "block";
};

document.getElementById("botaoVoltarI").onclick = function () {
  document.getElementById("instrucoes").style.display = "none";
  document.getElementById("telaInicial").style.display = "block";
};

document.getElementById("botaoVoltarC").onclick = function () {
  document.getElementById("creditos").style.display = "none";
  document.getElementById("telaInicial").style.display = "block";
};

document.getElementById("botaoVoltarJ").onclick = function () {
  document.getElementById("jogando").style.display = "none";
  document.getElementById("infoBlind").style.display = "none";
  document.getElementById("telaInicial").style.display = "block";
};
// CARTAS

function pegarCartasSelecionadas() {
  //acha as cartas selecionadas na mão do jogador e retorna um array com os ids dessas cartas
  const selecionadas = document.querySelectorAll("#MaoCartas .selecionada");

  return Array.from(selecionadas).map((carta) => Number(carta.dataset.id));
}

function renderizarMao(cartas) {
  const mao = document.getElementById("MaoCartas");
  mao.innerHTML = "";

  if (!Array.isArray(cartas)) return;

  const simbolos = {
    espadas: "♠",
    ouros: "♦",
    paus: "♣",
    copas: "♥",
  };

  cartas.forEach((objetoCarta) => {
    const visual = document.createElement("div");

    visual.classList.add("carta");
    visual.dataset.id = objetoCarta.id;

    visual.classList.add(
      objetoCarta.naipe === "espadas" || objetoCarta.naipe === "paus"
        ? "preto"
        : "vermelho",
    );

    const numero = document.createElement("span");
    numero.textContent = objetoCarta.numero;

    const naipe = document.createElement("span");
    naipe.textContent = simbolos[objetoCarta.naipe] || "?";

    visual.appendChild(numero);
    visual.appendChild(naipe);

    visual.onclick = function () {
      if (carregando) return;

      const selecionadas = document.querySelectorAll("#MaoCartas .selecionada");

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
    copas: "♥",
  };

  cartas.forEach((objetoCarta) => {
    const visual = document.createElement("div");

    visual.classList.add("carta");

    visual.classList.add(
      objetoCarta.naipe === "espadas" || objetoCarta.naipe === "paus"
        ? "preto"
        : "vermelho",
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

function criarImagemCoringa(coringa, aoFalhar) {
  const dadosCoringa = dadosCoringas[coringa.id] || {};
  if (!dadosCoringa.imagem) return null;

  const imagem = document.createElement("img");
  imagem.classList.add("imgCoringa");
  imagem.src = `imgCoringas/${dadosCoringa.imagem}`;
  imagem.alt = coringa.nome;
  imagem.onerror = function () {
    imagem.remove();
    if (aoFalhar) aoFalhar();
  };

  return imagem;
}

function renderizarCoringas(lista) {
  const area = document.getElementById("coringas");
  area.innerHTML = "";

  if (!Array.isArray(lista)) return;

  lista.forEach((coringa) => {
    const visual = document.createElement("div");

    visual.classList.add("carta", "coringa");

    const nome = document.createElement("strong");
    nome.textContent = coringa.nome;

    const raridade = document.createElement("span");
    raridade.textContent = coringa.raridade || "";

    const dadosCoringa = dadosCoringas[coringa.id] || {};
    const imagem = criarImagemCoringa(coringa, function () {
      visual.appendChild(nome);
      visual.appendChild(raridade);
    });
    if (imagem) {
      visual.appendChild(imagem);
    } else {
      visual.appendChild(nome);
      visual.appendChild(raridade);
    }

    const tooltip = document.createElement("div");
    tooltip.classList.add("tooltipCoringa");

    const nomeTooltip = document.createElement("strong");
    nomeTooltip.classList.add("nomeCoringa");
    nomeTooltip.textContent = coringa.nome;

    const descricao = document.createElement("span");
    descricao.classList.add("descCoringa");
    descricao.textContent = dadosCoringa.descricao || "Descrição indisponível.";

    tooltip.appendChild(nomeTooltip);
    tooltip.appendChild(descricao);

    visual.appendChild(tooltip);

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

  document.getElementById("metaBlind").textContent = blind.metaBlind ?? 0;

  document.getElementById("valorHands").textContent = blind.valorHands ?? 0;

  document.getElementById("valorDiscards").textContent =
    blind.valorDiscards ?? 0;

  document.getElementById("valorDinheiro").textContent =
    "$" + (blind.valorDinheiro ?? 0);

  document.getElementById("valorAnte").textContent = blind.ante ?? "-";

  document.getElementById("valorRound").textContent = blind.round ?? "-";

  document.getElementById("nomeMao").textContent =
    mao.nome || "Selecione cartas";

  document.getElementById("valorChips").textContent = mao.chips ?? 0;

  document.getElementById("valorMult").textContent = mao.mult ?? 0;
}

function atualizarInterface() {
  if (!estadoPartida) return;

  renderizarMao(estadoPartida.cartas || []);
  renderizarMesa(estadoPartida.mesa || []);
  renderizarCoringas(estadoPartida.coringas || []);

  atualizarInfoBlind();
}

// INICIAR PARTIDA

document.getElementById("botaoJogar").onclick = async function () {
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

document.getElementById("btnJogarMao").onclick = async function () {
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
      { cartasSelecionadas: idsCartas },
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

document.getElementById("btnDescartar").onclick = async function () {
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
      { cartasSelecionadas: idsCartas },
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
  document.getElementById("valorDinheiroLoja").textContent = "$" + dinheiroLoja;

  const area = document.getElementById("itensLoja");
  area.innerHTML = "";

  itensLoja.forEach((coringa) => {
    const item = document.createElement("div");
    item.classList.add("itemLoja");

    const imagem = criarImagemCoringa(coringa);
    if (imagem) item.appendChild(imagem);

    const nome = document.createElement("h3");
    nome.classList.add("nomeItem");
    nome.textContent = coringa.nome;

    const raridade = document.createElement("p");
    raridade.textContent = "Raridade: " + coringa.raridade;

    const dadosCoringa = dadosCoringas[coringa.id] || {};
    const descricao = document.createElement("p");
    descricao.classList.add("descItem");
    descricao.textContent = dadosCoringa.descricao || "Descrição indisponível.";

    const preco = document.createElement("p");
    preco.classList.add("precoItem");
    preco.textContent = "Preço: $" + coringa.preco;

    const botao = document.createElement("button");
    botao.type = "button";
    botao.classList.add("btnComprarItem");
    botao.textContent = "Comprar";

    botao.onclick = function () {
      comprarCoringa(coringa.id);
    };

    item.appendChild(nome);
    item.appendChild(raridade);
    item.appendChild(descricao);
    item.appendChild(preco);
    item.appendChild(botao);

    area.appendChild(item);
  });
}

async function comprarCoringa(idCoringa) {
  if (carregando) return;

  carregando = true;

  try {
    const resposta = await requisicaoAPI("/loja/comprar", "POST", {
      idCoringa: idCoringa,
    });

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
    document.getElementById("mensagemLoja").textContent = erro.message;
  } finally {
    carregando = false;
  }
}

// Rolar loja

document.getElementById("botaoRolarLoja").onclick = async function () {
  if (carregando) return;

  carregando = true;

  try {
    const resposta = await requisicaoAPI("/loja/rolar", "POST", {});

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
    document.getElementById("mensagemLoja").textContent = erro.message;
  } finally {
    carregando = false;
  }
};

// Próxima rodada

document.getElementById("botaoProximaRodada").onclick = async function () {
  if (!partidaId || carregando) return;

  carregando = true;

  try {
    const resposta = await requisicaoAPI(
      `/partidas/${partidaId}/proxima-rodada`,
      "POST",
      {},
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
