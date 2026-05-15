package br.com.streaming.modelo;

import br.com.streaming.servico.Reproduzivel;

public abstract class ItemReproducao implements Reproduzivel {

    protected String nome;

    protected ItemReproducao(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}
