import model.GameState;
import model.usuario.Usuario;
import util.TesteSaida;

//Classe que agrupa todas as outras em uma aplicação 
public class Main {

    public static void main(String[] args) {
        Usuario usuario = TesteSaida.getUsuarioDev();
        GameState.setUsuario(usuario);
        GameState.iniciarSeed(GameState.getSeed());
        GameState.inicializarDados();
        GameState.controleJogo();
    }
}
