package br.fatec.sistemaacademico.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.fatec.sistemaacademico.model.Aluno;
import br.fatec.sistemaacademico.util.ConnectionFactory;

public class AlunoDAO {

	private Connection conn;
	private PreparedStatement ps;
	private ResultSet rs;
	private Aluno aluno;

	// (não tem como mostrar o erro aqui pois não tem interface gráfica

	public AlunoDAO() throws Exception {
		try {
			this.conn = ConnectionFactory.getConnection();
		} catch (Exception e) {
			throw new Exception("erro: \n" + e.getMessage());
		}
	}

	public void salvar(Aluno aluno) throws Exception {
		if (aluno == null)
			throw new Exception("O valor passado nao pode ser nulo");
		try {
			String SQL = "INSERT INTO estudantes (matricula_id, nome_estudante, telefone_celular, data_nascimento, registro_cpf, endereco_email, logradouro, numero_residencia, codigo_postal, municipio, provincia_estado, sigla_uf, id_formacao) "
					+ "values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
			ps = conn.prepareStatement(SQL);
			ps.setLong(1, aluno.getMatriculaId());
			ps.setString(2, aluno.getNomeEstudante());
			ps.setString(3, aluno.getTelefoneCelular());
			ps.setString(4, aluno.getDataNascimento());
			ps.setString(5, aluno.getRegistroCpf());
			ps.setString(6, aluno.getEnderecoEmail());
			ps.setString(7, aluno.getLogradouro());
			ps.setInt(8, aluno.getNumeroResidencia());
			ps.setString(9, aluno.getCodigoPostal());
			ps.setString(10, aluno.getMunicipio());
			ps.setString(11, aluno.getProvinciaEstado());
			ps.setString(12, aluno.getSiglaUf());
			ps.setInt(13, aluno.getIdFormacao());
			ps.executeUpdate();
			
		} catch (java.sql.SQLIntegrityConstraintViolationException e) {
	        // Erro de chave duplicada (ID já existe)
	        throw new Exception("Já existe um aluno cadastrado com esse ID.");
		} catch (SQLException sqle) {
			throw new Exception("Erro ao inserir dados " + sqle);
		} finally {
		}
	}

	public void alterar(Aluno aluno) throws Exception {
		if (aluno == null)
			throw new Exception("O valor passado nao pode ser nulo");
		try {
			String SQL = "UPDATE estudantes SET nome_estudante = ?, telefone_celular = ?, data_nascimento = ?, registro_cpf = ?, endereco_email = ?, logradouro = ?, numero_residencia = ?, codigo_postal = ?, municipio = ?, provincia_estado = ?, sigla_uf = ?, id_formacao = ? WHERE matricula_id = ?";
			ps = conn.prepareStatement(SQL);
			ps.setString(1, aluno.getNomeEstudante());
			ps.setString(2, aluno.getTelefoneCelular());
			ps.setString(3, aluno.getDataNascimento());
			ps.setString(4, aluno.getRegistroCpf());
			ps.setString(5, aluno.getEnderecoEmail());
			ps.setString(6, aluno.getLogradouro());
			ps.setInt(7, aluno.getNumeroResidencia());
			ps.setString(8, aluno.getCodigoPostal());
			ps.setString(9, aluno.getMunicipio());
			ps.setString(10, aluno.getProvinciaEstado());
			ps.setString(11, aluno.getSiglaUf());
			ps.setInt(12, aluno.getIdFormacao());
			ps.setLong(13, aluno.getMatriculaId());
			ps.executeUpdate();
		} catch (SQLException sqle) {
			throw new Exception("Erro ao inserir dados " + sqle);
		} finally {
			ConnectionFactory.closeConnection(conn, ps);
			;
		}

	}

	public Aluno consultar(Aluno aluno) throws Exception {
		if (aluno == null)
			throw new Exception("O valor passado nao pode ser nulo");
		try {
			String SQL = ("SELECT * FROM estudantes WHERE matricula_id=?");
			ps = conn.prepareStatement(SQL);
			ps.setLong(1, aluno.getMatriculaId());
			rs = ps.executeQuery();
			Aluno a = new Aluno();
			while (rs.next()) {
				long ra = rs.getLong("matricula_id");
				String nome = rs.getString("nome_estudante");
				String celular = rs.getString("telefone_celular");
				String nascimento = rs.getString("data_nascimento");
				String cpf = rs.getString("registro_cpf");
				String email = rs.getString("endereco_email");
				String endereco = rs.getString("logradouro");
				int numero = rs.getInt("numero_residencia");
				String cep = rs.getString("codigo_postal");
				String cidade = rs.getString("municipio");
				String estado = rs.getString("provincia_estado");
				String uf = rs.getString("sigla_uf");
				int id_curso = rs.getInt("id_formacao");

				a = new Aluno(ra, nome, celular, nascimento, cpf, email, endereco, numero, cep, cidade, estado, uf,
						id_curso);
				return a;
			}
		} catch (SQLException sqle) {
			throw new Exception(sqle);
		} finally {
			ConnectionFactory.closeConnection(conn, ps, rs);
		}
		return null;
	}

	public void excluirCompleto(long ra) throws Exception {

		AlunoNotaFaltaDAO nfDAO = new AlunoNotaFaltaDAO();
		nfDAO.excluirPorAluno(ra);

		AlunoDisciplinaDAO adDAO = new AlunoDisciplinaDAO();
		adDAO.excluirPorAluno(ra);

		String SQL = "DELETE FROM estudantes WHERE matricula_id = ?";

		try (Connection con = ConnectionFactory.getConnection(); PreparedStatement ps = con.prepareStatement(SQL)) {

			ps.setLong(1, ra);
			ps.executeUpdate();
		}
	}

	public ResultSet listarTodos() throws SQLException {

		List<Aluno> lista = new ArrayList<>();

		try {
			String sql = "SELECT \r\n" + "    a.matricula_id,\r\n" + "    a.nome_estudante,\r\n" + "    a.endereco_email,\r\n" + "    a.telefone_celular,\r\n"
					+ "    a.registro_cpf,\r\n" + "    c.nome_polo AS campus,\r\n"
					+ "    CONCAT(cu.nome_formacao, ' - ', cu.turno_aula) AS curso\r\n" + "FROM estudantes a\r\n"
					+ "JOIN formacao_academica cu ON a.id_formacao = cu.id_formacao\r\n" + "JOIN polo_educacional c ON cu.codigo_polo = c.codigo_polo;";

			PreparedStatement ps = conn.prepareStatement(sql);
			return ps.executeQuery();

		} catch (SQLException e) {
			throw new SQLException("ERRO SQL no listarTodos: " + e.getMessage());
		} finally {
		}
	}

	public List<Integer> buscarIdsAlunoDisciplinaPorRa(long raAluno) throws Exception {
		List<Integer> lista = new ArrayList<>();
		String sql = "SELECT id_geral FROM matricula_materia WHERE matricula_id  = ?";

		try (Connection con = ConnectionFactory.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setLong(1, raAluno);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				lista.add(rs.getInt("id_geral"));
			}
		}
		return lista;
	}

	public Aluno consultar(long ra) throws Exception {
		try {
			String SQL = "SELECT * FROM estudantes WHERE matricula_id = ?";
			ps = conn.prepareStatement(SQL);
			ps.setLong(1, ra);
			rs = ps.executeQuery();

			if (rs.next()) {
				Aluno a = new Aluno();
				a.setMatriculaId(rs.getLong("matricula_id"));
				a.setNomeEstudante(rs.getString("nome_estudante"));
				a.setTelefoneCelular(rs.getString("telefone_celular"));
				a.setDataNascimento(rs.getString("data_nascimento"));
				a.setRegistroCpf(rs.getString("registro_cpf"));
				a.setEnderecoEmail(rs.getString("endereco_email"));
				a.setLogradouro(rs.getString("logradouro"));
				a.setNumeroResidencia(rs.getInt("numero_residencia"));
				a.setCodigoPostal(rs.getString("codigo_postal"));
				a.setMunicipio(rs.getString("municipio"));
				a.setProvinciaEstado(rs.getString("provincia_estado"));
				a.setSiglaUf(rs.getString("sigla_uf"));
				a.setIdFormacao(rs.getInt("id_formacao"));

				return a;
			}

		} catch (SQLException sqle) {
			throw new Exception("Erro ao consultar aluno: " + sqle);
		} finally {
			ConnectionFactory.closeConnection(conn, ps, rs);
		}

		return null;
	}

	public Aluno consultarPorRA(long ra) throws Exception {
		Aluno aluno = null;

		String sql = "SELECT * FROM estudantes WHERE matricula_id = ?";
		PreparedStatement ps = conn.prepareStatement(sql);
		ps.setLong(1, ra);
		ResultSet rs = ps.executeQuery();

		if (rs.next()) {
			aluno = new Aluno();
			aluno.setMatriculaId(rs.getLong("matricula_id"));
			aluno.setNomeEstudante(rs.getString("nome_estudante"));
			aluno.setDataNascimento(rs.getString("data_nascimento"));
			aluno.setRegistroCpf(rs.getString("registro_cpf"));
			aluno.setTelefoneCelular(rs.getString("telefone_celular"));
			aluno.setEnderecoEmail(rs.getString("endereco_email"));
			aluno.setLogradouro(rs.getString("logradouro"));
			aluno.setNumeroResidencia(rs.getInt("numero_residencia"));
			aluno.setCodigoPostal(rs.getString("codigo_postal"));
			aluno.setMunicipio(rs.getString("municipio"));
			aluno.setProvinciaEstado(rs.getString("provincia_estado"));
			aluno.setSiglaUf(rs.getString("sigla_uf"));
			aluno.setIdFormacao(rs.getInt("id_formacao"));
		}

		rs.close();
		ps.close();
		return aluno;
	}
}