# Demonstração de Mutex em Java

Este projeto é um exemplo prático de como utilizar um **Mutex** (Mutual Exclusion) para evitar **Condições de Corrida** (Race Conditions) em ambientes com múltiplas threads.

## O Problema: Condição de Corrida
Uma condição de corrida ocorre quando várias threads tentam acessar e modificar um recurso compartilhado (como uma variável) simultaneamente. Como a operação de incremento (`count++`) não é atômica (ela envolve ler o valor, somar 1 e escrever de volta), duas threads podem ler o mesmo valor inicial e acabar "sobrescrevendo" o trabalho uma da outra.

## A Solução: Mutex
Um Mutex atua como uma chave. Apenas a thread que possui a chave pode entrar na seção crítica (o código que modifica o recurso). Outras threads devem esperar até que a chave seja devolvida. Em Java, utilizamos a classe `ReentrantLock` para implementar esse comportamento.

## Como Compilar e Rodar

### Pré-requisitos
- JDK (Java Development Kit) instalado (versão 8 ou superior).
- Terminal ou Prompt de Comando.

### Passo 1: Compilação
Abra o terminal na pasta raiz do projeto e execute:

```powershell
javac -d bin src/com/mutex/demo/*.java
```
*Isso criará uma pasta `bin` com os arquivos compilados.*

### Passo 2: Execução
Execute o programa principal:

```powershell
java -cp bin com.mutex.demo.Main
```

## Estrutura do Projeto
- `src/com/mutex/demo/UnsafeCounter.java`: Implementação insegura (sem trava).
- `src/com/mutex/demo/SafeCounter.java`: Implementação segura (com `ReentrantLock`).
- `src/com/mutex/demo/Main.java`: Runner que executa e compara os dois cenários.
