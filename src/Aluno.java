public class Aluno {
    public String nome;
    public String email;
    public String matricula;
    public String curso;

    
    public void aluno(String nome, String email, String curso, String matricula){
        this.nome = nome;
        this.email = email;
        this.matricula = matricula;
        this.curso = curso;
    }

    public void aluno() {}
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getMatricula() {
        return matricula;
    }
    
    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
    
    public String getCurso() {
        return curso;
    }
    
    public void setCurso(String curso) {
        this.curso = curso;
    }

    @Override
    public String toString() {
        return nome + ";" + email + ";" + matricula + ";" + curso + ";";
    }

}
