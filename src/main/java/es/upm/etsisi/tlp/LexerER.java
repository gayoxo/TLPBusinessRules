package es.upm.etsisi.tlp;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import java.util.regex.Pattern;

public class LexerER {

    private final Stack<String> pila = new Stack<>();
    private final List<String> errores = new ArrayList<>();

    private static final Pattern RESERVADA_ESTRUCTURA =
            Pattern.compile("^(empleado|recurso|regla|permitir|denegar|si)$");

    private static final Pattern RESERVADA_DOMINIO =
            Pattern.compile("^(interno|externo|nivel|tipo|departamento|proyecto)$");

    private static final Pattern ID_PERSONA =
            Pattern.compile("^[A-Za-z]{3,6}[0-9]{1,4}$");

    private static final Pattern ID_RECURSO =
            Pattern.compile("^[A-Za-z]{1,9}$");

    private static final Pattern NIVEL =
            Pattern.compile("^([0-9]|1[0-9]|20)$");

    private static final Pattern OPERADOR =
            Pattern.compile("^(==|>=|<=|>|<)$");

    private static final Pattern FLECHA =
            Pattern.compile("^->$");

    private static final Pattern PUNTO_Y_COMA =
            Pattern.compile("^;$");

    private static final Pattern DOS_PUNTOS =
            Pattern.compile("^:$");

    private static final Pattern PUNTO =
            Pattern.compile("^\\.$");

    public void procesarToken(String token, int linea) {
        if (token == null || token.isBlank()) {
            return;
        }

        if (RESERVADA_ESTRUCTURA.matcher(token).matches()) {
            pila.push("OK RESERVADA_ESTRUCTURA -> " + token);
            return;
        }

        if (RESERVADA_DOMINIO.matcher(token).matches()) {
            pila.push("OK RESERVADA_DOMINIO -> " + token);
            return;
        }

        if (ID_PERSONA.matcher(token).matches()) {
            pila.push("OK ID_PERSONA -> " + token);
            return;
        }

        if (NIVEL.matcher(token).matches()) {
            pila.push("OK NIVEL -> " + token);
            return;
        }

        if (OPERADOR.matcher(token).matches()) {
            pila.push("OK OPERADOR -> " + token);
            return;
        }

        if (FLECHA.matcher(token).matches()) {
            pila.push("OK FLECHA -> " + token);
            return;
        }

        if (PUNTO_Y_COMA.matcher(token).matches()) {
            pila.push("OK SIMBOLO -> " + token);
            return;
        }

        if (DOS_PUNTOS.matcher(token).matches()) {
            pila.push("OK SIMBOLO -> " + token);
            return;
        }

        if (PUNTO.matcher(token).matches()) {
            pila.push("OK SIMBOLO -> " + token);
            return;
        }

        // IMPORTANTE: ID_RECURSO va después de las reservadas
        if (ID_RECURSO.matcher(token).matches()) {
            pila.push("OK ID_RECURSO -> " + token);
            return;
        }

        errores.add("ERROR línea " + linea + " -> " + token);
    }

    public Stack<String> getPila() {
        return pila;
    }

    public List<String> getErrores() {
        return errores;
    }
}
