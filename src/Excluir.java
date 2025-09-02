import java.util.ArrayList;
import java.util.Scanner;

public class Excluir {
    
    public void excluirAluno() {

        Scanner sc = new Scanner(System.in);
        BuscadorPorId buscar = new BuscadorPorId();
        Leitores leitor = new Leitores();
        Atualizadores atualizar = new Atualizadores();
        ArrayList<Aluno> alunos = leitor.lerAlunos();
        String escolha;

        do {
            System.out.print("Digite o ID do cliente que deseja excluir: ");
            String idExcluir = sc.nextLine();

            Aluno clienteEncontrado = buscar.buscarAlunoExcluido(idExcluir, alunos);

            System.out.print("Esse é o aluno que você deseja excluir? (S/N)");
            escolha = sc.nextLine();

            alunos.remove(clienteEncontrado);
            atualizar.atualizarAlunos(alunos);
            
        } while (escolha.equalsIgnoreCase("N"));

    }
}
