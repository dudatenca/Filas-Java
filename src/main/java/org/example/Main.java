package org.example.exemplos;

import org.example.Chamado;

import java.util.PriorityQueue;

public class Main {
    public static void main(String[] args) {

        PriorityQueue<Chamado> fila = new PriorityQueue<>();

        fila.add(new Chamado("Problema no computador", 2));
        fila.add(new Chamado("Sistema caiu", 5));
        fila.add(new Chamado("Erro no login", 3));
        fila.add(new Chamado("Impressora não funciona", 1));
        fila.add(new Chamado("Internet lenta", 4));

        while (!fila.isEmpty()) {
            Chamado c = fila.poll();
            System.out.println(c.descricao + " - prioridade: " + c.prioridade);
        }
    }
}


