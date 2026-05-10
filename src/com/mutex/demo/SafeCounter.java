package com.mutex.demo;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Esta classe demonstra um contador seguro para threads usando um Mutex (ReentrantLock).
 * O Lock garante que apenas uma thread possa executar o método increment por vez,
 * evitando a condição de corrida.
 */
public class SafeCounter {
    private int count = 0;
    // O ReentrantLock atua como nosso Mutex
    private final Lock mutex = new ReentrantLock();

    public void increment() {
        mutex.lock(); // Bloqueia o acesso para outras threads
        try {
            count++;
        } finally {
            mutex.unlock(); // Sempre libere o lock no bloco finally
        }
    }

    public int getCount() {
        return count;
    }
}
