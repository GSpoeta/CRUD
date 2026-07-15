package controller;

import java.util.ArrayList;
import dao.CarroDAO;
import model.Carro;

public class CarroController {

    private CarroDAO dao;

    public CarroController() {

        dao = new CarroDAO();

    }


    public void cadastrarCarro(
            int id,
            String modelo,
            String piloto,
            int ano,
            int cavalos,
            String motor,
            String cor) {

        dao.inserir(
                id,
                modelo,
                piloto,
                ano,
                cavalos,
                motor,
                cor
        );
    }


    public void atualizarCarro(
            int idAtual,
            int novoId,
            String modelo,
            String piloto,
            int ano,
            int cavalos,
            String motor,
            String cor) {

        dao.atualizar(
                idAtual,
                novoId,
                modelo,
                piloto,
                ano,
                cavalos,
                motor,
                cor
        );

    }

    public void removerCarro(int id) {

        dao.deletar(id);

    }

  
    public ArrayList<Carro> listarCarros() {

        return dao.listarTodos();

    }

}