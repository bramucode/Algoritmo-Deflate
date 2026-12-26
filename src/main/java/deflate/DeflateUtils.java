package deflate;

import java.nio.charset.StandardCharsets;

public class DeflateUtils {
    // calcolo dell'occupazione del testo nella ram
    public static int calcoloMemoria(String str) {
        return str.getBytes(StandardCharsets.UTF_8).length;
    }
}