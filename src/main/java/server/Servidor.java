package server;
import io.javalin.Javalin;
import io.javalin.http.staticfiles.Location;

/**
 * Servidor
 */
public class Servidor {

    public static void main(String[] args) {
        Javalin.create(config -> {
            config.staticFiles.add("frontend", Location.EXTERNAL);
        }).start(7000);
    }
}