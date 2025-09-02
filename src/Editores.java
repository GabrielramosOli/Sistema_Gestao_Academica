import java.util.Scanner;

public class Editores {
    public static void EditarAluno() {

        Scanner sc = new Scanner(System.in);
        Aluno aluno = new Aluno();
        GeradoresDeId gerar = new GeradoresDeId();
        Gravadores gravar = new Gravadores();
        BuscadorPorId buscar = new BuscadorPorId();
        buscar.buscarAlunoID();

        int opcao;

        do {
            System.out.println("\n=== O que você deseja alterar? ===");
            System.out.println("1 - Nome");
            System.out.println("2 - Email");
            System.out.println("3 - Curso");
            System.out.println("0 - Sair da edição");

            System.out.print("Escolha uma opção: ");
            opcao = Integer.parseInt(sc.nextLine());

            switch (opcao) {
                case 1:
                    System.out.println("Escreva o novo nome do aluno:");
                    aluno.setNome(sc.nextLine());
                    gravar.gravarAluno(aluno);
                    break;

                case 2:
                    System.out.println("Escreva o novo email do aluno:");
                    aluno.setEmail(sc.nextLine());
                    gravar.gravarAluno(aluno);
                    break;

                case 3:
                    System.out.println("Escreva o novo curso do aluno:");
                    aluno.setCurso(sc.nextLine());
                    String IdGerado = gerar.GerarIdAluno(aluno.getCurso());
                    aluno.setMatricula(IdGerado);
                    gravar.gravarAluno(aluno);
                    break;

                case 0:
                    System.out.println("Saindo da edição...");
                    break;

                default:
                    System.out.println("Opção inválida. Tente novamente.");
                    break;
            }

        } while (opcao != 0);
        
    }
}
