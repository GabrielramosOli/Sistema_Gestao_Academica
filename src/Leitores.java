import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Leitores {

     public static int lerLinhas(String Disciplinas) {
        int linhas = 0;
        try (BufferedReader leitor = new BufferedReader(new FileReader("Disciplinas.txt"))) {
            while (leitor.readLine() != null) {
                linhas++;
            }
        } catch (IOException e) {
            System.out.println("Arquivo não existe.");
            return 0;
        }
        return linhas;
    }

    public ArrayList<Aluno> lerAlunos() {

        ArrayList<Aluno> alunos = new ArrayList<>();

        try {

            BufferedReader leitor = new BufferedReader(new FileReader("Alunos.txt"));
            String linha;
            
            while ((linha = leitor.readLine()) != null) {
                String[] partes = linha.split(";");
                Aluno aluno = new Aluno();
                aluno.setNome(partes[0]);
                aluno.setEmail(partes[1]);
                aluno.setMatricula(partes[2]);
                aluno.setCurso(partes[3]);

                alunos.add(aluno);
    
            }
        
        } catch (Exception e) {
            System.out.println("Erro ao ler o arquivo.");
        }

        return alunos;

    }

    public ArrayList<Disciplina> lerDisciplinas() {
        ArrayList<Disciplina> disciplinas = new ArrayList<>();

        try (BufferedReader leitor = new BufferedReader(new FileReader("Disciplinas.txt"))) {
            String linha;

            while ((linha = leitor.readLine()) != null) {
                String[] partes = linha.split(";");
                if (partes.length == 2) {
                    Disciplina disciplina = new Disciplina();
                    disciplina.setGeradorId(partes[0]);
                    disciplina.setNome(partes[1]);
                    disciplinas.add(disciplina);
                }
            }

        } catch (Exception e) {
            System.out.println("Erro ao ler o arquivo de disciplinas: " + e.getMessage());
        }

        return disciplinas;
    }

    
}
