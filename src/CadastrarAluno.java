import java.util.Scanner;

public class CadastrarAluno{
    public static void Cadastrar() {
        
        Scanner sc = new Scanner(System.in);
        Gravadores gravar = new Gravadores();
        
        GeradoresDeId gerador = new GeradoresDeId();
        Aluno aluno =  new Aluno();

        System.out.println("=== Cadastro de Aluno ===");

        System.out.println("Escreva o nome do aluno: ");
        aluno.setNome(sc.nextLine());

        System.out.println("Escreva o email do aluno: ");
        aluno.setEmail(sc.nextLine());

        System.out.println("Escreva o curso do aluno: ");
        aluno.setCurso(sc.nextLine());

        String IdGerado = gerador.GerarIdAluno(aluno.getCurso());
        aluno.setMatricula(IdGerado);

        gravar.gravarAluno(aluno);

    }
}
