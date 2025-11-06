package ATIVIDADE;

import java.util.Scanner;

//Cadastrando canais //Fazer override depois
Canal canal1 = new Canal("Globo", 1);
Canal canal2 = new Canal("SBT", 2);
Canal canal3 = new Canal("Record", 7);
Canal canal4 = new Canal("RedeTV", 4);
Canal canal5 = new Canal("Futura", 11);
Canal canal6 = new Canal("Band", 6);

ArrayList<Canal> canais = new ArrayList<>();
canais.add(canal1);
canais.add(canal2);
canais.add(canal3);
canais.add(canal4);
canais.add(canal5);
canais.add(canal6);

Televisao tv1 = new Televisao(1, canais);
tv1.exibeInformacoes();
tv1.LigaDesliga();
tv1.exibeInformacoes();

tv1.aumentarVolume();
tv1.desceCanal();
tv1.exibeInformacoes();

tv1.aumentarVolume();
tv1.exibeInformacoes();
tv1.aumentarVolume();
tv1.LigaDesliga();
tv1.aumentarVolume();

public class controleRemoto {
    private int tv;

    public controleRemoto(int tv) {
        this.tv = tv;
    }

    public int iscontroleRemoto() {
        return tv;
    }

    public void setTv(int tv) {
        this.tv = tv;
    }
}
