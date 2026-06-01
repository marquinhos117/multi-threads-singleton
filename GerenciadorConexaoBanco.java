package com.banco;

public class GerenciadorConexaoBanco {
    private static GerenciadorConexaoBanco instancia;
    private String urlBanco;

    private GerenciadorConexaoBanco() {
        System.out.println("inicializando a conexao com o banco...");
        this.urlBanco = "jdbc:mysql://localhost:3306/meubanco";
        try {
            // simulando tempo de conexao
            Thread.sleep(200);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // synchronized para garantir que apenas uma thread crie a instancia
    public static synchronized GerenciadorConexaoBanco getInstancia() {
        if (instancia == null) {
            instancia = new GerenciadorConexaoBanco();
        }
        return instancia;
    }

    public void conectar() {
        System.out.println("conectado ao banco com a instancia: " + this.hashCode());
    }
}
