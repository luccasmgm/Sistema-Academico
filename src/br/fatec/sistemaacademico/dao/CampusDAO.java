package br.fatec.sistemaacademico.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.fatec.sistemaacademico.model.Campus;
import br.fatec.sistemaacademico.model.Curso;
import br.fatec.sistemaacademico.util.ConnectionFactory;

public class CampusDAO {

	private Connection conn;
	private PreparedStatement ps;
	private ResultSet rs;

	public CampusDAO() throws Exception {
		try {
			this.conn = ConnectionFactory.getConnection();
		} catch (Exception e) {
			throw new Exception("erro: \n" + e.getMessage());
		}
	}

	public void salvar(Campus campus) throws Exception {
		if (campus == null)
			throw new Exception("O valor passado nao pode ser nulo");
		try {
			String SQL = "INSERT INTO polo_educacional (nome_polo, codigo_postal, logradouro, numero_residencia, municipio, provincia_estado, sigla_uf) "
					+ "values (?, ?, ?, ?, ?, ?, ?)";
			ps = conn.prepareStatement(SQL);
			ps.setString(1, campus.getNomePolo());
			ps.setString(2, campus.getCepPolo());
			ps.setString(3, campus.getLogradouroPolo());
			ps.setInt(4, campus.getNumeroPolo());
			ps.setString(5, campus.getMunicipioPolo());
			ps.setString(6, campus.getEstadoPolo());
			ps.setString(7, campus.getUfPolo());
			ps.executeUpdate();
			
		} catch (java.sql.SQLIntegrityConstraintViolationException e) {
	        // Erro de chave duplicada (ID já existe)
	        throw new Exception("Já existe um campus cadastrado com esse ID.");
		} catch (SQLException sqle) {
			throw new Exception("Erro ao inserir dados " + sqle);
		} finally {
			ConnectionFactory.closeConnection(conn, ps);
			;
		}
	}

	public List<Campus> listarTodos() throws SQLException {

		List<Campus> lista = new ArrayList<>();

		try {
			String sql = "SELECT * FROM polo_educacional ORDER BY nome_polo";
			ps = conn.prepareStatement(sql);
			rs = ps.executeQuery();

			while (rs.next()) {
				Campus c = new Campus();
				c.setCodigoPolo(rs.getInt("codigo_polo"));
				c.setNomePolo(rs.getString("nome_polo"));
				c.setCepPolo(rs.getString("codigo_postal"));
				c.setLogradouroPolo(rs.getString("logradouro"));
				c.setNumeroPolo(rs.getInt("numero_residencia"));
				c.setMunicipioPolo(rs.getString("municipio"));
				c.setEstadoPolo(rs.getString("provincia_estado"));
				c.setUfPolo(rs.getString("sigla_uf"));
				lista.add(c);
			}

			return lista;
		} catch (SQLException e) {
			e.printStackTrace();
			return lista;
		} finally {
		}
	}

	public void excluir(Campus campus) throws Exception {
		conn = ConnectionFactory.getConnection();

		try {

			String sqlExcluirCampus = "DELETE FROM polo_educacional WHERE codigo_polo = ?";
			PreparedStatement psCampus = conn.prepareStatement(sqlExcluirCampus);
			psCampus.setInt(1, campus.getCodigoPolo());
			psCampus.executeUpdate();

			psCampus.close();
		} catch (SQLException e) {
			throw new Exception("Há cursos nesse Campus!");
		} finally {
			conn.close();
		}
	}

	public void alterar(Campus campus) throws Exception {
		if (campus == null)
			throw new Exception("O valor passado nao pode ser nulo");
		try {
			String SQL = "UPDATE polo_educacional SET nome_polo = ?, codigo_postal = ?, logradouro = ?, numero_residencia = ?, municipio = ?, provincia_estado = ?, sigla_uf = ? WHERE codigo_polo = ?";
			ps = conn.prepareStatement(SQL);
			ps.setString(1, campus.getNomePolo());
			ps.setString(2, campus.getCepPolo());
			ps.setString(3, campus.getLogradouroPolo());
			ps.setInt(4, campus.getNumeroPolo());
			ps.setString(5, campus.getMunicipioPolo());
			ps.setString(6, campus.getEstadoPolo());
			ps.setString(7, campus.getUfPolo());
			ps.setInt(8, campus.getCodigoPolo());
			ps.executeUpdate();
		} catch (SQLException sqle) {
			throw new Exception("Erro ao inserir dados " + sqle);
		} finally {
			ConnectionFactory.closeConnection(conn, ps);
			;
		}

	}

	public Campus consultarPorId(int id) throws SQLException {

		Campus campus = null;

		try {
			String sql = "SELECT * FROM polo_educacional WHERE codigo_polo = ?";
			ps = conn.prepareStatement(sql);
			ps.setInt(1, id);
			rs = ps.executeQuery();

			if (rs.next()) {
				campus = new Campus();
				campus.setCodigoPolo(rs.getInt("codigo_polo"));
				campus.setNomePolo(rs.getString("nome_polo"));
				campus.setCepPolo(rs.getString("codigo_postal"));
				campus.setLogradouroPolo(rs.getString("logradouro"));
				campus.setNumeroPolo(rs.getInt("numero_residencia"));
				campus.setMunicipioPolo(rs.getString("municipio"));
				campus.setEstadoPolo(rs.getString("provincia_estado"));
				campus.setUfPolo(rs.getString("sigla_uf"));
			}

		} catch (SQLException e) {
			throw new SQLException("Erro ao consultar campus por ID: " + e.getMessage());
		} finally {
		}

		return campus;
	}
}