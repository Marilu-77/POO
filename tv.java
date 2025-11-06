package ATIVIDADE;

import java.util.ArrayList;
import java.util.Scanner;

public class tv {
    private int id;
    private int numeroCanal;
    private int Canal_atual;
    private int volume;
    private ArrayList<Canal> canais = new ArrayList<>();
    private boolean ligada;
    private boolean desligada;

    public tv(int id, ArrayList<Canal> canais) {
        this.id = id;
        this.volume = 99;
        this.canais = canais;
        this.Canal_atual = canais.getFirst();
    }

    public int getNumeroCanal() {
        return numeroCanal;
    }
    
    public void setNumeroCanal(int numeroCanal) {
        this.numeroCanal = numeroCanal;
    }
    
    public int getTrocarCanal() {
        return Canal_atual;
    }
    
    public void setTrocarCanal(int trocarCanal) {
        this.Canal_atual = trocarCanal;
    }

    public int getVolume() {
        return volume;
    }
    public void setVolume(int volume) {
        this.volume = volume;
    }

    public boolean isLigada() { //tem quase a mesma funcao de get, so modifica o texto para fazer sentido
        return this.ligada;
    }

    public void LigaDesliga() {
        this.ligada = !this.ligada;
        if (isLigada()){
            System.out.println("A televisão foi Ligada!");
        }else{
            System.out.println("A televisão foi desligada!");
            
        }
    }

    public void mensagemTVDesligada(){
        System.out.println("A TV desligada, ligue-a primeiro.");
    }
}