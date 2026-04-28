package org.example;

public class Chamado implements Comparable<Chamado>{

    public String descricao;
    public int prioridade;

    public Chamado(String descricao, int prioridade){
        this.descricao = descricao;
        this.prioridade = prioridade;
    }

    @Override
    public int compareTo(Chamado outro) {
        //garante que a maior prioridade venha primeiro
        return outro.prioridade - this.prioridade;
    }
}
