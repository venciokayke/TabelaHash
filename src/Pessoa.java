public class Pessoa {

    String cpf;
    String nome;
    int idade;

    public Pessoa(String cpf, String nome, int idade) {
        this.cpf = cpf;
        this.nome = nome;
        this.idade = idade;
    }

    @Override
    public String toString() {
        return "CPF: " + cpf + " | Nome: " + nome + " | Idade: " + idade;
    }
}
