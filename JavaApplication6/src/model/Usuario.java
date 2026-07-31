package model;

public class Usuario {

    private int id;
    private String nome;
    private String senha;
    private int melhorScore;

    public Usuario() {

    }

    public Usuario(int id, String nome, String senha, int melhorScore) {
        this.id = id;
        this.nome = nome;
        this.senha = senha;
        this.melhorScore = melhorScore;
    }

    public Usuario(String nome, String senha) {
        this.nome = nome;
        this.senha = senha;
    }

    public Usuario(String nome, String senha, int melhorScore) {
        this.nome = nome;
        this.senha = senha;
        this.melhorScore = melhorScore;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMelhorScore() {
        return melhorScore;
    }

    public void setMelhorScore(int melhorScore) {
        this.melhorScore = melhorScore;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

}