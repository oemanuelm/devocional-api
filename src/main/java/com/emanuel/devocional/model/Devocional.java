package com.emanuel.devocional.model;

public class Devocional {

    private String titulo;
    private String versiculooficial;
    private String mensagem;
    private String hino;
    private String referencias;

    public Devocional(String titulo, String versiculooficial, String mensagem, String hino, String referencias) {
        this.titulo = titulo;
        this.mensagem = mensagem;
        this.versiculooficial = versiculooficial;
        this.hino = hino;
        this.referencias = referencias;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getVersiculooficial() {
        return versiculooficial;
    }

    public String getMensagem() {
        return mensagem;
    }

    public String getHino() {
        return hino;
    }

    public String getReferencias() {
        return referencias;
    }

}
