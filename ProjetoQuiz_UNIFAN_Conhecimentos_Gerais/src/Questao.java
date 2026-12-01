import java.util.List;

public class Questao {
    private final String enunciado;
    private final List<String> alternativas;
    private final char respostaCorreta;

    public Questao(String enunciado, List<String> alternativas, char respostaCorreta) {
        this.enunciado = enunciado;
        this.alternativas = alternativas;
        this.respostaCorreta = Character.toUpperCase(respostaCorreta);
    }

    public String getEnunciado() {
        return enunciado;
    }

    public List<String> getAlternativas() {
        return alternativas;
    }

    public boolean verificarResposta(char resposta) {
        return Character.toUpperCase(resposta) == respostaCorreta;
    }
}
