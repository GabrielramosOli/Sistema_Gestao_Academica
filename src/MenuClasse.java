import java.util.ArrayList;

public class MenuClasse {

    public void CadastrarAluno() {
        ArrayList<CadastrarAluno> Alunos = new ArrayList<>();
        CadastrarAluno cadastro = new CadastrarAluno();
        CadastrarAluno.Cadastrar();
        Alunos.add(cadastro);
    }

    public void CadastrarDisciplina() {
        ArrayList<CadastrarDisciplina> disciplinas = new ArrayList<>();
        CadastrarDisciplina cadastro = new CadastrarDisciplina();
        cadastro.Cadastrar();
        disciplinas.add(cadastro);        
    }

    public void ListarAlunos() {
        Listagens listarAlunos = new Listagens();
        listarAlunos.listarAlunos();
    }

    public void ListarDisciplinas() {
        Listagens listarDisciplinas = new Listagens();
        listarDisciplinas.listarDisciplinas();
    }

    public void BuscarAlunoId() {
        BuscadorPorId buscar = new BuscadorPorId();
        buscar.buscarAlunoID();
    }

    public void EditarAluno() {
        Editores editar = new Editores();
        editar.EditarAluno();
    }

    public void ExcluirAluno() {
        Excluir excluir = new Excluir();
        excluir.excluirAluno();
    }
}
