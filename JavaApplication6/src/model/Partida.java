package model;

import java.sql.Timestamp;

public class Partida {

    private int id;
    private int usuarioId;
    private int score;
    private Timestamp dataPartida;

    public Partida() {

    }

    public Partida(int usuarioId, int score) {
        this.usuarioId = usuarioId;
        this.score = score;
    }

    public Partida(int id, int usuarioId, int score, Timestamp dataPartida) {
        this.id = id;
        this.usuarioId = usuarioId;
        this.score = score;
        this.dataPartida = dataPartida;
    }

    public int getId() {
        return id;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public int getScore() {
        return score;
    }

    public Timestamp getDataPartida() {
        return dataPartida;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void setDataPartida(Timestamp dataPartida) {
        this.dataPartida = dataPartida;
    }

}