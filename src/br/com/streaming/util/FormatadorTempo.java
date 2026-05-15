package br.com.streaming.util;

public class FormatadorTempo {

    private FormatadorTempo() {
    }

    public static String formatar(int segundos) {
        int minutos = segundos / 60;
        int segundosRestantes = segundos % 60;
        return String.format("%d:%02d", minutos, segundosRestantes);
    }
}
