package br.fatec.sistemaacademico.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.fatec.sistemaacademico.model.CursoDisciplina;
import br.fatec.sistemaacademico.model.Disciplina;
import br.fatec.sistemaacademico.util.ConnectionFactory;

public class AlunoDisciplinaDAO {

	private Connection conn;

	public AlunoDisciplinaDAO() throws Exception {
		try {
			this.conn = ConnectionFactory.getConnection();
		} catch (Exception e) {
			throw new Exception("erro: \n" + e.getMessage());
		}
	}

	public void salvar(long raAluno, int idCursoDisciplina) throws Exception {
		String SQL = "INSERT INTO matricula_materia (matricula_id, codigo_grade) VALUES (?, ?)";
		try (Connection con = ConnectionFactory.getConnection(); PreparedStatement ps = con.prepareStatement(SQL)) {
			ps.setLong(1, raAluno);
			ps.setInt(2, idCursoDisciplina);
			ps.executeUpdate();
		} catch (SQLException sqle) {
			throw new Exception("Erro ao inserir dados " + sqle.getMessage(), sqle);
		}
	}

	public List<CursoDisciplina> listarDisciplinasPorAluno(long ra) throws Exception {
		List<CursoDisciplina> lista = new ArrayList<>();

		String SQL = "SELECT ad.id_geral AS codigo_matricula_materia, cd.id_geral AS codigo_grade, "
				+ "d.codigo_materia, d.titulo_materia, cd.periodo_letivo " + "FROM matricula_materia ad "
				+ "JOIN grade_curricular cd ON ad.codigo_grade = cd.id_geral "
				+ "JOIN materia d ON cd.codigo_materia = d.codigo_materia " + "WHERE ad.matricula_id = ? "
				+ "ORDER BY cd.periodo_letivo";

		try (Connection con = ConnectionFactory.getConnection(); PreparedStatement ps = con.prepareStatement(SQL)) {

			ps.setLong(1, ra);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					CursoDisciplina cd = new CursoDisciplina();
					Disciplina d = new Disciplina();

					d.setCodigoMateria(rs.getInt("codigo_materia"));
					d.setTituloMateria(rs.getString("titulo_materia"));

					cd.setIdGeral(rs.getInt("codigo_grade"));
					cd.setPeriodoLetivo(rs.getInt("periodo_letivo"));
					cd.setMateria(d);

					lista.add(cd);
				}
			}
		} catch (SQLException e) {
			throw new Exception("Erro ao buscar disciplinas do aluno: " + e.getMessage(), e);
		}

		return lista;
	}

	public Integer buscarIdAlunoDisciplina(long raAluno, int idDisciplina) throws Exception {
		String sql = "SELECT ad.id_geral " + "FROM matricula_materia ad "
				+ "JOIN grade_curricular cd ON ad.codigo_grade = cd.id_geral "
				+ "WHERE ad.matricula_id = ? AND cd.codigo_materia = ?";

		try (Connection con = ConnectionFactory.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setLong(1, raAluno);
			ps.setInt(2, idDisciplina);

			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					return rs.getInt("id_geral");
				}
			}
		} catch (SQLException e) {
			throw new Exception("Erro ao buscar id aluno_disciplina: " + e.getMessage(), e);
		}

		return null;
	}

	public Integer buscarIdPorAlunoECursoDisciplina(long raAluno, int idCursoDisciplina) throws Exception {
		String sql = "SELECT id_geral FROM matricula_materia WHERE matricula_id = ? AND codigo_grade = ?";

		try (Connection con = ConnectionFactory.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setLong(1, raAluno);
			ps.setInt(2, idCursoDisciplina);

			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next())
					return rs.getInt("id_geral");
			}
		} catch (SQLException e) {
			throw new Exception("Erro ao buscar aluno_disciplina por curso_disciplina: " + e.getMessage(), e);
		}

		return null;
	}

	public void excluirPorAluno(long raAluno) throws Exception {
		String sql = "DELETE FROM matricula_materia WHERE matricula_id = ?";

		try (Connection con = ConnectionFactory.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setLong(1, raAluno);
			ps.executeUpdate();
		} catch (SQLException sqle) {
			throw new Exception("Erro ao excluir disciplinas do aluno: " + sqle.getMessage(), sqle);
		}
	}

	public void excluirPorRaAluno(long raAluno) throws Exception {
		excluirPorAluno(raAluno);
	}

	public Integer alterarAlunoDisciplina(long raAluno, int idCursoDisciplina) throws Exception {
		salvar(raAluno, idCursoDisciplina);
		return buscarIdPorAlunoECursoDisciplina(raAluno, idCursoDisciplina);
	}
}