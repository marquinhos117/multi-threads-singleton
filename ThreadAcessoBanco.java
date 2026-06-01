package com.banco;

public class ThreadAcessoBanco implements Runnable {
    
    @Override
    public void run() {
        System.out.println("Thread " + Thread.currentThread().getName() + " tentando acessar o banco...");
        
        // pega a instancia unica do singleton
        GerenciadorConexaoBanco gerenciador = GerenciadorConexaoBanco.getInstancia();
        gerenciador.conectar();
    }
}
