import io.javalin.Javalin;

/**
 * Servidor
 */
public class Servidor {

    public static void main(String[] args) {
        Javalin.create(config -> {
            config.staticFiles = "src/main/resources/views";
        }).start(7000);
    }
}