import java.util.ArrayList;
import java.util.Scanner;

public class CadastroAlunos {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Aluno> lista = new ArrayList<>();

        int opcao;
        do {
            System.out.println("\n=== SISTEMA DE CADASTRO DE ALUNOS ===");
            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Listar alunos");
            System.out.println("3 - Atualizar nota de aluno");
            System.out.println("4 - Excluir aluno");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = input.nextInt();
            input.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = input.nextLine();
                    System.out.print("Matrícula: ");
                    int matricula = input.nextInt();
                    System.out.print("Nota: ");
                    double nota = input.nextDouble();
                    lista.add(new Aluno(nome, matricula, nota));
                    System.out.println("✅ Aluno cadastrado com sucesso!");
                    break;

                case 2:
                    if (lista.isEmpty()) {
                        System.out.println("Nenhum aluno cadastrado ainda.");
                    } else {
                        System.out.println("\n=== LISTA DE ALUNOS ===");
                        for (Aluno a : lista) {
                            a.exibirInfo();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Digite a matrícula do aluno: ");
                    int matAtualizar = input.nextInt();
                    boolean achou = false;
                    for (Aluno a : lista) {
                        if (a.getMatricula() == matAtualizar) {
                            System.out.print("Nova nota: ");
                            double novaNota = input.nextDouble();
                            a.setNota(novaNota);
                            System.out.println("Nota atualizada com sucesso!");
                            achou = true;
                            break;
                        }
                    }
                    if (!achou) {
                        System.out.println("Aluno não encontrado.");
                    }
                    break;

                case 4:
                    System.out.print("Digite a matrícula do aluno a excluir: ");
                    int matExcluir = input.nextInt();
                    boolean removido = lista.removeIf(a -> a.getMatricula() == matExcluir);
                    if (removido) {
                        System.out.println("Aluno removido com sucesso!");
                    } else {
                        System.out.println("Aluno não encontrado.");
                    }
                    break;

                case 0:
                    System.out.println("Saindo... ");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        input.close();
    }
}
