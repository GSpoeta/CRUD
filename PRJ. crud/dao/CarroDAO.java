package dao;

import java.sql.*;
import java.util.ArrayList;
import model.Carro;
import util.ConexaoBD;

public class CarroDAO {

    // CADASTRAR
    public void inserir(
            int id,
            String modelo,
            String piloto,
            int ano,
            int cavalos,
            String motor,
            String cor){

        String sql =
        "INSERT INTO carros_tokyo(id,modelo,piloto,ano,cavalos,motor,cor) VALUES(?,?,?,?,?,?,?)";

        try{

            Connection con =
                    ConexaoBD.conectar();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setString(2, modelo);
            ps.setString(3, piloto);
            ps.setInt(4, ano);
            ps.setInt(5, cavalos);
            ps.setString(6, motor);
            ps.setString(7, cor);

            ps.executeUpdate();

            System.out.println("Carro cadastrado!");

        }catch(SQLIntegrityConstraintViolationException e){

            System.out.println("ERRO: Já existe um carro com esse ID!");

        }catch(Exception e){

            System.out.println(e);

        }

    }

    // ATUALIZAR
    public void atualizar(
            int idAtual,
            int novoId,
            String modelo,
            String piloto,
            int ano,
            int cavalos,
            String motor,
            String cor){

        String sql =
        "UPDATE carros_tokyo SET id=?, modelo=?, piloto=?, ano=?, cavalos=?, motor=?, cor=? WHERE id=?";

        try{

            Connection con =
                    ConexaoBD.conectar();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, novoId);
            ps.setString(2, modelo);
            ps.setString(3, piloto);
            ps.setInt(4, ano);
            ps.setInt(5, cavalos);
            ps.setString(6, motor);
            ps.setString(7, cor);
            ps.setInt(8, idAtual);

            int linhas = ps.executeUpdate();

            if(linhas > 0){

                System.out.println("Carro atualizado com sucesso!");

            }else{

                System.out.println("ID não encontrado!");

            }

        }catch(SQLIntegrityConstraintViolationException e){

            System.out.println("ERRO: O novo ID já está sendo utilizado!");

        }catch(Exception e){

            System.out.println(e);

        }

    }

    // REMOVER
    public void deletar(int id){

        String sql =
        "DELETE FROM carros_tokyo WHERE id=?";

        try{

            Connection con =
                    ConexaoBD.conectar();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, id);

            int linhas = ps.executeUpdate();

            if(linhas > 0){

                System.out.println("Carro removido!");

            }else{

                System.out.println("Nenhum carro encontrado com esse ID!");

            }

        }catch(Exception e){

            System.out.println(e);

        }

    }

    // LISTAR
    public ArrayList<Carro> listarTodos(){

        ArrayList<Carro> lista =
                new ArrayList<>();

        String sql =
        "SELECT * FROM carros_tokyo";

        try{

            Connection con =
                    ConexaoBD.conectar();

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery(sql);

            while(rs.next()){

                Carro c =
                        new Carro();

                c.setId(rs.getInt("id"));
                c.setModelo(rs.getString("modelo"));
                c.setPiloto(rs.getString("piloto"));
                c.setAno(rs.getInt("ano"));
                c.setCavalos(rs.getInt("cavalos"));
                c.setMotor(rs.getString("motor"));
                c.setCor(rs.getString("cor"));

                lista.add(c);

            }

        }catch(Exception e){

            System.out.println(e);

        }

        return lista;

    }

}