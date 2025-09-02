import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Atualizadores {

    public static void atualizarAlunos(ArrayList<Aluno> alunos) {
        try {
            FileWriter escritor = new FileWriter("Alunos.txt");

            for (Aluno a : alunos) {
                escritor.write(a.getNome() + ";" +
                        a.getEmail() + ";" +
                        a.getCurso() + ";" +
                        a.getMatricula() + "\n");
            }

            escritor.close();
            System.out.println("Arquivo de alunos atualizado com sucesso.");
        } catch (IOException e) {
            System.out.println("Erro ao atualizar o arquivo de alunos: " + e.getMessage());
        }
    }

    public static void atualizarDisciplinas(ArrayList<Disciplina> disciplinas) {
        try {
            FileWriter escritor = new FileWriter("Disciplinas.txt");

            for (Disciplina d : disciplinas) {
                escritor.write(d.getIdDisciplina() + ";" + d.getNome() + "\n");
            }

            escritor.close();
            System.out.println("Arquivo de disciplinas atualizado com sucesso.");
        } catch (IOException e) {
            System.out.println("Erro ao atualizar o arquivo de disciplinas: " + e.getMessage());
        }
    }
}

