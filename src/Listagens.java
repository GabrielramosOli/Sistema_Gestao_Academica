import java.util.ArrayList;

public class Listagens {

    public static void listarAlunos() {
        Leitores lerarquivo = new Leitores();       
        ArrayList<Aluno> alunos = lerarquivo.lerAlunos();

        System.out.println("\n==== ALUNOS LIDOS ====");
        for (Aluno a : alunos) {
            System.out.println("Nome: " + a.getNome());
            System.out.println("Email: " + a.getEmail());
            System.out.println("Curso: " + a.getCurso());
            System.out.println("Matrícula: " + a.getMatricula());
            System.out.println("======================");
        }
    }

    public static void listarDisciplinas() {
        Leitores lerarquivo = new Leitores();
        ArrayList<Disciplina> disciplinas = lerarquivo.lerDisciplinas();

        System.out.println("\n==== DISCIPLINAS LIDAS ====");
        for (Disciplina d : disciplinas) {
            System.out.println("ID: " + d.getIdDisciplina());
            System.out.println("Nome: " + d.getNome());
            System.out.println("===========================");
        }
    }
}

