package model;

public class Carro {

    private int id;
    private String modelo;
    private String piloto;
    private int ano;
    private int cavalos;
    private String motor;
    private String cor;

    public Carro() {

    }

    public Carro(int id, String modelo, String piloto, int ano,
                 int cavalos, String motor, String cor) {

        this.id = id;
        this.modelo = modelo;
        this.piloto = piloto;
        this.ano = ano;
        this.cavalos = cavalos;
        this.motor = motor;
        this.cor = cor;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getPiloto() {
        return piloto;
    }

    public void setPiloto(String piloto) {
        this.piloto = piloto;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public int getCavalos() {
        return cavalos;
    }

    public void setCavalos(int cavalos) {
        this.cavalos = cavalos;
    }
    
    public String getMotor() {
        return motor;
    }

    public void setMotor(String motor) {
        this.motor = motor;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    @Override
    public String toString() {

        return 
        "============================\n" +
        "ID: " + id +
        "\nModelo: " + modelo +
        "\nPiloto: " + piloto +
        "\nAno: " + ano +
        "\nMotor: " + motor +
        "\nPotência: " + cavalos + " CV" +
        "\nCor: " + cor +
        "\n============================";
    }
}