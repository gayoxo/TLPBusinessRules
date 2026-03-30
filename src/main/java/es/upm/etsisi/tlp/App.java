package es.upm.etsisi.tlp;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class App {

    public static void main(String[] args) throws Exception {

        if (args.length != 1) {
            System.out.println("Uso: java Main fichero.txt");
            return;
        }

        List<String> lineas = Files.readAllLines(Path.of(args[0]));
        LexerER lexer = new LexerER();

        for (int i = 0; i < lineas.size(); i++) {
            String linea = lineas.get(i).trim();

            if (linea.isEmpty()) {
                continue;
            }

            String[] tokens = linea.split("\\s+");

            for (String token : tokens) {
                lexer.procesarToken(token, i + 1);
            }
        }

        System.out.println("=== PILA DE TOKENS RECONOCIDOS ===");
        if (lexer.getPila().isEmpty()) {
            System.out.println("Pila vacía.");
        } else {
            for (String s : lexer.getPila()) {
                System.out.println(s);
            }
        }

        System.out.println();
        System.out.println("=== LOG DE ERRORES ===");
        if (lexer.getErrores().isEmpty()) {
            System.out.println("Sin errores léxicos.");
        } else {
            for (String e : lexer.getErrores()) {
                System.out.println(e);
            }
        }
    }
}
