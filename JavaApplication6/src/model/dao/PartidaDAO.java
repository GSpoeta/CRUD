package model.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.Partida;

public class PartidaDAO {

    private Connection con;

    public PartidaDAO() throws SQLException {

        con = ConexaoDB.getConnection();

    }

    // SALVAR PARTIDA

    public boolean salvarPartida(Partida partida) {

        try {

            String sql = "INSERT INTO partidas(usuario_id, score) VALUES(?, ?)";

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setInt(1, partida.getUsuarioId());

            pst.setInt(2, partida.getScore());

            pst.executeUpdate();

            return true;

        } catch (SQLException e) {

            e.printStackTrace();

            return false;

        }

    }

    // HISTÓRICO DO JOGADOR

    public ArrayList<Partida> buscarHistorico(int usuarioId) {

        ArrayList<Partida> lista = new ArrayList<>();

        try {

            String sql =
                    "SELECT * FROM partidas WHERE usuario_id=? ORDER BY data_partida DESC";

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setInt(1, usuarioId);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                Partida partida = new Partida();

                partida.setId(rs.getInt("id"));
                partida.setUsuarioId(rs.getInt("usuario_id"));
                partida.setScore(rs.getInt("score"));
                partida.setDataPartida(rs.getTimestamp("data_partida"));

                lista.add(partida);

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return lista;

    }

    // ÚLTIMA PARTIDA

    public Partida ultimaPartida(int usuarioId) {

        try {

            String sql =
                    "SELECT * FROM partidas WHERE usuario_id=? ORDER BY id DESC LIMIT 1";

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setInt(1, usuarioId);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                Partida partida = new Partida();

                partida.setId(rs.getInt("id"));
                partida.setUsuarioId(rs.getInt("usuario_id"));
                partida.setScore(rs.getInt("score"));
                partida.setDataPartida(rs.getTimestamp("data_partida"));

                return partida;

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return null;

    }

    // MAIOR SCORE

    public int maiorScore(int usuarioId) {

        try {

            String sql =
                    "SELECT MAX(score) AS maior FROM partidas WHERE usuario_id=?";

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setInt(1, usuarioId);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                return rs.getInt("maior");

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return 0;

    }

}