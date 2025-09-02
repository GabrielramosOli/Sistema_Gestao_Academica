import java.util.Random;

public class GeradoresDeId {

    public static String GerarIdAluno(String curso) {
        BuscadorPorId buscar = new BuscadorPorId();
        Random random = new Random();

        int aleatorio = 1000 + random.nextInt(9000);
        String idcurso = buscar.buscarDisciplinaID(curso);
        String complemento = idcurso.substring(1);

        if (complemento == null || complemento.isEmpty()) {
        complemento = "XXX";
    }

        return aleatorio + complemento;
    }

    public String GerarIdDisciplina() {
        Leitores linha = new Leitores();
        int contadorIds = linha.lerLinhas("Disciplinas.txt") + 1;
        String idFormatado = "D" + String.format("%03d", contadorIds);
        return idFormatado;
    }
}
