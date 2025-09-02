import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Gravadores {
     
    public static void gravarDisciplina(Disciplina disciplina) {
        try (BufferedWriter escritor = new BufferedWriter(new FileWriter("Disciplinas.txt", true))){
            escritor.write(disciplina.toString());
            escritor.close();
        } catch (IOException e) {
            System.out.println("Erro ao gravar disciplina no arquivo.");
            e.printStackTrace();
        }
    }

    public static void gravarAluno(Aluno aluno) {
        try (BufferedWriter escritor = new BufferedWriter(new FileWriter("Alunos.txt", true))){
            Atualizadores atualizar = new Atualizadores();
            Leitores lerarquivo = new Leitores();       
        ArrayList<Aluno> alunos = lerarquivo.lerAlunos();
            escritor.write(aluno.toString());
            escritor.newLine();
            atualizar.atualizarAlunos(alunos);
            escritor.close();
        } catch (IOException e) {
            System.out.println("Erro ao gravar aluno no arquivo.");
            e.printStackTrace();
        }
    }

    
}

