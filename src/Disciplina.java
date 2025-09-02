public class Disciplina {

    private String id;
    private String nome;

    public void Disciplina(){}

    public void Disciplina(String nome, String idformatado){
        this.nome = nome;
        this.id = idformatado;
    }

    public void setGeradorId(String idFormatado) {
        this.id = idFormatado;
    }

    public String getIdDisciplina() {
        return id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return id + ";" + nome + "\n";
    }

}
