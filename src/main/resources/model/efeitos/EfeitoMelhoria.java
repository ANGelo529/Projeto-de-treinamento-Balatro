package model.efeitos;

import model.contextos.ContextoMao;

/* Interface funcional que define o contrato para efeitos de melhorias no jogo.*/
@FunctionalInterface
public interface EfeitoMelhoria {

    ContextoMao aplicarMelhoria(ContextoMao contextoMao);
}