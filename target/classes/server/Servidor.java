import io.javalin.Javalin;

/**
 * Servidor
 */
public class Servidor {

    public static void main(String[] args) {
        Javalin.create(config -> {
            config.staticFiles = "application/json";
        }).start(7000);
    }
}