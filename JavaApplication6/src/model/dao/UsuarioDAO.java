package model.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.sql.*;
import java.util.*;
import model.Usuario;

public class UsuarioDAO {

    private Connection con;

    public UsuarioDAO() throws SQLException {

        con = ConexaoDB.getConnection();

    }

    // CADASTRAR

    public boolean cadastrar(Usuario usuario) {

        try {

            String sql = "INSERT INTO usuarios(nome,senha,melhor_score) VALUES(?,?,?)";

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, usuario.getNome());
            pst.setString(2, usuario.getSenha());
            pst.setInt(3, usuario.getMelhorScore());

            pst.executeUpdate();

            return true;

        } catch (SQLException e) {

            e.printStackTrace();

            return false;

        }

    }

    // LOGIN

    public Usuario login(String nome, String senha) {

        try {

            String sql = "SELECT * FROM usuarios WHERE nome=? AND senha=?";

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, nome);

            pst.setString(2, senha);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                Usuario usuario = new Usuario();

                usuario.setId(rs.getInt("id"));
                usuario.setNome(rs.getString("nome"));
                usuario.setSenha(rs.getString("senha"));
                usuario.setMelhorScore(rs.getInt("melhor_score"));

                return usuario;

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return null;

    }

    // BUSCAR USUARIO

    public Usuario buscarUsuario(String nome) {

        try {

            String sql = "SELECT * FROM usuarios WHERE nome=?";

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, nome);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                Usuario usuario = new Usuario();

                usuario.setId(rs.getInt("id"));
                usuario.setNome(rs.getString("nome"));
                usuario.setSenha(rs.getString("senha"));
                usuario.setMelhorScore(rs.getInt("melhor_score"));

                return usuario;

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return null;

    }

    // ATUALIZAR SCORE

    public void atualizarScore(int id, int score) {

        try {

            String sql = "UPDATE usuarios SET melhor_score=? WHERE id=?";

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setInt(1, score);

            pst.setInt(2, id);

            pst.executeUpdate();

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }

    // ULTIMOS JOGADORES

    public ArrayList<Usuario> ultimosJogadores() {

        ArrayList<Usuario> lista = new ArrayList<>();

        try {

            String sql =
            "SELECT * FROM usuarios ORDER BY id DESC LIMIT 3";

            PreparedStatement pst = con.prepareStatement(sql);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                Usuario usuario = new Usuario();

                usuario.setId(rs.getInt("id"));
                usuario.setNome(rs.getString("nome"));
                usuario.setSenha(rs.getString("senha"));
                usuario.setMelhorScore(rs.getInt("melhor_score"));

                lista.add(usuario);

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return lista;

    }
public List<Usuario> buscarTop3Jogadores() {

    List<Usuario> jogadores = new ArrayList<>();

    String sql =
        "SELECT id, nome, senha, melhor_score "
        + "FROM usuarios "
        + "ORDER BY melhor_score DESC "
        + "LIMIT 3";

    try {

        PreparedStatement pst =
                con.prepareStatement(sql);

        ResultSet rs =
                pst.executeQuery();

        while (rs.next()) {

            Usuario usuario =
                    new Usuario(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("senha"),
                        rs.getInt("melhor_score")
                    );

            jogadores.add(usuario);

        }

    } catch (SQLException e) {

        e.printStackTrace();

    }

    return jogadores;

}
}