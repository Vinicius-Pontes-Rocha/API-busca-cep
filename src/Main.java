

public class Main {
    public static void main(String[] args) {

        BuscaCep buscacep = new BuscaCep();
        Endereço novoEndereço = buscacep.buscaEndereço("11700650");
        System.out.println(novoEndereço);





    }
}