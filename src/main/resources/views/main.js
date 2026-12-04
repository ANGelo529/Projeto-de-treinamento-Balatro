
class carta {
    constructor(numero, naipe, tipo) {
        this.numero = numero
        this.naipe = naipe 
        this.tipo = tipo
    }
}
function redenrizarCarta(objetoCarta) {
    //Cria a div da carta (somente no js)
    const visualCarta = document.createElement('div')
    const mesa = document.getElementById('MaoCartas')
    visualCarta.classList.add('carta')

    console.log("Achou a div?", mesa) 

    
    if (objetoCarta.naipe == "espadas" || objetoCarta.naipe == "paus") {
        visualCarta.classList.add('preto')
    }else{''
        visualCarta.classList.add('vermelho')
    }

    
    if (objetoCarta.naipe == "espadas") {
        visualCarta.classList.add('preto')
          visualCarta.innerHTML = `
            <span>${objetoCarta.numero}</span>
            <span>♠</span>
            `;
        
    }else if(objetoCarta.naipe == "ouros"){
        visualCarta.classList.add('vermelho')
          visualCarta.innerHTML = `
            <span>${objetoCarta.numero}</span>
            <span>♦</span>
            `;
        
    }else if (objetoCarta.naipe == "paus") {
        visualCarta.innerHTML = `
            <span>${objetoCarta.numero}</span>
            <span>♣</span>
            `;
        visualCarta.classList.add('preto')
    }else {
        visualCarta.classList.add('vermelho')
         visualCarta.innerHTML = `
            <span>${objetoCarta.numero}</span>
            <span>♥</span>
            `;
    }

    if (mesa) {
        mesa.appendChild(visualCarta);
    }

    // Permite selecionar/desselecionar a carta ao clicar (máximo 5, igual no Balatro)
    visualCarta.onclick = function() {
        const jaSelecionada = visualCarta.classList.contains('selecionada');
        const totalSelecionadas = document.querySelectorAll('#MaoCartas .selecionada').length;

        if (jaSelecionada) {
            visualCarta.classList.remove('selecionada');
        } else if (totalSelecionadas < 5) {
            visualCarta.classList.add('selecionada');
        }
    };
}
function redenrizarNoMeio(objetoCarta) {
    const visualCarta = document.createElement('div');
    const mesaCentral = document.getElementById('mesaCentral');
    visualCarta.classList.add('carta');

    if (objetoCarta.naipe == "espadas") {
        visualCarta.classList.add('preto');
        visualCarta.innerHTML = `<span>${objetoCarta.numero}</span><span>♠</span>`;
    } else if (objetoCarta.naipe == "ouros") {
        visualCarta.classList.add('vermelho');
        visualCarta.innerHTML = `<span>${objetoCarta.numero}</span><span>♦</span>`;
    } else if (objetoCarta.naipe == "paus") {
        visualCarta.classList.add('preto');
        visualCarta.innerHTML = `<span>${objetoCarta.numero}</span><span>♣</span>`;
    } else {
        visualCarta.classList.add('vermelho');
        visualCarta.innerHTML = `<span>${objetoCarta.numero}</span><span>♥</span>`;
    }

    if (mesaCentral) {
        mesaCentral.appendChild(visualCarta);
    }
}
// --- PAUS ♣ ---
const DoisPaus = new carta("2", "paus", "comun");
const TresPaus = new carta("3", "paus", "comun");
const QuatroPaus = new carta("4", "paus", "comun");
const CincoPaus = new carta("5", "paus", "comun");
const SeisPaus = new carta("6", "paus", "comun");
const SetePaus = new carta("7", "paus", "comun");
const OitoPaus = new carta("8", "paus", "comun");
const NovePaus = new carta("9", "paus", "comun");
const DezPaus = new carta("10", "paus", "comun");
const JPaus = new carta("J", "paus", "comun");
const QPaus = new carta("Q", "paus", "comun");
const KPaus = new carta("K", "paus", "comun");
const APaus = new carta("A", "paus", "comun");

// --- OUROS ♦ ---
const DoisOuros = new carta("2", "ouros", "comun");
const TresOuros = new carta("3", "ouros", "comun");
const QuatroOuros = new carta("4", "ouros", "comun");
const CincoOuros = new carta("5", "ouros", "comun");
const SeisOuros = new carta("6", "ouros", "comun");
const SeteOuros = new carta("7", "ouros", "comun");
const OitoOuros = new carta("8", "ouros", "comun");
const NoveOuros = new carta("9", "ouros", "comun");
const DezOuros = new carta("10", "ouros", "comun");
const JOuros = new carta("J", "ouros", "comun");
const QOuros = new carta("Q", "ouros", "comun");
const KOuros = new carta("K", "ouros", "comun");
const AOuros = new carta("A", "ouros", "comun");

// --- COPAS ♥ ---
const DoisCopas = new carta("2", "copas", "comun");
const TresCopas = new carta("3", "copas", "comun");
const QuatroCopas = new carta("4", "copas", "comun");
const CincoCopas = new carta("5", "copas", "comun");
const SeisCopas = new carta("6", "copas", "comun");
const SeteCopas = new carta("7", "copas", "comun");
const OitoCopas = new carta("8", "copas", "comun");
const NoveCopas = new carta("9", "copas", "comun");
const DezCopas = new carta("10", "copas", "comun");
const JCopas = new carta("J", "copas", "comun");
const QCopas = new carta("Q", "copas", "comun");
const KCopas = new carta("K", "copas", "comun");
const ACopas = new carta("A", "copas", "comun");

// --- ESPADAS ♠ ---
const DoisEspadas = new carta("2", "espadas", "comun");
const TresEspadas = new carta("3", "espadas", "comun");
const QuatroEspadas = new carta("4", "espadas", "comun");
const CincoEspadas = new carta("5", "espadas", "comun");
const SeisEspadas = new carta("6", "espadas", "comun");
const SeteEspadas = new carta("7", "espadas", "comun");
const OitoEspadas = new carta("8", "espadas", "comun");
const NoveEspadas = new carta("9", "espadas", "comun");
const DezEspadas = new carta("10", "espadas", "comun");
const JEspadas = new carta("J", "espadas", "comun");
const QEspadas = new carta("Q", "espadas", "comun");
const KEspadas = new carta("K", "espadas", "comun");
const AEspadas = new carta("A", "espadas", "comun");

const baralho = [
    // Paus
    DoisPaus, TresPaus, QuatroPaus, CincoPaus, SeisPaus, SetePaus, OitoPaus, NovePaus, DezPaus, JPaus, QPaus, KPaus, APaus,
    // Ouros
    DoisOuros, TresOuros, QuatroOuros, CincoOuros, SeisOuros, SeteOuros, OitoOuros, NoveOuros, DezOuros, JOuros, QOuros, KOuros, AOuros,
    // Copas
    DoisCopas, TresCopas, QuatroCopas, CincoCopas, SeisCopas, SeteCopas, OitoCopas, NoveCopas, DezCopas, JCopas, QCopas, KCopas, ACopas,
    // Espadas
    DoisEspadas, TresEspadas, QuatroEspadas, CincoEspadas, SeisEspadas, SeteEspadas, OitoEspadas, NoveEspadas, DezEspadas, JEspadas, QEspadas, KEspadas, AEspadas
];

document.getElementById("botaoJogar").onclick = function(){
    document.getElementById("telaInicial").style.display = "none"
    document.getElementById("jogando").style.display = "block"
    document.getElementById("infoBlind").style.display = "flex"
}

document.getElementById("botaocreditos").onclick = function(){
    document.getElementById("telaInicial").style.display = "none"
    document.getElementById("creditos").style.display = "block"
}

document.getElementById("botaoinstrucoes").onclick = function(){
    document.getElementById("telaInicial").style.display = "none"
    document.getElementById("instrucoes").style.display = "block"
}
document.getElementById("botaoVoltarI").onclick = function(){
    document.getElementById("instrucoes").style.display = "none"
    document.getElementById("telaInicial").style.display = "block"
}

document.getElementById("botaoVoltarC").onclick = function(){
    document.getElementById("creditos").style.display = "none"
    document.getElementById("telaInicial").style.display = "block"
}

document.getElementById("botaoVoltarJ").onclick = function(){
    document.getElementById("jogando").style.display = "none"
    document.getElementById("infoBlind").style.display = "none"
    document.getElementById("telaInicial").style.display = "block"
}

// for (let key of baralho) {
//     redenrizarCarta(key)    
// }
redenrizarCarta(TresPaus);
redenrizarCarta(AOuros);
redenrizarCarta(KCopas);
class Coringa {
    constructor(nome, descricao, imagem) {
        this.nome = nome;
        this.descricao = descricao;
        this.imagem = imagem;
    }
}

function redenrizarCoringa(objetoCoringa) {
    const visualCoringa = document.createElement('div');
    const areaCoringas = document.getElementById('coringas');
    
    visualCoringa.classList.add('carta', 'coringa');
    visualCoringa.innerHTML = `
        <img src="${objetoCoringa.imagem}" alt="${objetoCoringa.nome}" class="imgCoringa">
        <div class="tooltipCoringa">
        <strong class="nomeCoringa">${objetoCoringa.nome}</strong>
        <span class="descCoringa">${objetoCoringa.descricao}</span>
    `;

    if (areaCoringas) {
        areaCoringas.appendChild(visualCoringa);
    }
}

// Botão JOGAR MÃO: move as cartas selecionadas para #mesaCentral
document.getElementById("btnJogarMao").onclick = function() {
    const selecionadas = document.querySelectorAll("#MaoCartas .selecionada");
    const mesaCentral = document.getElementById("mesaCentral");

    if (selecionadas.length === 0) return; // Não faz nada se nenhuma carta estiver selecionada

    mesaCentral.innerHTML = ""; // Limpa a jogada anterior do meio

    selecionadas.forEach(carta => {
        carta.classList.remove("selecionada"); // Abaixa a carta
        carta.onclick = null;                   // Impede clicar nela depois de jogada
        mesaCentral.appendChild(carta);         // Move da mão direto para o meio!
    });
};

// Botão DESCARTAR: remove as cartas selecionadas da mão
document.getElementById("btnDescartar").onclick = function() {
    const selecionadas = document.querySelectorAll("#MaoCartas .selecionada");
    selecionadas.forEach(carta => carta.remove());
};

const ancientJoker = new Coringa("Ancient Joker", "Cada carta jogada com naipe sorteado dá X1.5 Mult (muda no fim da rodada)", "img/Ancient_Joker.webp");
const blackboard = new Coringa("Blackboard", "X3 Mult se todas as cartas na mão forem de Espadas ou Paus", "img/Blackboard.webp");
const blueprint = new Coringa("Blueprint", "Copia a habilidade do Coringa à direita", "img/Blueprint.webp");
const bootstraps = new Coringa("Bootstraps", "+2 Mult para cada $5 que você tem", "img/Bootstraps.webp");
const brainstorm = new Coringa("Brainstorm", "Copia a habilidade do Coringa mais à esquerda", "img/Brainstorm.webp");
const bull = new Coringa("Bull", "+2 Fichas para cada $1 que você tem", "img/Bull.webp");
const burglar = new Coringa("Burglar", "Quando o Blind é selecionado, ganha +3 Mãos e perde todos os descartes", "img/Burglar.webp");
const canio = new Coringa("Canio", "Ganha X1 Mult quando uma carta de realeza é destruída", "img/Canio.webp");
const cardSharp = new Coringa("Card Sharp", "X3 Mult se a mão de pôquer jogada já tiver sido jogada nesta rodada", "img/Card_Sharp.webp");
const ceremonialDagger = new Coringa("Ceremonial Dagger", "Quando o Blind é selecionado, destrói o Coringa à direita e adiciona o dobro do valor de venda ao Mult", "img/Ceremonial_Dagger.webp");
const chicot = new Coringa("Chicot", "Desativa o efeito de todos os Blinds de Chefe", "img/Chicot.webp");
const cleverJoker = new Coringa("Clever Joker", "+80 Fichas se a mão jogada contiver Dois Pares", "img/Clever_Joker.webp");
const craftyJoker = new Coringa("Crafty Joker", "+80 Fichas se a mão jogada contiver um Flush", "img/Crafty_Joker.webp");
const crazyJoker = new Coringa("Crazy Joker", "+12 Mult se a mão jogada contiver uma Sequência", "img/Crazy_Joker.webp");
const deviousJoker = new Coringa("Devious Joker", "+100 Fichas se a mão jogada contiver uma Sequência", "img/Devious_Joker.webp");
const drollJoker = new Coringa("Droll Joker", "+10 Mult se a mão jogada contiver um Flush", "img/Droll_Joker.webp");
const fibonacci = new Coringa("Fibonacci", "Cada Ás, 2, 3, 5 ou 8 jogado dá +8 Mult quando pontuado", "img/Fibonacci.webp");
const fourFingers = new Coringa("Four Fingers", "Todos os Flushes e Sequências podem ser feitos com 4 cartas", "img/Four_Fingers.webp");
const gluttonousJoker = new Coringa("Gluttonous Joker", "Cartas jogadas com naipe de Paus dão +3 Mult quando pontuadas", "img/Gluttonous_Joker.webp");
const greedyJoker = new Coringa("Greedy Joker", "Cartas jogadas com naipe de Ouros dão +3 Mult quando pontuadas", "img/Greedy_Joker.webp");
const hack = new Coringa("Hack", "Reativa cada 2, 3, 4 ou 5 jogado", "img/Hack.webp");
const hiker = new Coringa("Hiker", "Cada carta jogada ganha +5 Fichas permanentemente quando pontuada", "img/Hiker.webp");
const joker = new Coringa("Joker", "+4 Mult", "img/Joker.webp");
const jollyJoker = new Coringa("Jolly Joker", "+8 Mult se a mão jogada contiver um Par", "img/Jolly_Joker.webp");
const loyaltyCard = new Coringa("Loyalty Card", "X4 Mult a cada 6 mãos jogadas", "img/Loyalty_Card.webp");
const lustyJoker = new Coringa("Lusty Joker", "Cartas jogadas com naipe de Copas dão +3 Mult quando pontuadas", "img/Lusty_Joker.webp");
const madJoker = new Coringa("Mad Joker", "+10 Mult se a mão jogada contiver Dois Pares", "img/Mad_Joker.webp");
const madness = new Coringa("Madness", "Quando Small ou Big Blind é selecionado, ganha X0.5 Mult e destrói um Coringa aleatório", "img/Madness.webp");
const pareidolia = new Coringa("Pareidolia", "Todas as cartas são consideradas cartas de realeza", "img/Pareidolia.webp");
const perkeo = new Coringa("Perkeo", "Cria uma cópia Negativa de 1 carta consumível aleatória em sua posse no final da loja", "img/Perkeo.webp");
const rocket = new Coringa("Rocket", "Ganha $1 no fim da rodada. O pagamento aumenta em $2 quando o Boss Blind é derrotado", "img/Rocket.webp");
const slyJoker = new Coringa("Sly Joker", "+50 Fichas se a mão jogada contiver um Par", "img/Sly_Joker.webp");
const spaceJoker = new Coringa("Space Joker", "Chance de 1 em 4 de aprimorar o nível da mão de pôquer jogada", "img/Space_Joker.webp");
const stuntman = new Coringa("Stuntman", "+250 Fichas, -2 de tamanho de mão", "img/Stuntman.webp");
const theDuo = new Coringa("The Duo", "X2 Mult se a mão jogada contiver um Par", "img/The_Duo.webp");
const theFamily = new Coringa("The Family", "X4 Mult se a mão jogada contiver uma Quadra", "img/The_Family.webp");
const theTrio = new Coringa("The Trio", "X3 Mult se a mão jogada contiver uma Trinca", "img/The_Trio.webp");
const toTheMoon = new Coringa("To the Moon", "Ganha $1 extra de juros para cada $5 que você tiver no fim da rodada", "img/To_the_Moon.webp");
const tradingCard = new Coringa("Trading Card", "Se o primeiro descarte da rodada tiver apenas 1 carta, destrói ela e ganha $3", "img/Trading_Card.webp");
const triboulet = new Coringa("Triboulet", "Reis e Rainhas jogados dão X2 Mult cada quando pontuados", "img/Triboulet.webp");
const vagabond = new Coringa("Vagabond", "Cria uma carta de Tarô se a mão for jogada com $4 ou menos", "img/Vagabond.webp");
const wilyJoker = new Coringa("Wily Joker", "+100 Fichas se a mão jogada contiver uma Trinca", "img/Wily_Joker.webp");
const wrathfulJoker = new Coringa("Wrathful Joker", "Cartas jogadas com naipe de Espadas dão +3 Mult quando pontuadas", "img/Wrathful_Joker.webp");
const yorick = new Coringa("Yorick", "Este Coringa ganha X1 Mult a cada 23 cartas descartadas", "img/Yorick.webp");
const zanyJoker = new Coringa("Zany Joker", "+12 Mult se a mão jogada contiver uma Trinca", "img/Zany_Joker.webp");

const coringas = [
    ancientJoker, blackboard, blueprint, bootstraps, brainstorm, bull, burglar, canio, cardSharp, ceremonialDagger,

    chicot, cleverJoker, craftyJoker, crazyJoker, deviousJoker, drollJoker, fibonacci,

    fourFingers, gluttonousJoker, greedyJoker, hack, hiker, joker, jollyJoker, loyaltyCard, lustyJoker, madJoker, madness, pareidolia, perkeo,

    rocket, slyJoker, spaceJoker, stuntman, theDuo, theFamily, theTrio, toTheMoon, tradingCard, triboulet, vagabond, wilyJoker, wrathfulJoker, yorick, zanyJoker

];

redenrizarCoringa(ancientJoker)

// Guarda os dados do usuário quando o login for aceito
let usuarioAtual = null;

// Lê e valida os campos da tela de login
function pegarDadosLogin() {
    const inputUsuario = document.getElementById("inputUsuario");
    const inputSenha = document.getElementById("inputSenha");
    const mensagem = document.getElementById("mensagemLogin");

    const usuario = inputUsuario.value.trim();
    const senha = inputSenha.value.trim();

    if (!usuario || !senha) {
        mensagem.textContent = "Preencha usuário e senha.";
        return null;
    }

    mensagem.textContent = "";
    return { usuario, senha };
}

// Botão ENTRAR (consulta no back-end)
const formLogin = document.getElementById("formLogin");
if (formLogin) {
    btnenviar.onclick = async function (event) { //quando o botão é clicado executa a função 
        event.preventDefault(); // Impede o recarregamento da página

        const dados = pegarDadosLogin();
        if (!dados) return;

       const resp = await fetch("/src/main/resources/server/Servidor.java", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ nome })
        });

        usuarioAtual = dados.usuario;
        mostrarTela("telaInicial");
    };
}

// Botão CADASTRAR (guarda no banco via back-end)
const botaoCadastrar = document.getElementById("botaoCadastrar");
if (botaoCadastrar) {
    botaoCadastrar.onclick = function () {
        const dados = pegarDadosLogin();
        if (!dados) return;

       //api vem aqui 
    };
}

let infoBlindEstado = {
    pontuacaoAtual: 0,
    nomeMao: "Selecione cartas",
    valorChips: 0,
    valorMult: 0,
    valorDinheiro: "$4",
    metaBlind: 300,
    valorHands: 4,
    valorDiscards: 3,
    valorAnte: "1/8",
    valorRound: 1
};

function atualizarInfoBlind() {
    document.getElementById("pontuacaoAtual").textContent = infoBlindEstado.pontuacaoAtual;
    document.getElementById("nomeMao").textContent = infoBlindEstado.nomeMao;
    document.getElementById("valorChips").textContent = infoBlindEstado.valorChips;
    document.getElementById("valorMult").textContent = infoBlindEstado.valorMult;
    document.getElementById("valorDinheiro").textContent = infoBlindEstado.valorDinheiro;
    document.getElementById("metaBlind").textContent = infoBlindEstado.metaBlind;
    document.getElementById("valorHands").textContent = infoBlindEstado.valorHands;
    document.getElementById("valorDiscards").textContent = infoBlindEstado.valorDiscards;
    document.getElementById("valorAnte").textContent = infoBlindEstado.valorAnte;
    document.getElementById("valorRound").textContent = infoBlindEstado.valorRound;
}

// Variáveis da loja para receber/enviar dados com a API
let itensLoja = []; // Ex.: lista de itens/coringas que vêm do back-end
let dinheiroLoja = 0; // Saldo atualizado na loja
let itemSelecionadoLoja = null; // Item escolhido para comprar/enviar na requisição
let acaoLoja = null; // Ex.: "comprar", "rolar" ou "proxima_rodada"
let respostaApiLoja = null; // Retorno da API para a loja

function atualizarLoja() {
    document.getElementById("valorDinheiroLoja").textContent = dinheiroLoja;
    document.getElementById("itensLoja").textContent = itensLoja;
    document.getElementById("itemSelecionadoLoja").textContent = itemSelecionadoLoja;
    document.getElementById("acaoLoja").textContent = acaoLoja;
    document.getElementById("respostaApiLoja").textContent = respostaApiLoja;
}
function abrirLoja() {
    document.getElementById("jogando").style.display = "none";
    document.getElementById("infoBlind").style.display = "none";
    document.getElementById("telaLoja").style.display = "flex";

    // api vem aqui
    atualizarLoja();
}

function fecharLoja() {
    document.getElementById("telaLoja").style.display = "none";
    document.getElementById("jogando").style.display = "block";
    document.getElementById("infoBlind").style.display = "flex";

    // api vem aqui
}

// Já liga o botão "Próxima Rodada" da loja para fechar a loja e voltar pro jogo
document.getElementById("botaoProximaRodada").onclick = function () {
    fecharLoja();
};

// --- CARTAS DE TARÔ ---
class Taro {
    constructor(nome, descricao, imagem) {
        this.nome = nome;
        this.descricao = descricao;
        this.imagem = imagem;
    }
}

// --- CARTAS DE PLANETA ---
class Planeta {
    constructor(nome, descricao, imagem) {
        this.nome = nome;
        this.descricao = descricao;
        this.imagem = imagem;
    }
}