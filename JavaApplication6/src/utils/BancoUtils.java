package Utils;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;
import model.dao.ConexaoDB;

public class BancoUtils {

    public static void criarTabelas() {

        try {

            Connection con = ConexaoDB.getConnection();

            Statement st = con.createStatement();

            String usuarios =
                    "CREATE TABLE IF NOT EXISTS usuarios ("
                    + "id INT AUTO_INCREMENT PRIMARY KEY,"
                    + "nome VARCHAR(50) UNIQUE NOT NULL,"
                    + "senha CHAR(4) NOT NULL,"
                    + "melhor_score INT DEFAULT 0"
                    + ");";

            String partidas =
                    "CREATE TABLE IF NOT EXISTS partidas ("
                    + "id INT AUTO_INCREMENT PRIMARY KEY,"
                    + "usuario_id INT NOT NULL,"
                    + "score INT NOT NULL,"
                    + "data_partida TIMESTAMP DEFAULT CURRENT_TIMESTAMP,"
                    + "FOREIGN KEY(usuario_id)"
                    + " REFERENCES usuarios(id)"
                    + " ON DELETE CASCADE"
                    + ");";

            st.execute(usuarios);

            st.execute(partidas);

            st.close();

            con.close();

            System.out.println("Banco inicializado com sucesso.");

        } catch (SQLException e) {

            System.out.println("Erro ao criar tabelas.");

            e.printStackTrace();

        }

    }

}