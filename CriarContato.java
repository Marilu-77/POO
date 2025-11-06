public class CriarContato {
    public static void main(String[] args) {
    }

    Contato contato1 = new Contato(
        _nome:"Mininu Ney",
        _email:"Ney@email.com",
        _telefone:"(11) 91234-4321"
    );

    Contato contato2 = new Contato(
        "BATIMA", 
        "bat@batmail.com", 
        "(bat)fone");

    Contato contato3 = new Contato(
        "Lambarildo", 
        "pescador_lambarildo@email.com", 
        "(69) 99876-5432");

    Contato contato4 = new Contato(
        "Felipe", 
        "felipe@email.com", 
        "11111-1111");

    contato1.imprimeInformacoes();
}

