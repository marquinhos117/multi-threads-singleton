package com.banco;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Teste de Singleton com Multiplas Threads ---");

        // criando 5 threads para acessar o banco simultaneamente
        for (int i = 1; i <= 5; i++) {
            Thread thread = new Thread(new ThreadAcessoBanco(), "T" + i);
            thread.start();
        }
    }
}
