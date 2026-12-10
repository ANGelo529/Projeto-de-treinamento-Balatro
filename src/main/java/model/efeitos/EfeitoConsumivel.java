    package model.efeitos;

    import model.contextos.ContextoMao;
    import model.enums.MaoPoker;
    import validation.ValidadorPoker;

    /*
    * Interface funcional que define o contrato para efeitos de consumíveis no
    * jogo.
    * Cada efeito de consumível deve implementar o método aplicarConsumivel,
    * que recebe um contexto de mão de poker e retorna o contexto modificado após a
    * aplicação do efeito.
    */
    @FunctionalInterface
    public interface EfeitoConsumivel {

        ContextoMao aplicarConsumivel(ContextoMao ctx);

        // Implementação do efeito do Plutão
        static EfeitoConsumivel aplicarPlutao() {
            return ctx -> {
                MaoPoker maopoker = MaoPoker.CARTAALTA;
                ValidadorPoker.getListaMaosPoker().get(maopoker).uparMao(); // Incrementa a mão de poker
                return ctx;
            };
        }

        // Implementação do efeito do Mercúrio
        static EfeitoConsumivel aplicarMercurio() {
            return ctx -> {
                MaoPoker maopoker = MaoPoker.PAR;
                ValidadorPoker.getListaMaosPoker().get(maopoker).uparMao(); // Incrementa a mão de poker
                return ctx;
            };
        }

        // Implementação do efeito de Urano
        static EfeitoConsumivel aplicarUrano() {
            return ctx -> {
                MaoPoker maopoker = MaoPoker.DOISPARES;
                ValidadorPoker.getListaMaosPoker().get(maopoker).uparMao(); // Incrementa a mão de poker
                return ctx;
            };
        }

        // Implementação do efeito de Vênus
        static EfeitoConsumivel aplicarVenus() {
            return ctx -> {
                MaoPoker maopoker = MaoPoker.TRINCA;
                ValidadorPoker.getListaMaosPoker().get(maopoker).uparMao(); // Incrementa a mão de poker
                return ctx;
            };
        }

        // Implementação do efeito de Saturno
        static EfeitoConsumivel aplicarSaturno() {
            return ctx -> {
                MaoPoker maopoker = MaoPoker.SEQUENCIA;
                ValidadorPoker.getListaMaosPoker().get(maopoker).uparMao(); // Incrementa a mão de poker
                return ctx;
            };
        }

        // Implementação do efeito de Júpiter
        static EfeitoConsumivel aplicarJupiter() {
            return ctx -> {
                MaoPoker maopoker = MaoPoker.FLUSH;
                ValidadorPoker.getListaMaosPoker().get(maopoker).uparMao(); // Incrementa a mão de poker
                return ctx;
            };
        }

        // Implementação do efeito da Terra
        static EfeitoConsumivel aplicarTerra() {
            return ctx -> {
                MaoPoker maopoker = MaoPoker.FULLHOUSE;
                ValidadorPoker.getListaMaosPoker().get(maopoker).uparMao(); // Incrementa a mão de poker
                return ctx;
            };
        }

        // Implementação do efeito de Marte
        static EfeitoConsumivel aplicarMarte() {
            return ctx -> {
                MaoPoker maopoker = MaoPoker.QUADRA;
                ValidadorPoker.getListaMaosPoker().get(maopoker).uparMao(); // Incrementa a mão de poker
                return ctx;
            };
        }

        // Implementação do efeito de Netuno
        static EfeitoConsumivel aplicarNetuno() {
            return ctx -> {
                MaoPoker maopoker = MaoPoker.STRAIGHTFLUSH;
                ValidadorPoker.getListaMaosPoker().get(maopoker).uparMao(); // Incrementa a mão de poker
                return ctx;
            };
        }

        // Implementação do efeito de O Tolo
        static EfeitoConsumivel aplicarOtolo() {
            return ctx -> {
                // TODO: Implementar efeito de O Tolo depois
                return ctx;
            };
        }

        // Implementação do efeito de A Mágica
        static EfeitoConsumivel aplicarAmagica() {
            return ctx -> {
                // TODO: Implementar efeito de A Mágica depois
                return ctx;
            };
        }

        // Implementação do efeito de A Alta Sacerdotisa
        static EfeitoConsumivel aplicarAltaSacerdotisa() {
            return ctx -> {
                // TODO: Implementar efeito de A Alta Sacerdotisa depois
                return ctx;
            };
        }

        // Implementação do efeito de A Imperatriz
        static EfeitoConsumivel aplicarAimperatriz() {
            return ctx -> {
                // TODO: Implementar efeito de A Imperatriz depois
                return ctx;
            };
        }

        // Implementação do efeito de O Imperador
        static EfeitoConsumivel aplicarOemperador() {
            return ctx -> {
                // TODO: Implementar efeito de O Imperador depois
                return ctx;
            };
        }

        // Implementação do efeito de O Hierofante
        static EfeitoConsumivel aplicarOhierofante() {
            return ctx -> {
                // TODO: Implementar efeito de O Hierofante depois
                return ctx;
            };
        }

        // Implementação do efeito de Os Amantes
        static EfeitoConsumivel aplicarOsamantes() {
            return ctx -> {
                // TODO: Implementar efeito de Os Amantes depois
                return ctx;
            };
        }

        // Implementação do efeito de A Carruagem
        static EfeitoConsumivel aplicarAcarruagem() {
            return ctx -> {
                // TODO: Implementar efeito de A Carruagem depois
                return ctx;
            };
        }

        // Implementação do efeito de A Justiça
        static EfeitoConsumivel aplicarAjustica() {
            return ctx -> {
                // TODO: Implementar efeito de A Justiça depois
                return ctx;
            };
        }

        // Implementação do efeito de O Eremita
        static EfeitoConsumivel aplicarOeremita() {
            return ctx -> {
                // TODO: Implementar efeito de O Eremita depois
                return ctx;
            };
        }

        // Implementação do efeito de A Roda da Fortuna
        static EfeitoConsumivel aplicarArodadafortuna() {
            return ctx -> {
                // TODO: Implementar efeito de A Roda da Fortuna depois
                return ctx;
            };
        }

        // Implementação do efeito de A Forca
        static EfeitoConsumivel aplicarAforca() {
            return ctx -> {
                // TODO: Implementar efeito de A Forca depois
                return ctx;
            };
        }

        // Implementação do efeito de O Enforcado
        static EfeitoConsumivel aplicarOenforcado() {
            return ctx -> {
                // TODO: Implementar efeito de O Enforcado depois
                return ctx;
            };
        }

        // Implementação do efeito de A Morte
        static EfeitoConsumivel aplicarAmorte() {
            return ctx -> {
                // TODO: Implementar efeito de A Morte depois
                return ctx;
            };
        }

        // Implementação do efeito de A Temperança
        static EfeitoConsumivel aplicarAtemperanca() {
            return ctx -> {
                // TODO: Implementar efeito de A Temperança depois
                return ctx;
            };
        }

        // Implementação do efeito de O Diabo
        static EfeitoConsumivel aplicarOdiabo() {
            return ctx -> {
                // TODO: Implementar efeito de O Diabo depois
                return ctx;
            };
        }

        // Implementação do efeito de A Torre
        static EfeitoConsumivel aplicarAtorre() {
            return ctx -> {
                // TODO: Implementar efeito de A Torre depois
                return ctx;
            };
        }

        // Implementação do efeito de A Estrela
        static EfeitoConsumivel aplicarAestrela() {
            return ctx -> {
                // TODO: Implementar efeito de A Estrela depois
                return ctx;
            };
        }

        // Implementação do efeito de A Lua
        static EfeitoConsumivel aplicarAlua() {
            return ctx -> {
                // TODO: Implementar efeito de A Lua depois
                return ctx;
            };
        }

        // Implementação do efeito de O Sol
        static EfeitoConsumivel aplicarOsol() {
            return ctx -> {
                // TODO: Implementar efeito de O Sol depois
                return ctx;
            };
        }

        // Implementação do efeito de O Juízo
        static EfeitoConsumivel aplicarOjuizo() {
            return ctx -> {
                // TODO: Implementar efeito de O Juízo depois
                return ctx;
            };
        }

        // Implementação do efeito de O Mundo
        static EfeitoConsumivel aplicarOmundo() {
            return ctx -> {
                // TODO: Implementar efeito de O Mundo depois
                return ctx;
            };
        }
    }
