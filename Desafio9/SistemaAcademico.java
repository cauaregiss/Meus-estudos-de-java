package Desafio9;

public class SistemaAcademico {
    public static void main(String[] args) {
        // aluno criado com costrudor padrão //
        Aluno aluno1 = new Aluno();
        aluno1.setMatricula("A001");
        aluno1.setNome("Carlos silva");
        aluno1.setCurso("Sistema de Informação");
        aluno1.setIdade(15); // Testando idade inválida //
        aluno1.setIdade(18); // Testando idade válida //
        // Aluno criado com construtor parametrizado //
        Aluno aluno2 = new Aluno("A002", "Mariana Souza", "Análise e Desenvolvimento de Sistemas", 20);
        // Exibindo dados dos alunos //
        aluno1.exibirDados();
        aluno2.exibirDados();
    }
}
