import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int escolha;
        MenuClasse menu = new MenuClasse();
        
        do {
            System.out.println("========================================");
            System.out.println("         SISTEMA DE CLIENTES");
            System.out.println("========================================");
            System.out.println("Selecione uma das opções abaixo:");
            System.out.println("----------------------------------------");
            System.out.println("1. Criar novo registro de aluno");
            System.out.println("2. Listar todos os registros dos alunos");
            System.out.println("3. Buscar registro dos alunos por número da matrícula");
            System.out.println("4. Editar registro do aluno");
            System.out.println("5. Excluir registro do aluno");
            System.out.println("6. Criar novo registro de aluno");
            System.out.println("7. Listar todos os registros dos alunos");
            System.out.println("0. Sair");
            System.out.println("----------------------------------------");
            System.out.print("Digite sua opção: ");
            escolha = sc.nextInt();
            switch (escolha) {
                case 1:
                    menu.CadastrarAluno();
                    break;
                case 2:
                    menu.ListarAlunos();
                    break;
                case 3:
                    menu.BuscarAlunoId();
                    break;
                case 4:
                    menu.EditarAluno();
                    break;
                case 5:
                    menu.ExcluirAluno();
                    break;
                case 6:
                    menu.CadastrarDisciplina();
                    break;
                case 7:
                    menu.ListarDisciplinas();
                    break;
                case 0:
                    System.out.println("Programa encerrado...");
                    break;
                default:
                    System.out.println("Opção inválida, tente novamente.");
            }

        } while (escolha != 0);
        
    }
}
