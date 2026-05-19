package br.fatec.sistemaacademico.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.fatec.sistemaacademico.model.Disciplina;
import br.fatec.sistemaacademico.util.ConnectionFactory;

public class DisciplinaDAO {

	private Connection conn;
	private PreparedStatement ps;
	private ResultSet rs;

	public DisciplinaDAO() throws Exception {
		try {
			this.conn = ConnectionFactory.getConnection();
		} catch (Exception e) {
			throw new Exception("erro: \n" + e.getMessage());
		}
	}

	public void salvar(Disciplina disciplina) throws Exception {
	    if (disciplina == null)
	        throw new Exception("O valor passado nao pode ser nulo");

	    try {
	    	String SQL = "INSERT INTO materia (titulo_materia) VALUES (?)";
	        ps = conn.prepareStatement(SQL);
	        ps.setString(1, disciplina.getTituloMateria());
	        ps.executeUpdate();

	    } catch (java.sql.SQLIntegrityConstraintViolationException e) {
	        // Erro de chave duplicada (ID já existe)
	        throw new Exception("Já existe uma disciplina cadastrada com esse ID.");
	        
	    } catch (SQLException sqle) {
	        throw new Exception("Erro ao inserir dados: " + sqle.getMessage());
	        
	    } finally {
	        ConnectionFactory.closeConnection(conn, ps);
	    }
	}

	public List<Disciplina> listarTodos() throws SQLException {

		List<Disciplina> lista = new ArrayList<>();

		try {
			String sql = "SELECT * FROM materia";
			ps = conn.prepareStatement(sql);
			rs = ps.executeQuery();

			while (rs.next()) {
				Disciplina d = new Disciplina();
				d.setCodigoMateria(rs.getInt("codigo_materia"));
				d.setTituloMateria(rs.getString("titulo_materia"));
				lista.add(d);
			}

			return lista;
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		} finally {
		}
	}

	public void alterar(Disciplina disciplina) throws Exception {

		if (disciplina == null)
			throw new Exception("O valor passado nao pode ser nulo");
		try {
			String SQL = "UPDATE materia SET titulo_materia = ? WHERE codigo_materia = ?";
			ps = conn.prepareStatement(SQL);
			ps.setString(1, disciplina.getTituloMateria());
			ps.setInt(2, disciplina.getCodigoMateria());
			ps.executeUpdate();
		} catch (SQLException sqle) {
			throw new Exception("Erro ao alterar dados " + sqle);
		} finally {
			ConnectionFactory.closeConnection(conn, ps);
			;
		}

	}

	public void excluir(Disciplina disciplina) throws Exception {
		Connection conn = ConnectionFactory.getConnection();

		try {
			

			String sqlExcluirDisciplina = "DELETE FROM materia WHERE codigo_materia = ?";
			PreparedStatement psDisciplina = conn.prepareStatement(sqlExcluirDisciplina);
			psDisciplina.setInt(1, disciplina.getCodigoMateria());
			psDisciplina.executeUpdate();
			psDisciplina.close();

		} catch (SQLException e) {
			throw new Exception("Disciplina esta vinculada a cursos");
		} finally {
			conn.close();
		}
	}

	public List<Disciplina> listarTodasNaoCadastradas(int idCurso) throws SQLException {

		List<Disciplina> lista = new ArrayList<>();

		try {
			String sql = "SELECT * FROM materia d " + "WHERE d.codigo_materia NOT IN ("
			        + "    SELECT cd.codigo_materia FROM grade_curricular cd WHERE cd.id_formacao = ?" + ")";

			ps = conn.prepareStatement(sql);
			ps.setInt(1, idCurso);
			rs = ps.executeQuery();

			while (rs.next()) {
				Disciplina d = new Disciplina();
				d.setCodigoMateria(rs.getInt("codigo_materia"));
				d.setTituloMateria(rs.getString("titulo_materia"));
				lista.add(d);
			}

			return lista;
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		} finally {
		}
	}

	public String buscarNomeDisciplinaPorAlunoDisciplina(int idAlunoDisciplina) throws Exception {
		String nome = null;

		String sql = "SELECT d.titulo_materia " + "FROM matricula_materia ad "
				+ "JOIN grade_curricular cd ON ad.codigo_grade = cd.id_geral "
				+ "JOIN materia d ON cd.codigo_materia = d.codigo_materia " + "WHERE ad.id_geral = ?";

		try (Connection con = ConnectionFactory.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, idAlunoDisciplina);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				nome = rs.getString("titulo_materia");
			}
		}
		return nome;
	}

}