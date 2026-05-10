package com.mutex.demo;

import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final int NUM_THREADS = 20;
    private static final int INCREMENTS_PER_THREAD = 10000;
    private static final int EXPECTED_TOTAL = NUM_THREADS * INCREMENTS_PER_THREAD;

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Demonstração de Mutex em Java ===");
        System.out.println("Threads: " + NUM_THREADS);
        System.out.println("Incrementos por thread: " + INCREMENTS_PER_THREAD);
        System.out.println("Total esperado: " + EXPECTED_TOTAL);
        System.out.println("-------------------------------------");

        // 1. Teste sem Mutex (Condição de Corrida)
        runUnsafeTest();

        System.out.println("-------------------------------------");

        // 2. Teste com Mutex (Seguro)
        runSafeTest();
        
        System.out.println("-------------------------------------");
        System.out.println("=== Por que o resultado correto é " + EXPECTED_TOTAL + "? ===");
        System.out.println();
        System.out.println("Este programa usa " + NUM_THREADS + " threads, cada uma realizando");
        System.out.println(INCREMENTS_PER_THREAD + " incrementos no contador.");
        System.out.println();
        System.out.println("Matematicamente: " + NUM_THREADS + " threads x " + INCREMENTS_PER_THREAD + " incrementos = " + EXPECTED_TOTAL + " incrementos no total.");
        System.out.println();
        System.out.println("Cada incremento (count++) parece simples, mas na verdade é");
        System.out.println("composto por 3 operações na memória:");
        System.out.println("  1. LER   - a thread lê o valor atual de 'count'");
        System.out.println("  2. SOMAR - a thread calcula count + 1 localmente");
        System.out.println("  3. GRAVAR - a thread salva o novo valor em 'count'");
        System.out.println();
        System.out.println("Sem Mutex: duas threads podem ler o mesmo valor ao mesmo");
        System.out.println("tempo (ex: ambas leem count=5), ambas calculam 6 e gravam 6,");
        System.out.println("quando o correto seria 7. Um incremento é perdido.");
        System.out.println("Isso é chamado de Condição de Corrida (Race Condition).");
        System.out.println();
        System.out.println("Com Mutex: o ReentrantLock garante que apenas UMA thread");
        System.out.println("execute as 3 etapas por vez. As demais ficam bloqueadas");
        System.out.println("até o lock ser liberado, garantindo os " + EXPECTED_TOTAL + " incrementos.");
        System.out.println("-------------------------------------");
        System.out.println("Fim da demonstração.");
    }

    private static void runUnsafeTest() throws InterruptedException {
        System.out.println("Executando teste SEM Mutex (UnsafeCounter)...");
        UnsafeCounter counter = new UnsafeCounter();
        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < NUM_THREADS; i++) {
            Thread t = new Thread(() -> {
                for (int j = 0; j < INCREMENTS_PER_THREAD; j++) {
                    counter.increment();
                }
            });
            threads.add(t);
            t.start();
        }

        for (Thread t : threads) {
            t.join();
        }

        int finalCount = counter.getCount();
        System.out.println("Resultado Final (Unsafe): " + finalCount);
        if (finalCount != EXPECTED_TOTAL) {
            System.out.println("ALERTA: Condição de corrida detectada! Faltaram " + (EXPECTED_TOTAL - finalCount) + " incrementos.");
        } else {
            System.out.println("Sorte: Nenhum erro detectado desta vez (mas o código continua inseguro).");
        }
    }

    private static void runSafeTest() throws InterruptedException {
        System.out.println("Executando teste COM Mutex (SafeCounter)...");
        SafeCounter counter = new SafeCounter();
        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < NUM_THREADS; i++) {
            Thread t = new Thread(() -> {
                for (int j = 0; j < INCREMENTS_PER_THREAD; j++) {
                    counter.increment();
                }
            });
            threads.add(t);
            t.start();
        }

        for (Thread t : threads) {
            t.join();
        }

        int finalCount = counter.getCount();
        System.out.println("Resultado Final (Safe): " + finalCount);
        if (finalCount == EXPECTED_TOTAL) {
            System.out.println("SUCESSO: Mutex garantiu a integridade dos dados!");
        } else {
            System.out.println("ERRO: Algo deu errado na implementação do Mutex.");
        }
    }
}
