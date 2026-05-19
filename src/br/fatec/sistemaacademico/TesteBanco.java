package br.fatec.sistemaacademico;

import br.fatec.sistemaacademico.dao.AlunoDAO;
import java.sql.ResultSet;

public class TesteBanco {
    public static void main(String[] args) {
        try {
            AlunoDAO dao = new AlunoDAO();
            ResultSet rs = dao.listarTodos();
            if (rs == null) {
                System.out.println("Result set is null");
            } else {
                System.out.println("Result set works!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
