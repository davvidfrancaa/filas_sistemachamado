public class Main {

    public static void main(String[] args) {

        SistemaDeChamado sistema = new SistemaDeChamado();

        sistema.adicionar(new Chamado(1, "Troca de mouse"));
        sistema.adicionar(new Chamado(5, "Servidor caiu"));
        sistema.adicionar(new Chamado(3, "Problema na impressora"));
        sistema.adicionar(new Chamado(5, "Banco indisponível"));

        System.out.println("Próximo: "
                + sistema.consultarOProximo());

        while (sistema.tamanho() > 0) {
            System.out.println("Atendendo: "
                    + sistema.proximo());
        }
    }
}