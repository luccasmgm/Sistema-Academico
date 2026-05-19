package br.fatec.sistemaacademico.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import br.fatec.sistemaacademico.model.AlunoNotaFalta;
import br.fatec.sistemaacademico.util.ConnectionFactory;

public class AlunoNotaFaltaDAO {

	private Connection conn;
	private PreparedStatement ps;
	private ResultSet rs;

	public AlunoNotaFaltaDAO() throws Exception {
		try {
			this.conn = ConnectionFactory.getConnection();
		} catch (Exception e) {
			throw new Exception("erro: \n" + e.getMessage());
		}
	}

	public void salvarNotaInicial(int idAlunoDisciplina) throws Exception {
		String sql = "INSERT INTO desempenho_estudante (codigo_matricula_materia, avaliacao_1, avaliacao_2, quantidade_ausencias) "
				+ "VALUES (?, 0, 0, 0)";

		try (Connection con = ConnectionFactory.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, idAlunoDisciplina);
			ps.execute();
		}
	}

	public AlunoNotaFalta buscarNotasFaltas(int idAlunoDisciplina) throws Exception {
		AlunoNotaFalta anf = null;
		String sql = "SELECT avaliacao_1, avaliacao_2, quantidade_ausencias FROM desempenho_estudante WHERE codigo_matricula_materia = ?";

		try (Connection con = ConnectionFactory.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, idAlunoDisciplina);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				anf = new AlunoNotaFalta();
				anf.setAvaliacao1(rs.getObject("avaliacao_1") != null ? rs.getDouble("avaliacao_1") : null);
				anf.setAvaliacao2(rs.getObject("avaliacao_2") != null ? rs.getDouble("avaliacao_2") : null);
				anf.setQuantidadeAusencias(rs.getInt("quantidade_ausencias"));
			}
		}
		return anf;
	}

	public void atualizarNotasFaltas(int idAlunoDisciplina, Double avaliacao_1, Double avaliacao_2, Integer faltas)
			throws Exception {
		String sql = "UPDATE desempenho_estudante SET avaliacao_1 = ?, avaliacao_2 = ?, quantidade_ausencias = ? WHERE codigo_matricula_materia = ?";

		try (Connection con = ConnectionFactory.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			if (avaliacao_1 != null)
				ps.setDouble(1, avaliacao_1);
			else
				ps.setNull(1, java.sql.Types.DOUBLE);

			if (avaliacao_2 != null)
				ps.setDouble(2, avaliacao_2);
			else
				ps.setNull(2, java.sql.Types.DOUBLE);

			ps.setInt(3, faltas);
			ps.setInt(4, idAlunoDisciplina);

			ps.executeUpdate();
		}
	}

	public void excluirPorAluno(long raAluno) throws Exception {
		String sql = "DELETE FROM desempenho_estudante "
		        + "WHERE codigo_matricula_materia IN (SELECT id_geral FROM matricula_materia WHERE matricula_id = ?)";

		try (Connection con = ConnectionFactory.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setLong(1, raAluno);
			ps.executeUpdate();
		}
	}

	public AlunoNotaFalta buscarPorAlunoDisciplina(int idAlunoDisciplina) throws Exception {
		AlunoNotaFalta nf = null;
		String sql = "SELECT * FROM desempenho_estudante WHERE codigo_matricula_materia = ?";

		try (Connection con = ConnectionFactory.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, idAlunoDisciplina);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				nf = new AlunoNotaFalta();
				nf.setCodigoMatriculaMateria(idAlunoDisciplina);
				nf.setAvaliacao1(rs.getObject("avaliacao_1") != null ? rs.getDouble("avaliacao_1") : null);
				nf.setAvaliacao2(rs.getObject("avaliacao_2") != null ? rs.getDouble("avaliacao_2") : null);
				nf.setQuantidadeAusencias(rs.getInt("quantidade_ausencias"));
			}
		}
		return nf;
	}
}