package Atividade_ClasseAbstrata;

public abstract class Animal {

    private String nome;
    private String sexo;
    private String raca;

    public Animal(String nome, String sexo, String raca) {
        this.nome = nome;
        this.sexo = sexo;
        this.raca = raca;
    }

    public abstract void dormir();
    public abstract void caminhar();
    public abstract void correr();
    public abstract void emitirSom();


    public String getNome() {
        return nome;
    }

    public String getSexo() {
        return sexo;
    }

    public String getRaca() {
        return raca;
    }

    @Override
    public String toString() {
        return "Nome: " + nome + " | Sexo: " + sexo + " | Raça: " + raca;
    }
}
