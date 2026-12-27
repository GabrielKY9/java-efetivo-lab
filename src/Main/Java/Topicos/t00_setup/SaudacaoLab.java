package Topicos.t00_setup;

public final class SaudacaoLab {

    private SaudacaoLab() {
        // Classe Utilitária - não deve ser instanciada
    }

    public static String mensagem(String nome) throws IllegalAccessException {
        if (nome == null || nome.isBlank()) {
            throw new IllegalAccessException("O nome não pode ser nulo ou vazio.");
        }
        return "Lab ativo para " + nome.trim() + "!";
    }
}
