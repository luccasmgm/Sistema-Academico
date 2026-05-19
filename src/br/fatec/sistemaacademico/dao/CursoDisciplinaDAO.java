package br.fatec.sistemaacademico.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.fatec.sistemaacademico.model.Curso;
import br.fatec.sistemaacademico.model.CursoDisciplina;
import br.fatec.sistemaacademico.model.Disciplina;
import br.fatec.sistemaacademico.util.ConnectionFactory;

public class CursoDisciplinaDAO {

	private Connection conn;
	private PreparedStatement ps;
	private ResultSet rs;

	public CursoDisciplinaDAO() throws Exception {
		try {
			this.conn = ConnectionFactory.getConnection();
		} catch (Exception e) {
			throw new Exception("erro: \n" + e.getMessage());
		}
	}

	// Método de salvar corrigido (usando codigo_materia)
	public void salvar(CursoDisciplina curso_disciplina) throws Exception {
		if (curso_disciplina == null)
			throw new Exception("O valor passado nao pode ser nulo");
		try {
			String SQL = "INSERT INTO grade_curricular (id_formacao, codigo_materia, periodo_letivo) values (?, ?, ?)";
			ps = conn.prepareStatement(SQL);
			ps.setInt(1, curso_disciplina.getCodigoFormacao());
			ps.setInt(2, curso_disciplina.getCodigoMateria());
			ps.setInt(3, curso_disciplina.getPeriodoLetivo());
			ps.executeUpdate();
		} catch (SQLException sqle) {
			throw new Exception("Erro ao inserir dados " + sqle);
		}
	}

	public List<CursoDisciplina> listarDisciplinasPorCurso(int idCurso) throws Exception {
		List<CursoDisciplina> lista = new ArrayList<>();

		try {
			String SQL = "SELECT cd.id_geral, d.codigo_materia, d.titulo_materia, cd.periodo_letivo " 
					+ "FROM grade_curricular cd "
					+ "JOIN materia d ON cd.codigo_materia = d.codigo_materia " 
					+ "WHERE cd.id_formacao = ? "
					+ "ORDER BY cd.periodo_letivo, d.titulo_materia";
			
			ps = conn.prepareStatement(SQL);
			ps.setInt(1, idCurso);

			rs = ps.executeQuery();

			while (rs.next()) {
				CursoDisciplina cd = new CursoDisciplina();
				Disciplina d = new Disciplina();

				cd.setIdGeral(rs.getInt("id_geral")); 

				d.setCodigoMateria(rs.getInt("codigo_materia"));
				d.setTituloMateria(rs.getString("titulo_materia"));

				cd.setMateria(d);
				cd.setCodigoMateria(d.getCodigoMateria());
				cd.setPeriodoLetivo(rs.getInt("periodo_letivo"));

				lista.add(cd);
			}

		} catch (SQLException e) {
			throw new Exception("Erro ao listar disciplinas do curso: " + e.getMessage());
		}

		return lista;
	}

	public void excluirDisciplinaDoCurso(int idCurso, int idDisciplina) throws Exception {
		try {
			String SQL = "DELETE FROM grade_curricular WHERE id_formacao = ? AND codigo_materia = ?";			
			ps = conn.prepareStatement(SQL);
			ps.setInt(1, idCurso);
			ps.setInt(2, idDisciplina);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new Exception("Existem alunos matriculados nesta Disciplina");
		}
	}

	public List<CursoDisciplina> listarDisciplinasPorCursoESemestre(int idCurso, int semestre) throws Exception {
		List<CursoDisciplina> lista = new ArrayList<>();

		try {
			String SQL = "SELECT cd.id_geral, d.codigo_materia, d.titulo_materia, cd.periodo_letivo " 
					+ "FROM grade_curricular cd "
			        + "JOIN materia d ON cd.codigo_materia = d.codigo_materia "
			        + "WHERE cd.id_formacao = ? AND cd.periodo_letivo = ? " 
			        + "ORDER BY d.titulo_materia";

			ps = conn.prepareStatement(SQL);
			ps.setInt(1, idCurso);
			ps.setInt(2, semestre);
			rs = ps.executeQuery();

			while (rs.next()) {
				CursoDisciplina cd = new CursoDisciplina();
				Disciplina d = new Disciplina();

				cd.setIdGeral(rs.getInt("id_geral"));
				d.setCodigoMateria(rs.getInt("codigo_materia"));
				d.setTituloMateria(rs.getString("titulo_materia"));
				cd.setMateria(d);
				cd.setCodigoMateria(d.getCodigoMateria());
				cd.setPeriodoLetivo(rs.getInt("periodo_letivo"));
				lista.add(cd);
			}
		} catch (SQLException e) {
			throw new Exception("Erro ao listar disciplinas: " + e.getMessage());
		}

		return lista;
	}
}