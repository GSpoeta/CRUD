package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBD {

    private static final String URL =
            "jdbc:mysql://localhost:3306/tokyodrift";

    private static final String USUARIO =
            "root";

    private static final String SENHA =
            "root";

    public static Connection conectar(){

        try {

            Connection conexao =
                    DriverManager.getConnection(
                            URL,
                            USUARIO,
                            SENHA
                    );

            return conexao;

        } catch(SQLException e){

            System.out.println(
                    "Erro na conexão: "
                    + e.getMessage()
            );
            return null;
        }
    }
}