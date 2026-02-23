import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<Pessoa> cadastroDeUsuarios = new HashSet<>();

        Menu menu = new Menu();
        menu.exibir(cadastroDeUsuarios);

        System.out.println("\n --- Lista Final de Usuaurios Cadastrados --- ");
        for (Pessoa p : cadastroDeUsuarios) {
            System.out.println(p);
        }
        System.out.println("\n ----------------------------------- ");
        explicarResultado();
    }
    public static void explicarResultado() {

        System.out.println("\n=== EXPLICAÇÃO DO RESULTADO  ===");
        System.out.println("O sistema barrou a entrada de nomes e idades repetidos porque:");
        System.out.println("1. Utilizamos a coleção 'HashSet', que por padrão não permite elementos duplicados.");
        System.out.println("2. Sobrescrevemos o método 'hashCode()': Isso permitiu ao Java gerar um código único baseado no NOME + IDADE.");
        System.out.println("3. Sobrescrevemos o método 'equals()': Quando dois códigos (hash) coincidem, o Java usa este método para confirmar se o conteúdo é idêntico.");
        System.out.println("Resultado: Mesmo criando novos objetos com 'new Pessoa()', o HashSet entende que, logicamente, eles representam a mesma pessoa e ignora a segunda tentativa de inserção.");

    }
}
