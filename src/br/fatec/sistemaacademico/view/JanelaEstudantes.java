package br.fatec.sistemaacademico.view;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import br.fatec.sistemaacademico.util.AplicarMascaras;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JEditorPane;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import br.fatec.sistemaacademico.dao.AlunoDAO;
import br.fatec.sistemaacademico.dao.AlunoDisciplinaDAO;
import br.fatec.sistemaacademico.dao.AlunoNotaFaltaDAO;
import br.fatec.sistemaacademico.dao.CursoDAO;
import br.fatec.sistemaacademico.dao.CursoDisciplinaDAO;
import br.fatec.sistemaacademico.dao.DisciplinaDAO;
import br.fatec.sistemaacademico.model.Aluno;
import br.fatec.sistemaacademico.model.AlunoNotaFalta;
import br.fatec.sistemaacademico.model.Campus;
import br.fatec.sistemaacademico.model.Curso;
import br.fatec.sistemaacademico.model.CursoDisciplina;
import br.fatec.sistemaacademico.model.Endereco;
import br.fatec.sistemaacademico.service.BoletimService;
import br.fatec.sistemaacademico.util.AplicarMascaras;
import br.fatec.sistemaacademico.util.BuscaPorAPI;
import br.fatec.sistemaacademico.util.CarregarComboBox;
import br.fatec.sistemaacademico.util.TabelaFactory;
import br.fatec.sistemaacademico.util.ValidarCampos;
import java.awt.Color;

public class JanelaEstudantes extends JPanel {

	private static final long serialVersionUID = 1L;

	private JFormattedTextField txtMatriculaId;
	private JTextField txtNomeCompleto;
	private JFormattedTextField txtTelefoneCel;
	private JFormattedTextField txtDataNascimentoExt;
	private JFormattedTextField txtRegistroCpf;
	private JTextField txtEnderecoEletronico;
	private JTextField txtLogradouroExt;
	private JFormattedTextField txtCodigoPostal;
	private JComboBox cbxMunicipio;
	private JComboBox cbxProvincia;
	private JComboBox cbxPolo;
	private JComboBox cbxFormacao;
	private JComboBox cbxMateriasAvaliacao;
	private JComboBox cbxPoloVisualizarEstudantes;
	private JComboBox cbxFormacoesVisualizarEstudantes;
	private JButton btnGravarEstudante;
	private JButton btnGravarRegistro;
	private JButton btnModificarRegistro;
	private JTextField txtPesquisarNomeEstudante;
	private JTextField txtSiglaUf;
	private JTextField txtNumeroResidencia;
	private JTable tableEstudantesVisualizar;
	private JTable tableMaterias;
	private DefaultTableModel modeloTableEstudantesVisualizar;
	private DefaultTableModel modeloTableMaterias;
	private TableRowSorter<DefaultTableModel> sorter;
	private int idCursoSelecionado;

	private AlunoDAO dao;
	private Aluno aluno;
	private DisciplinaDAO disciplinaDAO;

	private JTextField txtMatriculaIdAvaliacoes;
	private JTextField txtAusencias;
	private JTextField txtNomeCompletoAvaliacoes;
	private JTabbedPane tbEstudante;
	private JTextField txtNomePoloAvaliacoes;
	private JTextField txtAvaliacao1;
	private JTextField txtAvaliacao2;
	private JTextField txtNomeFormacaoAvaliacoes;
	private JEditorPane editorDocumentoBoletim;

	
	public JanelaEstudantes() {
		setBackground(new Color(128, 128, 128));
		setLayout(null);
		setBorder(new EmptyBorder(5, 5, 5, 5));
		setLayout(null);

		CarregarComboBox carregarCB = new CarregarComboBox();
		AplicarMascaras aplicarMascara = new AplicarMascaras();
		ValidarCampos validarCampos = new ValidarCampos();
		TabelaFactory criarTabela = new TabelaFactory();

		tbEstudante = new JTabbedPane(JTabbedPane.TOP);
		tbEstudante.setBounds(44, 55, 739, 431);
		add(tbEstudante);

		JPanel panel_4 = new JPanel();
		panel_4.setBackground(new Color(192, 192, 192));
		tbEstudante.addTab("Ver Registros", null, panel_4, null);
		panel_4.setLayout(null);

		tbEstudante.addChangeListener(new ChangeListener() {
			@Override
			public void stateChanged(ChangeEvent e) {
				int index = tbEstudante.getSelectedIndex();

				if (index == 0) {
					limparFiltros();
				}
			}
		});

		String[] colunasAlunos = { "Matrícula ID", "Nome Completo", "Email", "Celular", "CPF", "Polo", "Formação" };

		TabelaFactory.TabelaComponent tabelaComp = criarTabela.criarTabela(colunasAlunos, 21, 125, 690, 170);

		panel_4.add(tabelaComp.scrollPane);

		tableEstudantesVisualizar = tabelaComp.tabela;
		modeloTableEstudantesVisualizar = tabelaComp.modelo;
		sorter = tabelaComp.sorter;

		JButton btnAdicionarNovoAluno = new JButton("Adicionar Aluno");
		btnAdicionarNovoAluno.setFont(new Font("Segoe UI", Font.BOLD, 13));
		btnAdicionarNovoAluno.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				tbEstudante.setEnabledAt(1, true);
				tbEstudante.setSelectedIndex(1);

				tbEstudante.setEnabledAt(0, false);

				btnGravarRegistro.setVisible(true);
				btnModificarRegistro.setVisible(false);
				txtMatriculaId.setEditable(true);
				txtMatriculaId.setText("");
			}
		});
		btnAdicionarNovoAluno.setBounds(85, 316, 150, 30);
		panel_4.add(btnAdicionarNovoAluno);

		txtPesquisarNomeEstudante = new JTextField();
		txtPesquisarNomeEstudante.setFont(new Font("Dialog", Font.PLAIN, 17));
		txtPesquisarNomeEstudante.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {

				aplicarFiltros();
			}
		});
		txtPesquisarNomeEstudante.setBounds(77, 89, 479, 28);
		panel_4.add(txtPesquisarNomeEstudante);
		txtPesquisarNomeEstudante.setColumns(10);

		cbxFormacoesVisualizarEstudantes = new JComboBox();
		cbxFormacoesVisualizarEstudantes.setFont(new Font("Perpetua", Font.PLAIN, 17));
		cbxFormacoesVisualizarEstudantes.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {

				if (e.getStateChange() == ItemEvent.SELECTED) {
					aplicarFiltros();
				}
			}
		});
		cbxFormacoesVisualizarEstudantes.setBounds(77, 57, 479, 28);
		panel_4.add(cbxFormacoesVisualizarEstudantes);

		cbxPoloVisualizarEstudantes = new JComboBox();
		cbxPoloVisualizarEstudantes.setFont(new Font("Perpetua", Font.PLAIN, 17));
		cbxPoloVisualizarEstudantes.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {

				cbxFormacoesVisualizarEstudantes.removeAllItems();

				if (!cbxPoloVisualizarEstudantes.getSelectedItem().toString().equals("Todos")) {

					Campus campusSel = (Campus) cbxPoloVisualizarEstudantes.getSelectedItem();
					carregarCB.carregarCursos(cbxFormacoesVisualizarEstudantes, campusSel.getCodigoPolo(), true);

				} else {
					cbxFormacoesVisualizarEstudantes.addItem("Todos");
				}

				aplicarFiltros();
			}
		});
		cbxPoloVisualizarEstudantes.setBounds(77, 22, 479, 28);
		panel_4.add(cbxPoloVisualizarEstudantes);

		carregarCB.carregarCampus(cbxPoloVisualizarEstudantes, true);

		JLabel lblNewLabel = new JLabel("Polo:");
		lblNewLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblNewLabel.setBounds(23, 25, 72, 25);
		panel_4.add(lblNewLabel);

		JLabel lblNewLabel_3 = new JLabel("Cursos:");
		lblNewLabel_3.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblNewLabel_3.setBounds(23, 60, 44, 25);
		panel_4.add(lblNewLabel_3);

		JButton btnAlterarNovoAluno = new JButton("Alterar Aluno");
		btnAlterarNovoAluno.setFont(new Font("Segoe UI", Font.BOLD, 13));
		btnAlterarNovoAluno.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int linhaSelecionada = tableEstudantesVisualizar.getSelectedRow();

				if (linhaSelecionada == -1) {
					JOptionPane.showMessageDialog(null, "Selecione um aluno para alterar.");
					return;
				}

				try {
					// Correção: Validação caso o ID esteja nulo na tabela
					Object raObj = tableEstudantesVisualizar.getValueAt(linhaSelecionada, 0);
					if (raObj == null) {
						JOptionPane.showMessageDialog(null, "RA Inválido.");
						return;
					}
					
					long ra = Long.parseLong(raObj.toString());

					// Busca os dados completos do aluno no banco (corrigido do erro de refatoração do CLI)
					AlunoDAO dao = new AlunoDAO();
					Aluno aluno = dao.consultar(ra); 

					if (aluno == null) {
						JOptionPane.showMessageDialog(null, "Aluno não encontrado no banco de dados.");
						return;
					}

					tbEstudante.setEnabledAt(1, true);
					tbEstudante.setSelectedIndex(1);

					txtMatriculaId.setText(String.valueOf(aluno.getMatriculaId()));
					txtMatriculaId.setEditable(false);
					txtNomeCompleto.setText(aluno.getNomeEstudante());
					txtDataNascimentoExt.setText(aluno.getDataNascimento());
					txtRegistroCpf.setText(aluno.getRegistroCpf());
					txtTelefoneCel.setText(aluno.getTelefoneCelular());
					txtEnderecoEletronico.setText(aluno.getEnderecoEmail());
					txtCodigoPostal.setText(aluno.getCodigoPostal());
					txtLogradouroExt.setText(aluno.getLogradouro());
					txtNumeroResidencia.setText(String.valueOf(aluno.getNumeroResidencia()));
					cbxProvincia.setSelectedItem(aluno.getProvinciaEstado());
					cbxMunicipio.setSelectedItem(aluno.getMunicipio());
					txtSiglaUf.setText(aluno.getSiglaUf());
					int idCurso = aluno.getIdFormacao();

					tbEstudante.setEnabledAt(1, true);
					tbEstudante.setSelectedIndex(1);

					tbEstudante.setEnabledAt(0, false);

					CursoDAO cursoDAO = new CursoDAO();
					Curso cursoSelecionado = cursoDAO.consultar(idCurso);

					if (cursoSelecionado != null) {
						int idCampus = cursoSelecionado.getCodigoPolo();

						for (int i = 0; i < cbxPolo.getItemCount(); i++) {
							Object item = cbxPolo.getItemAt(i);
							if (item instanceof Campus) {
								Campus campusObj = (Campus) item;
								if (campusObj.getCodigoPolo() == idCampus) {
									cbxPolo.setSelectedIndex(i);
									break;
								}
							}
						}

						for (int i = 0; i < cbxFormacao.getItemCount(); i++) {
							Object item = cbxFormacao.getItemAt(i);
							if (item instanceof Curso) {
								Curso cursoObj = (Curso) item;
								if (cursoObj.getCodigoFormacao() == idCurso) {
									cbxFormacao.setSelectedIndex(i);
									break;
								}
							}
						}
					}

					btnGravarRegistro.setVisible(false);
					btnModificarRegistro.setVisible(true);

				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "Erro ao carregar dados do aluno: " + ex.getMessage());
					ex.printStackTrace();
				}

			}
		});
		btnAlterarNovoAluno.setBounds(280, 315, 150, 30);
		panel_4.add(btnAlterarNovoAluno);

		JButton btnExcluirNovoAluno = new JButton("Excluir Aluno");
		btnExcluirNovoAluno.setFont(new Font("Segoe UI", Font.BOLD, 13));
		btnExcluirNovoAluno.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				aluno = new Aluno();

				int linhaSelecionada = tableEstudantesVisualizar.getSelectedRow();

				if (linhaSelecionada == -1) {
					JOptionPane.showMessageDialog(null, "Selecione um aluno para excluir.");
					return;
				}

				int confirmacao = JOptionPane.showConfirmDialog(null, "Tem certeza que deseja excluir este aluno?",
						"Confirmação", JOptionPane.YES_NO_OPTION);

				if (confirmacao != JOptionPane.YES_OPTION)
					return;
				;

				long ra = Long.parseLong(tableEstudantesVisualizar.getValueAt(linhaSelecionada, 0).toString());

				try {
					dao = new AlunoDAO();
					aluno = new Aluno();
					aluno.setMatriculaId(ra);
					dao.excluirCompleto(ra);
					JOptionPane.showMessageDialog(null, "Excluído com sucesso!");

					carregarTabelaAlunos();

				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Erro ao excluir: " + e1.getMessage());
				}

			}
		});
		btnExcluirNovoAluno.setBounds(475, 315, 150, 30);
		panel_4.add(btnExcluirNovoAluno);

		JLabel lblNewLabel_8 = new JLabel("Nome:");
		lblNewLabel_8.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblNewLabel_8.setBounds(23, 92, 44, 25);
		panel_4.add(lblNewLabel_8);

		JButton btnLimparFiltros = new JButton("Limpar Filtros");
		btnLimparFiltros.setFont(new Font("Segoe UI", Font.BOLD, 13));
		btnLimparFiltros.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				cbxPoloVisualizarEstudantes.setSelectedIndex(0);

				cbxFormacoesVisualizarEstudantes.setSelectedIndex(0);

				txtPesquisarNomeEstudante.setText("");

				aplicarFiltros();
			}
		});
		btnLimparFiltros.setBounds(280, 355, 150, 30);
		panel_4.add(btnLimparFiltros);

		JButton btnNotasFaltas = new JButton("Notas/Faltas");
		btnNotasFaltas.setFont(new Font("Segoe UI", Font.BOLD, 13));
		btnNotasFaltas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				int linha = tableEstudantesVisualizar.getSelectedRow();

				if (linha == -1) {
					JOptionPane.showMessageDialog(null, "Selecione um aluno primeiro!");
					return;
				}

				// Correção de NPE
				Object raObj = tableEstudantesVisualizar.getValueAt(linha, 0);
				Object nomeObj = tableEstudantesVisualizar.getValueAt(linha, 1);
				Object campusObj = tableEstudantesVisualizar.getValueAt(linha, 5);
				Object cursoObj = tableEstudantesVisualizar.getValueAt(linha, 6);

				String ra = raObj != null ? raObj.toString() : "";
				String nome = nomeObj != null ? nomeObj.toString() : "";
				String campus = campusObj != null ? campusObj.toString() : "";
				String curso = cursoObj != null ? cursoObj.toString() : "";

				txtMatriculaIdAvaliacoes.setText(ra);
				txtNomeCompletoAvaliacoes.setText(nome);
				txtNomePoloAvaliacoes.setText(campus);
				txtNomeFormacaoAvaliacoes.setText(curso);

				tbEstudante.setEnabledAt(3, true);
				tbEstudante.setSelectedIndex(3);

				tbEstudante.setEnabledAt(0, false);

				if(!ra.isEmpty()) {
					carregarCB.carregarDisciplinasPorAluno(cbxMateriasAvaliacao, ra);
				}
			}
		});
		btnNotasFaltas.setBounds(85, 355, 150, 30);
		panel_4.add(btnNotasFaltas);

		JButton btnCriarBoletim = new JButton("Gerar Boletim");
		btnCriarBoletim.setFont(new Font("Segoe UI", Font.BOLD, 13));
		btnCriarBoletim.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				int linha = tableEstudantesVisualizar.getSelectedRow();

				if (linha == -1) {
					JOptionPane.showMessageDialog(null, "Selecione um aluno primeiro!");
					return;
				}

				long raAluno = Long.parseLong(tableEstudantesVisualizar.getValueAt(linha, 0).toString());

				try {
					BoletimService boletimService = new BoletimService();
					String html = boletimService.gerarBoletimHtml(raAluno);
					editorDocumentoBoletim.setText(html);

					tbEstudante.setEnabledAt(4, true);
					tbEstudante.setSelectedIndex(4);
					editorDocumentoBoletim.setText(html);

					tbEstudante.setEnabledAt(4, true);

					tbEstudante.setSelectedIndex(4);

					tbEstudante.setEnabledAt(0, false);

				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "Erro ao gerar boletim: " + ex.getMessage());
					ex.printStackTrace();
				}

			}
		});
		btnCriarBoletim.setBounds(475, 355, 150, 30);
		panel_4.add(btnCriarBoletim);

		carregarTabelaAlunos();

		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 128, 128));
		tbEstudante.addTab("Dados Pessoais", null, panel, null);
		panel.setLayout(null);

		tbEstudante.setEnabledAt(1, false);

		JLabel lblRAAluno = new JLabel("RA:");
		lblRAAluno.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		lblRAAluno.setBounds(119, 33, 46, 25);
		panel.add(lblRAAluno);

		txtMatriculaId = new JFormattedTextField();
		
		AplicarMascaras.aplicar(txtMatriculaId, "RA");
		txtMatriculaId.setFont(new Font("Perpetua", Font.PLAIN, 14));
		txtMatriculaId.setBounds(149, 33, 259, 26);
		panel.add(txtMatriculaId);
		txtMatriculaId.setColumns(10);

		JLabel lblDataDeNascimentoAluno = new JLabel("Data de Nascimento:");
		lblDataDeNascimentoAluno.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		lblDataDeNascimentoAluno.setBounds(430, 35, 137, 25);
		panel.add(lblDataDeNascimentoAluno);

		JLabel lblNomeAluno = new JLabel("Nome Completo:");
		lblNomeAluno.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		lblNomeAluno.setBounds(34, 87, 109, 25);
		panel.add(lblNomeAluno);

		txtNomeCompleto = new JTextField();

		txtNomeCompleto.setColumns(10);
		txtNomeCompleto.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		txtNomeCompleto.setBounds(149, 86, 259, 26);
		panel.add(txtNomeCompleto);

		JLabel lblCpfAluno = new JLabel("CPF:");
		lblCpfAluno.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		lblCpfAluno.setBounds(447, 87, 33, 25);
		panel.add(lblCpfAluno);

		JLabel lblCelularAluno = new JLabel("Telefone:");
		lblCelularAluno.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		lblCelularAluno.setBounds(418, 135, 72, 25);
		panel.add(lblCelularAluno);

		JLabel lblEmailAluno = new JLabel("Email:");
		lblEmailAluno.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		lblEmailAluno.setBounds(103, 134, 56, 25);
		panel.add(lblEmailAluno);

		JLabel lblEnderecoAluno = new JLabel("Logradouro:");
		lblEnderecoAluno.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		lblEnderecoAluno.setBounds(60, 235, 83, 25);
		panel.add(lblEnderecoAluno);

		txtEnderecoEletronico = new JTextField();
		txtEnderecoEletronico.setColumns(10);
		txtEnderecoEletronico.setFont(new Font("Perpetua", Font.PLAIN, 14));
		txtEnderecoEletronico.setBounds(149, 135, 259, 25);
		panel.add(txtEnderecoEletronico);

		txtLogradouroExt = new JTextField();
		txtLogradouroExt.setFont(new Font("Dialog", Font.PLAIN, 14));
		txtLogradouroExt.setColumns(10);
		txtLogradouroExt.setBounds(149, 235, 259, 26);
		panel.add(txtLogradouroExt);

		JLabel lblCidadeAluno = new JLabel("Município:");
		lblCidadeAluno.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		lblCidadeAluno.setBounds(343, 285, 72, 25);
		panel.add(lblCidadeAluno);

		JLabel lblUfAluno = new JLabel("UF:");
		lblUfAluno.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		lblUfAluno.setBounds(511, 233, 44, 25);
		panel.add(lblUfAluno);

		txtDataNascimentoExt = new JFormattedTextField();
		txtDataNascimentoExt.setFont(new Font("Perpetua", Font.PLAIN, 14));
		txtDataNascimentoExt.setBounds(565, 33, 115, 26);
		panel.add(txtDataNascimentoExt);

		AplicarMascaras.aplicar(txtDataNascimentoExt, "DATA");

		txtRegistroCpf = new JFormattedTextField();
		txtRegistroCpf.setFont(new Font("Perpetua", Font.PLAIN, 14));
		txtRegistroCpf.setBounds(482, 86, 198, 26);
		panel.add(txtRegistroCpf);

		AplicarMascaras.aplicar(txtRegistroCpf, "CPF");
		
		txtTelefoneCel = new JFormattedTextField();
		txtTelefoneCel.setFont(new Font("Perpetua", Font.PLAIN, 14));
		txtTelefoneCel.setBounds(482, 133, 198, 26);
		panel.add(txtTelefoneCel);

		AplicarMascaras.aplicar(txtTelefoneCel, "TELEFONE");

		JLabel lblEstadoAluno = new JLabel("Estado:");
		lblEstadoAluno.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		lblEstadoAluno.setBounds(87, 285, 72, 25);
		panel.add(lblEstadoAluno);

		cbxMunicipio = new JComboBox();
		cbxMunicipio.setFont(new Font("Perpetua", Font.PLAIN, 14));
		cbxMunicipio.setBounds(418, 285, 262, 26);
		panel.add(cbxMunicipio);

		cbxProvincia = new JComboBox();
		cbxProvincia.setFont(new Font("Dialog", Font.PLAIN, 14));

		// Adicionei os estados manualmente na ComboBox para evitar chamar a API
		cbxProvincia.setModel(new DefaultComboBoxModel(new String[] { "Selecione uma opção:", "Acre", "Alagoas", "Amapá",
				"Amazonas", "Bahia", "Ceará", "Distrito Federal", "Espírito Santo", "Goiás", "Maranhão",
				"Mato Grosso do Sul", "Mato Grosso", "Minas Gerais", "Pará", "Paraíba", "Paraná", "Pernambuco", "Piauí",
				"Rio de Janeiro", "Rio Grande do Norte", "Rio Grande do Sul", "Rondônia", "Roraima", "Santa Catarina",
				"São Paulo", "Sergipe", "Tocantins" }));
		cbxProvincia.addItemListener(new ItemListener() {

			public void itemStateChanged(ItemEvent e) {

				// Classe que tem os métodos para buscar na API
				BuscaPorAPI buscaApi = new BuscaPorAPI();

				if (e.getStateChange() == ItemEvent.SELECTED) {

					String estadoSelecionado = e.getItem().toString();

					if (!estadoSelecionado.equals("Selecione uma Opção:")) {
						try {

							txtSiglaUf.setText(buscaApi.buscarSiglaPorEstado(estadoSelecionado));

							cbxMunicipio.removeAllItems();

							cbxMunicipio.setModel(new DefaultComboBoxModel(
									buscaApi.buscarCidadesPorSigla(txtSiglaUf.getText()).toArray()));
						} catch (Exception ex) {

							ex.printStackTrace();
						}
					}
				}
			}
		});

		cbxProvincia.setBounds(149, 285, 184, 26);
		panel.add(cbxProvincia);

		txtSiglaUf = new JTextField();
		txtSiglaUf.setFont(new Font("Perpetua", Font.PLAIN, 14));
		txtSiglaUf.setEditable(false);
		txtSiglaUf.setBounds(537, 233, 143, 26);
		panel.add(txtSiglaUf);
		txtSiglaUf.setColumns(10);

		JLabel lblCepAluno = new JLabel("CEP:");
		lblCepAluno.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		lblCepAluno.setBounds(107, 185, 36, 25);
		panel.add(lblCepAluno);

		txtCodigoPostal = new JFormattedTextField();
		txtCodigoPostal.setFont(new Font("Perpetua", Font.PLAIN, 14));
		txtCodigoPostal.setBounds(149, 185, 259, 26);
		panel.add(txtCodigoPostal);

		AplicarMascaras.aplicar(txtCodigoPostal, "CEP");

		JButton btnBuscarCep = new JButton("BUSCAR");
		btnBuscarCep.setFont(new Font("Segoe UI", Font.PLAIN, 14));

		btnBuscarCep.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				// Classe que tem os métodos para buscar na API
				BuscaPorAPI buscaApi = new BuscaPorAPI();

				// Classe para representar o Endereço na busca por API
				Endereco endereco = new Endereco();

				try {
					String cepDigitado = txtCodigoPostal.getText().replace("-", "").trim();

					if (!validarCampos.cep(txtCodigoPostal.getText()))
						return;

					endereco = buscaApi.buscarEnderecoPorCEP(cepDigitado);

					if (endereco == null) {
						JOptionPane.showMessageDialog(null, "CEP não encontrado. Verifique e tente novamente.");
						return;
					}

					// Popular os campos com o endereço retornado (Correção dos métodos enable)
					txtLogradouroExt.setText(endereco.getLogradouro() + " - " + endereco.getBairro());
					txtLogradouroExt.setEnabled(false); 
					txtSiglaUf.setText(endereco.getSiglaUf());
					cbxProvincia.setSelectedItem(endereco.getProvinciaEstado());
					cbxProvincia.setEnabled(false); 
					cbxMunicipio.setSelectedItem(endereco.getMunicipio());
					cbxMunicipio.setEnabled(false);
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "Erro ao buscar o CEP: " + ex.getMessage());
				}
			}
		});

		btnBuscarCep.setBounds(418, 185, 83, 25);
		panel.add(btnBuscarCep);

		JLabel lblNumeroAluno = new JLabel("Nº:");
		lblNumeroAluno.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		lblNumeroAluno.setBounds(511, 185, 72, 25);
		panel.add(lblNumeroAluno);

		txtNumeroResidencia = new JTextField();
		txtNumeroResidencia.setFont(new Font("Perpetua", Font.PLAIN, 14));
		txtNumeroResidencia.setColumns(10);
		txtNumeroResidencia.setBounds(537, 184, 143, 26);
		panel.add(txtNumeroResidencia);

		btnGravarEstudante = new JButton("Gravar");
		btnGravarEstudante.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		btnGravarEstudante.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				aluno = new Aluno();

				if (!validarCampos.campoVazio(txtMatriculaId, "Matrícula ID"))
					return;
				if (!validarCampos.campoVazio(txtNomeCompleto, "Nome Completo"))
					return;
				if (!validarCampos.campoVazio(txtTelefoneCel, "Celular"))
					return;
				if (!validarCampos.campoVazio(txtRegistroCpf, "CPF"))
					return;
				if (!validarCampos.campoVazio(txtEnderecoEletronico, "Email"))
					return;
				if (!validarCampos.campoVazio(txtLogradouroExt, "Logradouro"))
					return;
				if (!validarCampos.campoVazio(txtNumeroResidencia, "Nº"))
					return;
				if (!validarCampos.campoVazio(txtCodigoPostal, "CEP"))
					return;
				if (!validarCampos.campoVazio(txtDataNascimentoExt, "Data Nascimento"))
					return;
				if (!validarCampos.campoVazio(txtSiglaUf, "UF"))
					return;
				if (cbxMunicipio.getSelectedIndex() == -1) {
					JOptionPane.showMessageDialog(null, "Selecione a cidade.");
					return;
				}
				if (cbxProvincia.getSelectedIndex() == -1) {
					JOptionPane.showMessageDialog(null, "Selecione o estado.");
					return;
				}

				if (!validarCampos.celular(txtTelefoneCel.getText()))
					return;
				if (!validarCampos.data(txtDataNascimentoExt.getText()))
					return;
				if (!validarCampos.cpf(txtRegistroCpf.getText()))
					return;
				if (!validarCampos.nome(txtNomeCompleto.getText()))
					return;

				try {
					String raTexto = txtMatriculaId.getText().replace("_", "").trim();
					aluno.setMatriculaId(Long.parseLong(raTexto));
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null, "RA Inválido. Digite apenas números.");
					return;
				}

				aluno.setNomeEstudante(txtNomeCompleto.getText());
				aluno.setTelefoneCelular(txtTelefoneCel.getText());
				aluno.setDataNascimento(txtDataNascimentoExt.getText());
				aluno.setRegistroCpf(txtRegistroCpf.getText());
				aluno.setEnderecoEmail(txtEnderecoEletronico.getText());
				aluno.setLogradouro(txtLogradouroExt.getText());
				aluno.setNumeroResidencia(Integer.parseInt(txtNumeroResidencia.getText()));
				aluno.setCodigoPostal(txtCodigoPostal.getText());
				aluno.setMunicipio(cbxMunicipio.getSelectedItem().toString());
				aluno.setProvinciaEstado(cbxProvincia.getSelectedItem().toString());
				aluno.setSiglaUf(txtSiglaUf.getText());
				aluno.setNumeroResidencia(Integer.parseInt(txtNumeroResidencia.getText()));
				
				// O usuário digita "19/05/2026", o banco precisa de "2026-05-19"
				String dataDigitada = txtDataNascimentoExt.getText();
				String dataConvertida = dataDigitada.substring(6, 10) + "-" + 
				                        dataDigitada.substring(3, 5) + "-" + 
				                        dataDigitada.substring(0, 2);

				aluno.setDataNascimento(dataConvertida);
				
				try {

					JOptionPane.showMessageDialog(null, "Dados Pessoais Salvos! Agora Escolha o Curso: ");

					tbEstudante.setEnabledAt(2, true);
					tbEstudante.setSelectedIndex(2);

					tbEstudante.setEnabledAt(1, false);

				} catch (Exception erro) {

					JOptionPane.showMessageDialog(null, "Aconteceu erro: " + erro.getMessage());
				}
			}
		});
		btnGravarEstudante.setBounds(145, 340, 102, 38);
		panel.add(btnGravarEstudante);

		JButton btnLimparAluno = new JButton("Limpar");
		btnLimparAluno.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		btnLimparAluno.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtMatriculaId.setText("");
				txtNomeCompleto.setText("");
				txtTelefoneCel.setText("");
				txtDataNascimentoExt.setText("");
				txtRegistroCpf.setText("");
				txtEnderecoEletronico.setText("");
				txtLogradouroExt.setText("");
				txtNumeroResidencia.setText("");
				txtCodigoPostal.setText("");
				cbxMunicipio.setSelectedIndex(-1);
				cbxProvincia.setSelectedIndex(-1);
				txtSiglaUf.setText("");
			}
		});
		btnLimparAluno.setBounds(305, 340, 102, 38);
		panel.add(btnLimparAluno);

		JButton btnVoltar = new JButton("Voltar");
		btnVoltar.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		btnVoltar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				tbEstudante.setEnabledAt(0, true);
				tbEstudante.setSelectedIndex(0);

				tbEstudante.setEnabledAt(1, false);
				txtMatriculaId.setEditable(true);
				txtMatriculaId.setText("");
				txtNomeCompleto.setText("");
				txtTelefoneCel.setText("");
				txtDataNascimentoExt.setText("");
				txtRegistroCpf.setText("");
				txtEnderecoEletronico.setText("");
				txtLogradouroExt.setText("");
				txtNumeroResidencia.setText("");
				txtCodigoPostal.setText("");
				cbxMunicipio.setSelectedIndex(-1);
				cbxProvincia.setSelectedIndex(-1);
				txtSiglaUf.setText("");
			}
		});
		btnVoltar.setBounds(465, 340, 102, 38);
		panel.add(btnVoltar);
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(new Color(255, 128, 128));
		tbEstudante.addTab("Curso", null, panel_1, null);
		panel_1.setLayout(null);

		tbEstudante.setEnabledAt(2, false);

		JLabel lblNewLabel_1 = new JLabel("Disciplina:");
		lblNewLabel_1.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblNewLabel_1.setBounds(97, 55, 63, 25);
		panel_1.add(lblNewLabel_1);

		JLabel lblNewLabel_2 = new JLabel("Polo:");
		lblNewLabel_2.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblNewLabel_2.setBounds(97, 20, 72, 25);
		panel_1.add(lblNewLabel_2);

		JComboBox cbSemestreCursos = new JComboBox();
		cbSemestreCursos.setBounds(159, 91, 479, 23);
		panel_1.add(cbSemestreCursos);

		cbSemestreCursos.addItemListener(new ItemListener() {
			@Override
			public void itemStateChanged(ItemEvent e) {
				if (e.getStateChange() != ItemEvent.SELECTED)
					return;
				if (cbxFormacao.getSelectedIndex() <= 0)
					return;

				int selectedIndex = cbSemestreCursos.getSelectedIndex();
				if (selectedIndex == 0) {
					carregarTabelaDisciplinasDoCurso(idCursoSelecionado);
					return;
				}

				String semestreStr = cbSemestreCursos.getSelectedItem().toString();
				try {
					int semestre = Integer.parseInt(semestreStr.replaceAll("\\D+", ""));
					carregarTabelaDisciplinasDoCursoESemestre(idCursoSelecionado, semestre);
				} catch (NumberFormatException ex) {
					System.out.println("Erro ao converter semestre: " + ex.getMessage());
				}
			}
		});

		JList list = new JList();
		list.setBounds(138, 59, 137, 0);
		panel_1.add(list);

		cbxFormacao = new JComboBox();
		cbxFormacao.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {
				if (e.getStateChange() == ItemEvent.SELECTED && cbxFormacao.getSelectedIndex() > 0) {

					Curso curso = (Curso) cbxFormacao.getSelectedItem();
					idCursoSelecionado = curso.getCodigoFormacao();

					cbSemestreCursos.removeAllItems();

					int totalSemestres = curso.getQuantidadeSemestres();
					cbSemestreCursos.addItem("Todos");

					for (int i = 1; i <= totalSemestres; i++) {
						cbSemestreCursos.addItem(String.valueOf(i));
					}
					cbSemestreCursos.setSelectedIndex(0);

					carregarTabelaDisciplinasDoCurso(idCursoSelecionado);
				}
			}
		});
		cbxFormacao.setBounds(159, 56, 479, 23);
		panel_1.add(cbxFormacao);

		cbxPolo = new JComboBox();
		cbxPolo.addItemListener(new ItemListener() {

			public void itemStateChanged(ItemEvent e) {

				if (e.getStateChange() == ItemEvent.SELECTED) {

					if (cbxPolo.getSelectedIndex() == 0) {
						cbxFormacao.removeAllItems();
						cbxFormacao.addItem("Selecione uma opção");
						cbxFormacao.setSelectedIndex(0);
						return;
					}

					Campus campusSelecionado = (Campus) cbxPolo.getSelectedItem();
					if (campusSelecionado != null) {
						carregarCB.carregarCursos(cbxFormacao, campusSelecionado.getCodigoPolo(), false);
					}
				}

			}
		});
		cbxPolo.setBounds(159, 21, 479, 23);
		panel_1.add(cbxPolo);

		carregarCB.carregarCampus(cbxPolo, false);

		String[] colunas = { "Selecionar", "ID", "Matéria", "Semestre", "ID" };

		TabelaFactory.TabelaComponent tabelaDisciplinasComp = criarTabela.criarTabela(colunas, 21, 125, 690, 170);

		panel_1.add(tabelaDisciplinasComp.scrollPane);

		tableMaterias = tabelaDisciplinasComp.tabela;
		modeloTableMaterias = tabelaDisciplinasComp.modelo;
		TableRowSorter<DefaultTableModel> sorterDisciplinas = tabelaDisciplinasComp.sorter;

		tableMaterias.getColumnModel().getColumn(0)
				.setCellEditor(new javax.swing.DefaultCellEditor(new javax.swing.JCheckBox()));
		tableMaterias.getColumnModel().getColumn(0)
				.setCellRenderer(tableMaterias.getDefaultRenderer(Boolean.class));
		
		tableMaterias.getColumnModel().getColumn(4).setMinWidth(0);
		tableMaterias.getColumnModel().getColumn(4).setMaxWidth(0);
		tableMaterias.getColumnModel().getColumn(4).setWidth(0);
		tableMaterias.getColumnModel().getColumn(4).setPreferredWidth(0);

		btnGravarRegistro = new JButton("Gravar");
		btnGravarRegistro.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		btnGravarRegistro.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {
				if (cbxPolo.getSelectedIndex() == 0) {
					JOptionPane.showMessageDialog(null, "Selecione um campus.");
					return;
				}
				if (cbxFormacao.getSelectedIndex() == 0) {
					JOptionPane.showMessageDialog(null, "Selecione um curso.");
					return;
				}

				Curso cursoSelecionado = (Curso) cbxFormacao.getSelectedItem();
				aluno.setIdFormacao(cursoSelecionado.getCodigoFormacao());

				try {
					dao = new AlunoDAO();
					dao.salvar(aluno);

					AlunoDisciplinaDAO adDAO = new AlunoDisciplinaDAO();
					AlunoNotaFaltaDAO nfDAO = new AlunoNotaFaltaDAO();

					int linhas = modeloTableMaterias.getRowCount();

					for (int i = 0; i < linhas; i++) {
						Boolean selecionado = (Boolean) modeloTableMaterias.getValueAt(i, 0);
						if (Boolean.TRUE.equals(selecionado)) {
							int idCursoDisciplina = Integer.parseInt(modeloTableMaterias.getValueAt(i, 4).toString());
							int idDisciplina = Integer.parseInt(modeloTableMaterias.getValueAt(i, 1).toString());

							adDAO.salvar(aluno.getMatriculaId(), idCursoDisciplina);

							Integer idAlunoDisciplina = adDAO.buscarIdPorAlunoECursoDisciplina(aluno.getMatriculaId(),
									idCursoDisciplina);
							if (idAlunoDisciplina == null) {
								idAlunoDisciplina = adDAO.buscarIdAlunoDisciplina(aluno.getMatriculaId(), idDisciplina);
							}

							if (idAlunoDisciplina != null) {
								nfDAO.salvarNotaInicial(idAlunoDisciplina);
							} else {
								System.err.println(
										"Atenção: Não foi possível obter o ID da relação Aluno-Disciplina após a inserção para o CursoDisciplina: "
												+ idCursoDisciplina);
							}
						}
					}

					JOptionPane.showMessageDialog(null, "Aluno e disciplinas cadastrados com sucesso!");
					carregarTabelaAlunos();
					tbEstudante.setEnabledAt(0, true);
					tbEstudante.setSelectedIndex(0);
					tbEstudante.setEnabledAt(2, false);

				} catch (Exception erro) {
					JOptionPane.showMessageDialog(null, "Erro ao salvar aluno: " + erro.getMessage());
					erro.printStackTrace();
				}
			}

		});
		btnGravarRegistro.setBounds(173, 320, 137, 60);
		panel_1.add(btnGravarRegistro);

		JButton btnVoltar_1 = new JButton("Voltar");
		btnVoltar_1.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		btnVoltar_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				tbEstudante.setEnabledAt(1, true); 
				tbEstudante.setSelectedIndex(1); 

				tbEstudante.setEnabledAt(2, false); 

				cbxPolo.setSelectedIndex(-1);
				cbxFormacao.setSelectedIndex(-1);
				cbSemestreCursos.setSelectedIndex(-1);
			}
		});
		btnVoltar_1.setBounds(410, 320, 130, 60);
		panel_1.add(btnVoltar_1);

		btnModificarRegistro = new JButton("Modificar");
		btnModificarRegistro.setBounds(173, 320, 137, 60);
		panel_1.add(btnModificarRegistro);
		btnModificarRegistro.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (cbxPolo.getSelectedIndex() == 0) {
					JOptionPane.showMessageDialog(null, "Selecione um campus.");
					return;
				}
				if (cbxFormacao.getSelectedIndex() == 0) {
					JOptionPane.showMessageDialog(null, "Selecione um curso.");
					return;
				}

				Curso cursoSelecionado = (Curso) cbxFormacao.getSelectedItem();
				aluno.setIdFormacao(cursoSelecionado.getCodigoFormacao());

				try {
					AlunoDAO alunoDAO = new AlunoDAO();
					alunoDAO.alterar(aluno);

					AlunoDisciplinaDAO adDAO = new AlunoDisciplinaDAO();
					AlunoNotaFaltaDAO nfDAO = new AlunoNotaFaltaDAO();

					nfDAO.excluirPorAluno(aluno.getMatriculaId()); 
					adDAO.excluirPorRaAluno(aluno.getMatriculaId()); 

					int linhas = modeloTableMaterias.getRowCount();
					for (int i = 0; i < linhas; i++) {
						Boolean selecionado = (Boolean) modeloTableMaterias.getValueAt(i, 0);
						if (Boolean.TRUE.equals(selecionado)) {
							int idCursoDisciplina = Integer.parseInt(modeloTableMaterias.getValueAt(i, 4).toString());

							Integer idAlunoDisciplina = adDAO.alterarAlunoDisciplina(aluno.getMatriculaId(), idCursoDisciplina);

							if (idAlunoDisciplina != null) {
								nfDAO.salvarNotaInicial(idAlunoDisciplina);
							} else {
								System.err.println(
										"Atenção: Não foi possível obter o ID da relação Aluno-Disciplina após a inserção para o CursoDisciplina: "
												+ idCursoDisciplina);
							}
						}
					}

					JOptionPane.showMessageDialog(null, "Aluno e disciplinas alteradas com sucesso!");
					carregarTabelaAlunos();
					tbEstudante.setEnabledAt(0, true);
					tbEstudante.setSelectedIndex(0);
					tbEstudante.setEnabledAt(2, false);

				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "Erro ao alterar aluno: " + ex.getMessage(), "Erro",
							JOptionPane.ERROR_MESSAGE);
					ex.printStackTrace();
				}
			}

		});

		JLabel lblNewLabel_9 = new JLabel("Semestre:");
		lblNewLabel_9.setFont(new Font("Segoe UI", Font.PLAIN, 12));
		lblNewLabel_9.setBounds(97, 90, 57, 25);
		panel_1.add(lblNewLabel_9);

		JPanel panel_2 = new JPanel();
		panel_2.setBackground(new Color(255, 128, 128));
		tbEstudante.addTab("Avaliações e Ausências", null, panel_2, null);
		panel_2.setLayout(null);

		tbEstudante.setEnabledAt(3, false); 

		JLabel lblNewLabel_4 = new JLabel("ID:");
		lblNewLabel_4.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		lblNewLabel_4.setBounds(576, 56, 24, 25);
		panel_2.add(lblNewLabel_4);

		txtMatriculaIdAvaliacoes = new JTextField();
		txtMatriculaIdAvaliacoes.setEnabled(false);
		txtMatriculaIdAvaliacoes.setBounds(610, 57, 91, 26);
		panel_2.add(txtMatriculaIdAvaliacoes);
		txtMatriculaIdAvaliacoes.setColumns(10);

		JLabel lblNewLabel_5_1 = new JLabel("A1:");
		lblNewLabel_5_1.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		lblNewLabel_5_1.setBounds(209, 245, 80, 25);
		panel_2.add(lblNewLabel_5_1);

		JLabel lblNewLabel_5_2 = new JLabel("Ausências:");
		lblNewLabel_5_2.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		lblNewLabel_5_2.setBounds(531, 192, 80, 25);
		panel_2.add(lblNewLabel_5_2);

		txtAusencias = new JTextField();
		txtAusencias.setColumns(10);
		txtAusencias.setBounds(610, 192, 91, 26);
		panel_2.add(txtAusencias);

		JLabel lblNewLabel_5_3 = new JLabel("Disciplina:");
		lblNewLabel_5_3.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNewLabel_5_3.setBounds(82, 192, 78, 30);
		panel_2.add(lblNewLabel_5_3);

		cbxMateriasAvaliacao = new JComboBox();
		cbxMateriasAvaliacao.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {

				if (e.getStateChange() == ItemEvent.SELECTED && cbxMateriasAvaliacao.getSelectedIndex() >= 0) {

					if (cbxMateriasAvaliacao.getSelectedIndex() == 0) {
						txtAvaliacao1.setText("");
						txtAvaliacao2.setText("");
						txtAusencias.setText("");
						return;
					}

					try {
						CursoDisciplina disc = (CursoDisciplina) cbxMateriasAvaliacao.getSelectedItem();

						AlunoDisciplinaDAO adDAO = new AlunoDisciplinaDAO();
						long ra = Long.parseLong(txtMatriculaIdAvaliacoes.getText());
						Integer idAlunoDisciplina = adDAO.buscarIdAlunoDisciplina(ra, disc.getMateria().getCodigoMateria());

						if (idAlunoDisciplina == null) {
							txtAvaliacao1.setText("");
							txtAvaliacao2.setText("");
							txtAusencias.setText("");
							return;
						}

						AlunoNotaFaltaDAO nfDAO = new AlunoNotaFaltaDAO();

						AlunoNotaFalta dados = nfDAO.buscarNotasFaltas(idAlunoDisciplina);

						txtAvaliacao1.setText(String.valueOf(dados.getAvaliacao1()));
						txtAvaliacao2.setText(String.valueOf(dados.getAvaliacao2()));
						txtAusencias.setText(String.valueOf(dados.getQuantidadeAusencias()));

					} catch (Exception ex) {
						JOptionPane.showMessageDialog(null, "Erro ao carregar notas: " + ex.getMessage());
					}
				}
			}
		});
		cbxMateriasAvaliacao.setBounds(153, 192, 328, 25);
		panel_2.add(cbxMateriasAvaliacao);

		txtNomeCompletoAvaliacoes = new JTextField();
		txtNomeCompletoAvaliacoes.setFont(new Font("Dialog", Font.PLAIN, 13));
		txtNomeCompletoAvaliacoes.setEditable(false);
		txtNomeCompletoAvaliacoes.setEnabled(false);
		txtNomeCompletoAvaliacoes.setBounds(153, 57, 295, 35);
		panel_2.add(txtNomeCompletoAvaliacoes);
		txtNomeCompletoAvaliacoes.setColumns(10);

		JButton btnAlterarNF = new JButton("Alterar Notas e Faltas");
		btnAlterarNF.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		btnAlterarNF.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				try {
					if (cbxMateriasAvaliacao.getSelectedIndex() <= 0) {
						JOptionPane.showMessageDialog(null, "Selecione uma disciplina!");
						return;
					}

					if (Double.parseDouble(txtAvaliacao1.getText()) < 0 || Double.parseDouble(txtAvaliacao1.getText()) > 10
							|| Double.parseDouble(txtAvaliacao2.getText()) < 0
							|| Double.parseDouble(txtAvaliacao2.getText()) > 10) {
						JOptionPane.showMessageDialog(null, "Notas inválidas!");
						return;
					}
					
					if(Integer.parseInt(txtAusencias.getText()) < 0) {
						JOptionPane.showMessageDialog(null, "Faltas inválidas!");
						return;
					}
					
					long ra = Long.parseLong(txtMatriculaIdAvaliacoes.getText());
					CursoDisciplina disc = (CursoDisciplina) cbxMateriasAvaliacao.getSelectedItem();

					AlunoDisciplinaDAO adDAO = new AlunoDisciplinaDAO();
					Integer idAlunoDisciplina = adDAO.buscarIdAlunoDisciplina(ra, disc.getMateria().getCodigoMateria());

					if (idAlunoDisciplina == null) {
						JOptionPane.showMessageDialog(null, "Erro: relação aluno-disciplina não encontrada!");
						return;
					}

					Double nota1 = txtAvaliacao1.getText().isEmpty() ? null : Double.parseDouble(txtAvaliacao1.getText());
					Double nota2 = txtAvaliacao2.getText().isEmpty() ? null : Double.parseDouble(txtAvaliacao2.getText());
					Integer faltas = txtAusencias.getText().isEmpty() ? 0 : Integer.parseInt(txtAusencias.getText());

					AlunoNotaFaltaDAO nfDAO = new AlunoNotaFaltaDAO();
					nfDAO.atualizarNotasFaltas(idAlunoDisciplina, nota1, nota2, faltas);

					tbEstudante.setEnabledAt(0, true);
					tbEstudante.setSelectedIndex(0);

					tbEstudante.setEnabledAt(3, false); 

					JOptionPane.showMessageDialog(null, "Notas e faltas atualizadas com sucesso!");

				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "Erro ao salvar: " + ex.getMessage());
				}
			}
		});
		btnAlterarNF.setBounds(80, 300, 255, 60);
		panel_2.add(btnAlterarNF);

		JButton btnVoltarNotaseFaltas = new JButton("Voltar");
		btnVoltarNotaseFaltas.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		btnVoltarNotaseFaltas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				tbEstudante.setEnabledAt(0, true); 
				tbEstudante.setSelectedIndex(0); 

				tbEstudante.setEnabledAt(3, false); 

			}
		});
		btnVoltarNotaseFaltas.setBounds(390, 300, 255, 60);
		panel_2.add(btnVoltarNotaseFaltas);

		JLabel lblNewLabel_10 = new JLabel("Nome:");
		lblNewLabel_10.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		lblNewLabel_10.setBounds(82, 57, 120, 25);
		panel_2.add(lblNewLabel_10);

		JLabel lblNewLabel_11 = new JLabel("Polo:");
		lblNewLabel_11.setFont(new Font("Segoe Ui", Font.PLAIN, 14));
		lblNewLabel_11.setBounds(82, 102, 118, 25);
		panel_2.add(lblNewLabel_11);

		txtNomePoloAvaliacoes = new JTextField();
		txtNomePoloAvaliacoes.setEnabled(false);
		txtNomePoloAvaliacoes.setFont(new Font("Dialog", Font.PLAIN, 15));
		txtNomePoloAvaliacoes.setBounds(153, 102, 295, 35);
		panel_2.add(txtNomePoloAvaliacoes);
		txtNomePoloAvaliacoes.setColumns(10);

		txtAvaliacao1 = new JTextField();
		txtAvaliacao1.setBounds(239, 246, 96, 26);
		panel_2.add(txtAvaliacao1);
		txtAvaliacao1.setColumns(10);

		JLabel lblNewLabel_5 = new JLabel("A2:");
		lblNewLabel_5.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		lblNewLabel_5.setBounds(365, 245, 80, 25);
		panel_2.add(lblNewLabel_5);

		txtAvaliacao2 = new JTextField();
		txtAvaliacao2.setBounds(390, 246, 96, 26);
		panel_2.add(txtAvaliacao2);
		txtAvaliacao2.setColumns(10);

		JLabel lblNewLabel_12 = new JLabel("Curso:");
		lblNewLabel_12.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		lblNewLabel_12.setBounds(82, 147, 72, 25);
		panel_2.add(lblNewLabel_12);

		txtNomeFormacaoAvaliacoes = new JTextField();
		txtNomeFormacaoAvaliacoes.setEnabled(false);
		txtNomeFormacaoAvaliacoes.setFont(new Font("Dialog", Font.PLAIN, 10));
		txtNomeFormacaoAvaliacoes.setBounds(153, 147, 295, 26);
		panel_2.add(txtNomeFormacaoAvaliacoes);
		txtNomeFormacaoAvaliacoes.setColumns(10);

		JPanel panel_3 = new JPanel();
		panel_3.setBackground(new Color(255, 128, 128));
		tbEstudante.addTab("Documento Boletim", null, panel_3, null);
		panel_3.setLayout(null);

		editorDocumentoBoletim = new JEditorPane();
		editorDocumentoBoletim.setContentType("text/html");
		editorDocumentoBoletim.setEditable(false);

		JScrollPane scrollBoletim = new JScrollPane(editorDocumentoBoletim);
		scrollBoletim.setBounds(83, 10, 514, 294);
		panel_3.add(scrollBoletim);

		JButton btnBaixarBoletim = new JButton("Baixar Boletim");
		btnBaixarBoletim.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnBaixarBoletim.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				try {
					int linha = tableEstudantesVisualizar.getSelectedRow();
					if (linha == -1) {
						JOptionPane.showMessageDialog(null, "Volte e selecione um aluno primeiro!");
						return;
					}

					long raAluno = Long.parseLong(tableEstudantesVisualizar.getValueAt(linha, 0).toString());

					String downloads = System.getProperty("user.home") + "\\Downloads\\";

					java.awt.Window parent = SwingUtilities.getWindowAncestor(JanelaEstudantes.this);
					java.awt.FileDialog dialog = new java.awt.FileDialog((java.awt.Frame) parent, "Salvar Boletim",
							java.awt.FileDialog.SAVE);

					dialog.setDirectory(downloads); 
					dialog.setFile("Boletim_RA_" + raAluno + ".pdf");
					dialog.setVisible(true);

					String dir = dialog.getDirectory();
					String file = dialog.getFile();

					if (file != null) {
						String caminho = dir + file;

						if (!caminho.toLowerCase().endsWith(".pdf")) {
							caminho += ".pdf";
						}

						BoletimService boletimService = new BoletimService();
						boletimService.gerarBoletimPDF(raAluno, caminho);

						JOptionPane.showMessageDialog(null, "PDF gerado com sucesso!");

						try {
							java.awt.Desktop.getDesktop().open(new java.io.File(caminho));
						} catch (Exception ex) {
							ex.printStackTrace();
						}
					}
				} catch (Exception ex) {
					ex.printStackTrace();
					JOptionPane.showMessageDialog(null, "Erro ao salvar PDF: " + ex.getMessage());
				}
			}
		});
		btnBaixarBoletim.setBounds(266, 315, 154, 40);
		panel_3.add(btnBaixarBoletim);

		JButton btnVoltarBoletim = new JButton("Voltar");
		btnVoltarBoletim.setFont(new Font("Tahoma", Font.PLAIN, 12));
		btnVoltarBoletim.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				tbEstudante.setEnabledAt(0, true); 
				tbEstudante.setSelectedIndex(0); 

				tbEstudante.setEnabledAt(4, false); 
			}
		});
		btnVoltarBoletim.setBounds(291, 361, 104, 31);
		panel_3.add(btnVoltarBoletim);

		tbEstudante.setEnabledAt(4, false);

	}

	public JanelaEstudantes(int abaInicial) {
		this(); 
		tbEstudante.setSelectedIndex(abaInicial);
	}

	private void carregarTabelaAlunos() {
		try {
			dao = new AlunoDAO();
			ResultSet rs = dao.listarTodos(); 

			modeloTableEstudantesVisualizar.setRowCount(0);

			while (rs.next()) {
				modeloTableEstudantesVisualizar.addRow(new Object[] { rs.getLong("matricula_id"), rs.getString("nome_estudante"),
						rs.getString("endereco_email"), rs.getString("telefone_celular"), 
						rs.getString("registro_cpf"), rs.getString("campus"), 
						rs.getString("curso") 
				});
			}

			rs.close();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Erro ao carregar tabela: " + e.getMessage());
		}
	}

	private void aplicarFiltros() {

		List<RowFilter<Object, Object>> filtros = new ArrayList<>();

		String campus = cbxPoloVisualizarEstudantes.getSelectedItem().toString();
		if (!campus.equals("Todos")) {
			filtros.add(RowFilter.regexFilter("^" + campus + "$", 5)); 
		}

		String curso = cbxFormacoesVisualizarEstudantes.getSelectedItem() != null
				? cbxFormacoesVisualizarEstudantes.getSelectedItem().toString()
				: "Todos";

		if (!curso.equals("Todos")) {
			filtros.add(RowFilter.regexFilter("^" + curso + "$", 6)); 
		}

		String busca = txtPesquisarNomeEstudante.getText().trim();
		if (!busca.isEmpty()) {
			filtros.add(RowFilter.regexFilter("(?i)" + busca, 1)); 
		}

		if (filtros.isEmpty()) {
			sorter.setRowFilter(null);
		} else {
			sorter.setRowFilter(RowFilter.andFilter(filtros));
		}
	}

	private void limparFiltros() {
		cbxPoloVisualizarEstudantes.setSelectedIndex(0); 
		cbxFormacoesVisualizarEstudantes.setSelectedIndex(0); 
		txtPesquisarNomeEstudante.setText("");

		sorter.setRowFilter(null);
	}

	private void carregarTabelaDisciplinasDoCurso(int idCurso) {
		try {
			CursoDisciplinaDAO cdDAO = new CursoDisciplinaDAO();
			List<CursoDisciplina> lista = cdDAO.listarDisciplinasPorCurso(idCurso);

			modeloTableMaterias.setRowCount(0);

			for (CursoDisciplina cd : lista) {
				modeloTableMaterias.addRow(new Object[] { false, 
						cd.getMateria().getCodigoMateria(), cd.getMateria().getTituloMateria(), cd.getPeriodoLetivo() + "ºSemestre",
						cd.getIdGeral() }); 
			}
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Erro ao carregar disciplinas do curso: " + e.getMessage());
		}
	}

	private void carregarTabelaDisciplinasDoCursoESemestre(int idCurso, int semestre) {
		try {
			CursoDisciplinaDAO dao = new CursoDisciplinaDAO();
			List<CursoDisciplina> lista = dao.listarDisciplinasPorCursoESemestre(idCurso, semestre);

			DefaultTableModel modelo = (DefaultTableModel) tableMaterias.getModel();
			modelo.setRowCount(0); 

			for (CursoDisciplina cd : lista) {
				modelo.addRow(new Object[] { false, cd.getMateria().getCodigoMateria(), cd.getMateria().getTituloMateria(),
						cd.getPeriodoLetivo() + "ºSemestre", cd.getIdGeral() }); 
			}

		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Erro ao carregar disciplinas: " + e.getMessage());
		}
	}

}