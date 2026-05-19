package br.fatec.sistemaacademico.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import br.fatec.sistemaacademico.model.Curso;
import br.fatec.sistemaacademico.util.ConnectionFactory;

public class CursoDAO {
	private Connection conn;
	private PreparedStatement ps;
	private ResultSet rs;
	private Curso curso;

	// (não tem como mostrar o erro aqui pois não tem interface gráfica

	public CursoDAO() throws Exception {
		try {
			this.conn = ConnectionFactory.getConnection();
		} catch (Exception e) {
			throw new Exception("erro: \n" + e.getMessage());
		}
	}

	public void salvar(Curso curso) throws Exception {
		if (curso == null)
			throw new Exception("O valor passado nao pode ser nulo");
		try {
			String SQL = "INSERT INTO formacao_academica (nome_formacao, codigo_polo, turno_aula, quantidade_semestres) "
					+ "values (?, ?, ?, ?)";
			ps = conn.prepareStatement(SQL);
			ps.setString(1, curso.getNomeFormacao());
			ps.setInt(2, curso.getCodigoPolo());
			ps.setString(3, curso.getTurnoAula());
			ps.setInt(4, curso.getQuantidadeSemestres());
			ps.executeUpdate();
			
		} catch (java.sql.SQLIntegrityConstraintViolationException e) {
	        // Erro de chave duplicada (ID já existe)
	        throw new Exception("Já existe um curso cadastrado com esse ID.");
		} catch (SQLException sqle) {
			throw new Exception("Erro ao inserir dados " + sqle);
		} finally {
			ConnectionFactory.closeConnection(conn, ps);
			;
		}
	}

	public Curso consultar(int idCurso) {
		String sql = "SELECT * FROM formacao_academica WHERE id_formacao = ?";
		Curso curso = null;

		try {
			conn = ConnectionFactory.getConnection();
			ps = conn.prepareStatement(sql);
			ps.setInt(1, idCurso);
			rs = ps.executeQuery();

			if (rs.next()) {
				curso = new Curso();
				curso.setCodigoFormacao(rs.getInt("id_formacao"));
				curso.setNomeFormacao(rs.getString("nome_formacao"));
				curso.setCodigoPolo(rs.getInt("codigo_polo"));
				curso.setTurnoAula(rs.getString("turno_aula"));
				curso.setQuantidadeSemestres(rs.getInt("quantidade_semestres"));
			}
		} catch (Exception e) {
			System.out.println("Erro ao buscar curso por ID: " + e.getMessage());
		} finally {
		}

		return curso;
	}

	public List<Curso> listarTodos() throws SQLException {

		List<Curso> lista = new ArrayList<>();

		try {
			String sql = "SELECT * FROM formacao_academica";
			ps = conn.prepareStatement(sql);
			rs = ps.executeQuery();

			while (rs.next()) {
				Curso c = new Curso();
				c.setCodigoFormacao(rs.getInt("id_formacao"));
				c.setNomeFormacao(rs.getString("nome_formacao"));
				c.setCodigoPolo(rs.getInt("codigo_polo"));
				c.setTurnoAula(rs.getString("turno_aula"));
				c.setQuantidadeSemestres(rs.getInt("quantidade_semestres"));
				lista.add(c);
			}

			return lista;
		} catch (SQLException e) {
			e.printStackTrace();
			return lista;
		} finally {
		}
	}

	public void excluir(Curso curso) throws Exception {
	    if (curso == null)
	        throw new Exception("O valor passado nao pode ser nulo");

	    try {
	        conn.setAutoCommit(false);

	        String sqlCheckAlunos =
	            "SELECT COUNT(*) FROM estudantes WHERE id_formacao = ?";
	        PreparedStatement psCheck = conn.prepareStatement(sqlCheckAlunos);
	        psCheck.setInt(1, curso.getCodigoFormacao());
	        ResultSet rsCheck = psCheck.executeQuery();

	        if (rsCheck.next() && rsCheck.getInt(1) > 0) {
	            throw new Exception("Este curso possui alunos matriculados e não pode ser excluído!");
	        }

	        String sqlDeleteGrade = "DELETE FROM grade_curricular WHERE id_formacao = ?";
	        ps = conn.prepareStatement(sqlDeleteGrade);
	        ps.setInt(1, curso.getCodigoFormacao());
	        ps.executeUpdate();

	        String SQL = "DELETE FROM formacao_academica WHERE id_formacao = ?";
	        ps = conn.prepareStatement(SQL);
	        ps.setInt(1, curso.getCodigoFormacao());
	        ps.executeUpdate();

	        conn.commit();
	        

	    } catch (Exception e) {
	        conn.rollback(); // Erro → volta tudo
	        throw new Exception(e.getMessage());
	    } finally {
	        conn.setAutoCommit(true);
	        ConnectionFactory.closeConnection(conn, ps);
	    }
	}

	public void alterar(Curso curso) throws Exception {

		if (curso == null)
			throw new Exception("O valor passado nao pode ser nulo");
		try {
			String SQL = "UPDATE formacao_academica SET nome_formacao = ?, codigo_polo = ?, turno_aula = ?, quantidade_semestres = ? WHERE id_formacao = ?";
			ps = conn.prepareStatement(SQL);
			ps.setInt(5, curso.getCodigoFormacao());
			ps.setString(1, curso.getNomeFormacao());
			ps.setInt(2, curso.getCodigoPolo());
			ps.setString(3, curso.getTurnoAula());
			ps.setInt(4, curso.getQuantidadeSemestres());
			ps.executeUpdate();
		} catch (SQLException sqle) {
			throw new Exception("Erro ao alterar dados " + sqle);
		} finally {
			ConnectionFactory.closeConnection(conn, ps);
			;
		}

	}

	public List<Curso> listarPorCampus(int idCampus) throws SQLException {
		List<Curso> lista = new ArrayList<>();

		String sql = "SELECT id_formacao, nome_formacao, codigo_polo, turno_aula, quantidade_semestres "
				+ "FROM formacao_academica WHERE codigo_polo = ? ORDER BY nome_formacao";

		PreparedStatement ps = conn.prepareStatement(sql);
		ps.setInt(1, idCampus);
		ResultSet rs = ps.executeQuery();

		while (rs.next()) {
			Curso c = new Curso();
			c.setCodigoFormacao(rs.getInt("id_formacao"));
			c.setNomeFormacao(rs.getString("nome_formacao"));
			c.setCodigoPolo(rs.getInt("codigo_polo"));
			c.setTurnoAula(rs.getString("turno_aula"));
			c.setQuantidadeSemestres(rs.getInt("quantidade_semestres"));
			lista.add(c);
		}

		return lista;
	}

	public int buscarQuantidadeSemestres(String nomeCurso) throws Exception {
		int qtdSemestres = 0;

		try {
			String sql = "SELECT quantidade_semestres FROM formacao_academica WHERE nome_formacao = ?";
			ps = conn.prepareStatement(sql);
			ps.setString(1, nomeCurso);
			rs = ps.executeQuery();

			if (rs.next()) {
				qtdSemestres = rs.getInt("quantidade_semestres");
			}
		} catch (SQLException e) {
			throw new Exception("Erro ao buscar quantidade de semestres: " + e.getMessage());
		} finally {
			ConnectionFactory.closeConnection(conn, ps, rs);
		}

		return qtdSemestres;
	}
}
