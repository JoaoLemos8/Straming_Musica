package br.com.streaming.util;

public class Validador {

    private Validador() {
    }

    public static boolean textoValido(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }

    public static boolean emailValido(String email) {
        return textoValido(email) && email.contains("@");
    }
}
