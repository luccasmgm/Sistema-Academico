package br.fatec.sistemaacademico;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import br.fatec.sistemaacademico.util.ConnectionFactory;

public class TesteQuery {
    public static void main(String[] args) {
        try {
            Connection conn = ConnectionFactory.getConnection();
            String sql = "SELECT \r\n" + "    a.matricula_id,\r\n" + "    a.nome_estudante,\r\n" + "    a.endereco_email,\r\n" + "    a.telefone_celular,\r\n"
					+ "    a.registro_cpf,\r\n" + "    c.nome_polo AS campus,\r\n"
					+ "    CONCAT(cu.nome_formacao, ' - ', cu.turno_aula) AS curso\r\n" + "FROM estudantes a\r\n"
					+ "JOIN formacao_academica cu ON a.id_formacao = cu.id_formacao\r\n" + "JOIN polo_educacional c ON cu.codigo_polo = c.codigo_polo;";

			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
            if (rs != null) {
                System.out.println("SUCESSO!!!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
