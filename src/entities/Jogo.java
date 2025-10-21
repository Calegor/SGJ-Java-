package entities;

public class Jogo extends Conteudo {
    public String plataforma;
    private double mediaAvaliacoes = getMediaAvaliacoes();


    public double getMediaAvaliacoes(){
        if(avaliacoes.isEmpty()) return 0;
        int soma = 0;
        for(var avaliacao : avaliacoes){
            soma += avaliacao.getNota();
        }

        return (double) soma / avaliacoes.size();
    }

    public void recalcularMediaAvaliacoes(){
        mediaAvaliacoes = getMediaAvaliacoes();
    }


    @Override
    public String toString() {
        return "Jogo{" +
                "plataforma='" + plataforma + '\'' +
                ", nome='" + nome + '\'' +
                ", dataLancamento=" + dataLancamento +
                ", nota" + getMediaAvaliacoes() +
                '}';
    }
}