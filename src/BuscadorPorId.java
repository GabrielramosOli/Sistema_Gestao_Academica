import java.util.ArrayList;
import java.util.Scanner;

public class BuscadorPorId {

    public void buscarAlunoID() {

        Scanner sc = new Scanner(System.in);
        Leitores leitor = new Leitores();
        ArrayList<Aluno> alunos = leitor.lerAlunos();

        String escolha;
        System.out.println("Escreva qual a matrícula do aluno que deseja ser buscado: ");
        escolha = sc.nextLine().trim();

        for (Aluno aluno : alunos) {
            
            if (escolha.equalsIgnoreCase(aluno.getMatricula())) {
                System.out.println("ALUNO ENCONTRADO!");
                System.out.println("------------------");
                System.out.println("Nome: " + aluno.getNome());
                System.out.println("Email: " + aluno.getEmail());
                System.out.println("Curso: " + aluno.getCurso());
                System.out.println("Matrícula: " + aluno.getMatricula());
                System.out.println("------------------");
            }        
            
        }

    }

    public Aluno buscarAlunoExcluido(String matricula, ArrayList<Aluno> alunos) {

        try {
            for (Aluno aluno : alunos) {
                if (matricula.equals(aluno.getMatricula())) {
                    return aluno;
                }
            }
        } catch (Exception e) {
            System.out.println("ALUNO NÃO EXISTE NO SISTEMA!");
        }

        return null;
    }

    public String buscarDisciplinaID(String curso) {
        Leitores leitor = new Leitores();
        ArrayList<Disciplina> disciplinas = leitor.lerDisciplinas();

        try {
            for (Disciplina disciplina : disciplinas) {
                if (curso.equalsIgnoreCase(disciplina.getNome())) {
                    return disciplina.getIdDisciplina();
                }
            }
        } catch (Exception e) {
            System.out.println("A DISCIPLINA NÃO EXISTE NO SISTEMA!");
        }
        return null;
    }
}
