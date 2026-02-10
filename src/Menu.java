import java.util.*;

public class Menu {
    Scanner entradaMenu = new Scanner(System.in);
    List<Integer> lista = new ArrayList<>();
    ManipuladorDeLista metodos = new ManipuladorDeLista(lista);

    public void iniciaPrograma() {
        menuUsuario();
    }

    public void menuUsuario() {
        boolean controleFluxoPrincipal = false;

        int opcao = -1;
        int adicionarOuRemover = 0;

        while (!controleFluxoPrincipal) {
            try {
                System.out.println("""
                1. Para adicionar elemento na lista (ultimo índice).
                2. Para remover a primeira ocorrencia do valor digitado.
                3. Para encontrar o maior valor na lista.
                4. Para encontrar o menor valor na lista.
                5. Para calcular a média dos valores da lista.
                6. Para visualizar a lista.
                0. Para sair do programa.
                """);
                System.out.print("Digite a opção desejada: ");
                opcao = entradaMenu.nextInt();
                entradaMenu.nextLine();
                switch (opcao) {
                    case 1:
                        System.out.print("Digite o valor que deseja adicionar: ");
                        adicionarOuRemover = entradaMenu.nextInt();
                        entradaMenu.nextLine();
                        metodos.adicionarElemento(adicionarOuRemover);
                        System.out.println("Elemento adicionado com sucesso");
                        break;
                    case 2:
                        if (metodos.verificarListaVazia()) {
                            System.out.println("A lista está vazia.");
                            break;
                        }
                        System.out.print("Digite o valor que deseja remover: ");
                        adicionarOuRemover = entradaMenu.nextInt();
                        entradaMenu.nextLine();
                        if (metodos.removerElemento(adicionarOuRemover)) {
                            System.out.printf("Primeira ocorrencia de %d removida com sucesso.%n", adicionarOuRemover);
                        } else {
                            System.out.println("Elemento não encontrado.");
                        }
                        break;
                    case 3:
                        if (!metodos.verificarListaVazia()) {
                            System.out.println("O maior elemento da lista é: " + metodos.encontrarMaior());
                        } else {
                            System.out.println("\nA lista está vazia.\n");
                        }
                        break;
                    case 4:
                        if (!metodos.verificarListaVazia()) {
                            System.out.println("O menor elemento da lista é: " + metodos.encontrarMenor());
                        } else {
                            System.out.println("\nA lista está vazia.\n");
                        }
                        break;
                    case 5:
                        System.out.println("A média dos elementos da lista é: " + metodos.calcularMedia());
                        break;
                    case 6:
                        System.out.print("Lista: ");
                        metodos.mostrarLista();
                        break;
                    case 0:
                        System.out.println("Encerrando o programa.");
                        controleFluxoPrincipal = true;
                        entradaMenu.close();
                        break;
                    default:
                        System.out.println("Escolha uma opção valida.");
                }
            } catch (InputMismatchException e) {
                System.out.println("\nErro. A entrada deve ser numérica.\n");
                opcao = -1;
                entradaMenu.nextLine();
            }
        }
    }

}
