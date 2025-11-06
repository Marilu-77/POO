import java.util.ArrayList;

public class AgendaV2 {
    private ArrayList<Contato> contatos = new ArrayList<>();

    public void armazenarContato(Contato contato){
        this.contatos.add(contato);

    }

    public void removerContato(Contato contato){
        this.contatos.remove(contato);
    }

    public int encontrarContato(String nome){
        for (int i= 0; i< contatos.size(); i++){
            if (contatos.get(i).get_nome().equals(nome)){
                return i;
            }
        }return -1;
    }

    public void imprimirContatos(){
        System.out.println("======FIM======");
    }

    public void imprimirContatos(int posicao){
        this.contatos.get(posicao).imprimeInformacoes();
    }

    System.out.println("Criar agenda e armazenar, remover, encontrar e imprimir contatos.");
    Contato p1 = new Contato("Maria", "Maria@email.com", "69 987766-4321");
    Contato p2 = new Contato("Luiza", "Luiza@email.com", "69 987654-1234");

}