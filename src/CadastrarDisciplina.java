import java.util.Scanner;

public class CadastrarDisciplina {
    public static void Cadastrar() {
        
        Scanner sc = new Scanner(System.in);
        Disciplina disciplina = new Disciplina();
        Gravadores gravar = new Gravadores();
        GeradoresDeId gerar = new GeradoresDeId();

        System.out.println("Escreva o nome da Disciplina: ");
        disciplina.setNome(sc.nextLine());
        disciplina.setGeradorId(gerar.GerarIdDisciplina());
        gravar.gravarDisciplina(disciplina);

    }
}
