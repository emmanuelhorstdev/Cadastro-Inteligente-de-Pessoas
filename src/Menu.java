import java.util.Scanner;
import java.util.Set;

public class Menu {
    private Scanner scanner = new Scanner(System.in);

    public void exibir(Set<Pessoa> cadastro) {
        boolean continuar = true;

        while (continuar) {
            System.out.println("\nNovo cadastro:");
            System.out.println("\nDigite o nome da pessoa: (Ou digite 'Sair' para encerrar) ");
            String nome = scanner.next();

            if (nome.equalsIgnoreCase("Sair")) {
                continuar = false;
            } else {
                System.out.println("Digite a idade da pessoa: ");
                int idade = scanner.nextInt();

                Pessoa pessoa = new Pessoa(nome, idade);

                boolean adicionou = cadastro.add(pessoa);

                if (adicionou) {
                    System.out.println("Usuario cadastrado com sucesso!");
                } else {
                    System.out.println("\nErro: Este usuario (Mesmo nome e idade) já existe!");
                }
            }
        }
        System.out.println("\n Sistema encerrado. Total de pessoas unicas: " + cadastro.size());
    }
}
