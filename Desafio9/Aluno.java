package Desafio9;

public class Aluno {
    //  Atributos privados //
    private String matricula;
    private String nome;
    private String curso;
    private int idade;

    //  Construtor padrão //
    public Aluno() {
        this.matricula = "Não informada";
        this.nome = "Não informado";
        this.curso = "Não informado";
        this.idade = 0;
    }
    //  Construtor parametrizado //
    public Aluno(String matricula, String nome, String curso, int idade) {
        this.matricula = matricula;
        this.nome = nome;
        this.curso = curso;
        setIdade(idade); 
    }
    //  Getters //
    public String getMatricula() {
        return matricula;
    }
    public String getNome() {
        return nome;
    }
    public String getCurso() {
        return curso;
    }
    public int getIdade() {
        return idade;
    }
    //  Setters //
    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setCurso(String curso) {
        this.curso = curso;
    }
    public void setIdade(int idade) {
        if (idade >= 16) {
            this.idade = idade;
        } else {
            System.out.println("Erro: idade mínima permitida é 16 anos.");
        }
    }
    //  Meus dados aqui //
    public void exibirDados() {
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nome: " + nome);
        System.out.println("Curso: " + curso);
        System.out.println("Idade: " + idade);
        System.out.println("----------------------------");
    }
}

    

