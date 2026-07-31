import Utils.BancoUtils;
import view.Login;

public class Main {

    public static void main(String[] args) {

        BancoUtils.criarTabelas();

        new Login().setVisible(true);

    }

}