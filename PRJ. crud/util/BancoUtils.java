package util;

import java.sql.Connection;
import java.sql.Statement;

public class BancoUtils {

    public static void criarTabela(){

        String sql =

        "CREATE TABLE IF NOT EXISTS carros_tokyo ("+
        "id INT PRIMARY KEY,"+
        "modelo VARCHAR(100),"+
        "piloto VARCHAR(100),"+
        "ano INT,"+
        "cavalos INT,"+
        "motor VARCHAR(100),"+
        "cor VARCHAR(50))";

        try{

            Connection con =
                    ConexaoBD.conectar();

            Statement st =
                    con.createStatement();

            st.execute(sql);

            System.out.println(
                    "Tabela verificada!"
            );

        }catch(Exception e){

            System.out.println(
                    "Erro criando tabela "
                    + e.getMessage()
            );
        }
    }
}