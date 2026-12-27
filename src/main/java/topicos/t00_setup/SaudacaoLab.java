package topicos.t00_setup;

public final class SaudacaoLab {

    private SaudacaoLab() {
        // Classe utilitária — não deve ser instanciada
    }

    public static String mensagem(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome não pode ser nulo ou vazio.");
        }
        return "Lab ativo para " + nome.trim() + "!";
    }
}