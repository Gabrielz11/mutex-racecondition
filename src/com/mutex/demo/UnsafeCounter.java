package com.mutex.demo;

/**
 * Esta classe demonstra um contador que NÃO é seguro para threads.
 * Várias threads tentando incrementar o valor simultaneamente causarão 
 * uma condição de corrida, resultando em um valor final incorreto.
 */
public class UnsafeCounter {
    private int count = 0;

    public void increment() {
        // Simulação de operação não atômica (leitura, modificação, escrita)
        count++;
    }

    public int getCount() {
        return count;
    }
}
