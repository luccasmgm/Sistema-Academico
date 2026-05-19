package br.fatec.sistemaacademico.view;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import br.fatec.sistemaacademico.dao.CampusDAO;
import br.fatec.sistemaacademico.dao.CursoDAO;
import br.fatec.sistemaacademico.dao.CursoDisciplinaDAO;
import br.fatec.sistemaacademico.dao.DisciplinaDAO;
import br.fatec.sistemaacademico.model.Campus;
import br.fatec.sistemaacademico.model.Curso;
import br.fatec.sistemaacademico.model.CursoDisciplina;
import br.fatec.sistemaacademico.model.Disciplina;
import br.fatec.sistemaacademico.util.CarregarComboBox;
import br.fatec.sistemaacademico.util.TabelaFactory;
import java.awt.Color;

public class JanelaFormacoes extends JPanel {

	private static final long serialVersionUID = 1L;
	private DefaultTableModel modeloTabela;
	private DefaultTableModel modeloTabelaGrade;
	private DefaultTableModel modeloTabelaAdicionarGrade;
	private JTable tableFormacoes;
	private JTable tableDisciplinasGrade;
	private JTable tableAdicionarDisciplinas;
	private JTextField txtNomeCursos;
	private JTextField txtIdCursos;
	private JTextField txtNomeCursoAlterar;
	private JTextField txtIdCursoAlterar;
	private JComboBox cbCampusAlterar;
	private JComboBox cbxPolo;
	private JComboBox cbPeriodo;
	private JSpinner spDuracao;
	private JComboBox cbPeriodoAlterar;
	private JComboBox cbSelecionarSemestreAdicionar;
	private JSpinner spDuracaoAlterar;
	private JComboBox<Campus> cbCampusFiltrar;
	private JComboBox<String> cbPeriodoFiltrar;
	private JTextField txtCursoFiltrar;
	private TableRowSorter<DefaultTableModel> sorter;
	private TableRowSorter<DefaultTableModel> sorterGrade;

	private CursoDAO dao;
	private Curso curso;
	private DisciplinaDAO disciplinaDAO;
	private JTextField txtCursoSelecionadoGrade;
	private JTextField txtNomeDoCursoGrade;
	private JTabbedPane tabbedPane;

	private int cursoSelecionadoId;

	
	public JanelaFormacoes() {
		setBackground(new Color(128, 128, 128));
		setLayout(null);

		CarregarComboBox carregarCB = new CarregarComboBox();
		TabelaFactory criarTabela = new TabelaFactory();

		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		tabbedPane.setBounds(44, 55, 739, 431);
		add(tabbedPane);

		String[] colunasCursos = { "ID", "Polo", "Nome do Curso", "Período", "Duração" };

		TabelaFactory.TabelaComponent tabelaCursosComp = criarTabela.criarTabela(colunasCursos, 20, 70, 690, 220);

		tableFormacoes = tabelaCursosComp.tabela;
		tableFormacoes.setFont(new Font("Tahoma", Font.PLAIN, 14));
		modeloTabela = tabelaCursosComp.modelo;
		sorter = tabelaCursosComp.sorter;

		sorter = new TableRowSorter<>(modeloTabela);
		tableFormacoes.setRowSorter(sorter);

		Campus todos = new Campus();
		todos.setCodigoPolo(0);
		todos.setNomePolo("Todos");

		JPanel panel = new JPanel();
		panel.setBackground(new Color(128, 255, 128));
		tabbedPane.addTab("Ver Registros", null, panel, null);
		panel.setLayout(null);

		panel.add(tabelaCursosComp.scrollPane);

		JButton btnAdicionarCurso = new JButton("Adicionar");
		btnAdicionarCurso.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnAdicionarCurso.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				tabbedPane.setEnabledAt(1, true);
				tabbedPane.setSelectedIndex(1);

				tabbedPane.setEnabledAt(0, false);

				txtIdCursos.setText("Auto");
				txtNomeCursos.setText("");
				cbxPolo.setSelectedIndex(-1);
				cbPeriodo.setSelectedIndex(0);
				spDuracao.setValue(1);
			}
		});
		btnAdicionarCurso.setBounds(136, 312, 107, 32);
		panel.add(btnAdicionarCurso);

		JButton btnAlterarCurso = new JButton("Editar");
		btnAlterarCurso.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnAlterarCurso.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				int linhaSelecionada = tableFormacoes.getSelectedRow();

				if (linhaSelecionada == -1) {
					JOptionPane.showMessageDialog(null, "Selecione um curso para alterar.");
					return;
				}

				String id = tableFormacoes.getValueAt(linhaSelecionada, 0).toString();
				String campus = tableFormacoes.getValueAt(linhaSelecionada, 1).toString();
				String nome = tableFormacoes.getValueAt(linhaSelecionada, 2).toString();
				String periodo = tableFormacoes.getValueAt(linhaSelecionada, 3).toString();
				String duracao = tableFormacoes.getValueAt(linhaSelecionada, 4).toString();

				carregarCB.carregarCampus(cbCampusAlterar, false);

				tabbedPane.setEnabledAt(2, true);
				tabbedPane.setSelectedIndex(2);

				tabbedPane.setEnabledAt(0, false);

				txtIdCursoAlterar.setText(id);
				txtIdCursoAlterar.setEditable(false);
				txtIdCursoAlterar.setEnabled(false);
				txtNomeCursoAlterar.setText(nome);

				for (int i = 0; i < cbCampusAlterar.getItemCount(); i++) {
					String nomeCampus = cbCampusAlterar.getItemAt(i).toString();
					if (nomeCampus.equals(campus)) {
						cbCampusAlterar.setSelectedIndex(i);
						break;
					}
				}

				cbPeriodoAlterar.setSelectedItem(periodo);

				spDuracaoAlterar.setValue(Integer.parseInt(duracao));
			}
		});
		btnAlterarCurso.setBounds(253, 312, 107, 32);
		panel.add(btnAlterarCurso);

		JButton btnExcluirCurso = new JButton("Remover");
		btnExcluirCurso.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnExcluirCurso.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				curso = new Curso();

				int linhaSelecionada = tableFormacoes.getSelectedRow();

				if (linhaSelecionada == -1) {
					JOptionPane.showMessageDialog(null, "Selecione um curso para excluir.");
					return;
				}

				int confirmacao = JOptionPane.showConfirmDialog(null, "Tem certeza que deseja excluir este curso?",
						"Confirmação", JOptionPane.YES_NO_OPTION);

				if (confirmacao != JOptionPane.YES_OPTION)
					return;
				;

				int id = Integer.parseInt(tableFormacoes.getValueAt(linhaSelecionada, 0).toString());

				try {
					dao = new CursoDAO();
					curso = new Curso();
					curso.setCodigoFormacao(id);
					dao.excluir(curso);
					JOptionPane.showMessageDialog(null, "Excluído com sucesso!");

					carregarTabelaCursos();

				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Erro ao excluir: " + e1.getMessage());
				}
			}
		});
		btnExcluirCurso.setBounds(370, 312, 103, 32);
		panel.add(btnExcluirCurso);

		cbCampusFiltrar = new JComboBox();
		cbCampusFiltrar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		cbCampusFiltrar.addItem(todos);

		carregarCB.carregarCampus(cbCampusFiltrar, true);

		cbCampusFiltrar.setSelectedIndex(0);

		cbCampusFiltrar.addItemListener(new ItemListener() {

			public void itemStateChanged(ItemEvent e) {

				if (e.getStateChange() == ItemEvent.SELECTED) {
					aplicarFiltros();
				}
			}
		});
		cbCampusFiltrar.setBounds(71, 35, 172, 22);
		panel.add(cbCampusFiltrar);

		JLabel lblNewLabel = new JLabel("Polo:");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNewLabel.setBounds(20, 39, 58, 13);
		panel.add(lblNewLabel);

		cbPeriodoFiltrar = new JComboBox();
		cbPeriodoFiltrar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		carregarCB.carregarPeriodos(cbPeriodoFiltrar, true);

		cbPeriodoFiltrar.setSelectedIndex(0);

		cbPeriodoFiltrar.addItemListener(new ItemListener() {

			public void itemStateChanged(ItemEvent e) {
				if (e.getStateChange() == ItemEvent.SELECTED) {
					aplicarFiltros();
				}
			}
		});

		cbPeriodoFiltrar.setBounds(325, 35, 101, 22);
		panel.add(cbPeriodoFiltrar);

		JLabel lblNewLabel_1 = new JLabel("Período:");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNewLabel_1.setBounds(270, 40, 58, 13);
		panel.add(lblNewLabel_1);

		txtCursoFiltrar = new JTextField();
		txtCursoFiltrar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtCursoFiltrar.addKeyListener(new KeyAdapter() {

			@Override
			public void keyReleased(KeyEvent e) {
				aplicarFiltros();
			}
		});
		txtCursoFiltrar.setBounds(583, 35, 126, 22);
		panel.add(txtCursoFiltrar);
		txtCursoFiltrar.setColumns(10);

		JButton btnLimparFiltros = new JButton("Limpar Filtros");
		btnLimparFiltros.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnLimparFiltros.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cbCampusFiltrar.setSelectedIndex(0);
				cbPeriodoFiltrar.setSelectedIndex(0);
				txtCursoFiltrar.setText("");
				aplicarFiltros();
			}
		});
		btnLimparFiltros.setBounds(483, 312, 145, 32);
		panel.add(btnLimparFiltros);

		JLabel lblNewLabel_2 = new JLabel("Pesquisar Curso:");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNewLabel_2.setBounds(472, 35, 108, 22);
		panel.add(lblNewLabel_2);

		JButton btnGerenciarGrade = new JButton("Gerenciar Grade");
		btnGerenciarGrade.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnGerenciarGrade.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				int linha = tableFormacoes.getSelectedRow();

				if (linha == -1) {
					JOptionPane.showMessageDialog(null, "Selecione um curso primeiro.");
					return;
				}

				String nomeCurso = tableFormacoes.getValueAt(linha, 2).toString();

				int idCurso = Integer.parseInt(tableFormacoes.getValueAt(linha, 0).toString());
				cursoSelecionadoId = idCurso;

				txtCursoSelecionadoGrade.setText(nomeCurso);
				txtCursoSelecionadoGrade.setEditable(false);
				txtCursoSelecionadoGrade.setFocusable(false);

				carregarDisciplinasDoCurso(idCurso);

				tabbedPane.setEnabledAt(3, true);
				tabbedPane.setSelectedIndex(3);

				tabbedPane.setEnabledAt(0, false);
			}
		});
		btnGerenciarGrade.setBounds(297, 360, 137, 32);
		panel.add(btnGerenciarGrade);

		JPanel panel_1 = new JPanel();
		panel_1.setBackground(new Color(128, 255, 128));
		tabbedPane.addTab("Adicionar", null, panel_1, null);
		panel_1.setLayout(null);

		txtNomeCursos = new JTextField();
		txtNomeCursos.setFont(new Font("Tahoma", Font.PLAIN, 12));
		txtNomeCursos.setColumns(10);
		txtNomeCursos.setBounds(189, 119, 182, 22);
		panel_1.add(txtNomeCursos);

		JLabel lblNomeCursos = new JLabel("Nome:");
		lblNomeCursos.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNomeCursos.setBounds(133, 123, 110, 15);
		panel_1.add(lblNomeCursos);

		txtIdCursos = new JTextField();
		txtIdCursos.setFont(new Font("Tahoma", Font.PLAIN, 12));
		txtIdCursos.setColumns(10);
		txtIdCursos.setBounds(189, 85, 182, 22);
		panel_1.add(txtIdCursos);

		JLabel lblIDCursos = new JLabel("ID:");
		lblIDCursos.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblIDCursos.setBounds(133, 88, 28, 15);
		panel_1.add(lblIDCursos);

		cbxPolo = new JComboBox();
		cbxPolo.setFont(new Font("Tahoma", Font.PLAIN, 12));
		cbxPolo.setBounds(443, 84, 157, 22);
		panel_1.add(cbxPolo);

		carregarCB.carregarCampus(cbxPolo, false);

		JLabel lblCampus = new JLabel("Polo:");
		lblCampus.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblCampus.setBounds(381, 88, 57, 15);
		panel_1.add(lblCampus);

		cbPeriodo = new JComboBox();
		cbPeriodo.setFont(new Font("Tahoma", Font.PLAIN, 12));
		carregarCB.carregarPeriodos(cbPeriodo, false);
		cbPeriodo.setBounds(443, 118, 157, 22);
		panel_1.add(cbPeriodo);

		JLabel lblPeriodo = new JLabel("Período:");
		lblPeriodo.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblPeriodo.setBounds(381, 123, 65, 15);
		panel_1.add(lblPeriodo);

		JLabel lblDuracao = new JLabel("Duração em Semestres:");
		lblDuracao.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblDuracao.setBounds(133, 162, 147, 28);
		panel_1.add(lblDuracao);

		spDuracao = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));
		((JSpinner.DefaultEditor) spDuracao.getEditor()).getTextField().setEditable(false); 
		((JSpinner.DefaultEditor) spDuracao.getEditor()).getTextField().setFocusable(false); 
		spDuracao.setFont(new Font("Tahoma", Font.PLAIN, 12));
		spDuracao.setBounds(281, 162, 90, 28);
		panel_1.add(spDuracao);

		JButton btnSalvarCurso = new JButton("Gravar Registro");
		btnSalvarCurso.setFont(new Font("Tahoma", Font.PLAIN, 12));
		btnSalvarCurso.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				curso = new Curso();

				if (cbxPolo.getSelectedIndex() == -1 || txtNomeCursos.getText().isEmpty() || cbPeriodo.getSelectedIndex() == 0
						|| spDuracao.getValue().equals(0)) {

					JOptionPane.showMessageDialog(null, "Preencha todos os campos obrigatórios.");
					return;
				}

				Campus campusSelecionado = (Campus) cbxPolo.getSelectedItem();
				curso.setCodigoPolo(campusSelecionado.getCodigoPolo());
				curso.setQuantidadeSemestres((int) spDuracao.getValue());
				curso.setNomeFormacao(txtNomeCursos.getText());
				curso.setTurnoAula(cbPeriodo.getSelectedItem().toString());

				try {
					dao = new CursoDAO();
					dao.salvar(curso);

					JOptionPane.showMessageDialog(null, "Salvo com sucesso");
					carregarTabelaCursos();

					tabbedPane.setEnabledAt(0, true);
					tabbedPane.setSelectedIndex(0);

				} catch (Exception erro) {
					JOptionPane.showMessageDialog(null, "Aconteceu erro: " + erro.getMessage());
				}
			}
		});
		btnSalvarCurso.setBounds(171, 277, 125, 28);
		panel_1.add(btnSalvarCurso);

		JButton btnLimparCurso = new JButton("Limpar");
		btnLimparCurso.setFont(new Font("Tahoma", Font.PLAIN, 12));
		btnLimparCurso.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtIdCursos.setText("");
				txtNomeCursos.setText("");
				cbxPolo.setSelectedIndex(-1);
				cbPeriodo.setSelectedIndex(0);
				spDuracao.setValue(1);
			}
		});
		btnLimparCurso.setBounds(306, 277, 125, 28);
		panel_1.add(btnLimparCurso);

		JButton btnVoltarCursoAdicionar = new JButton("Voltar");
		btnVoltarCursoAdicionar.setFont(new Font("Tahoma", Font.PLAIN, 12));
		btnVoltarCursoAdicionar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				tabbedPane.setEnabledAt(0, true);
				tabbedPane.setSelectedIndex(0);
				tabbedPane.setEnabledAt(1, false); 
			}
		});
		btnVoltarCursoAdicionar.setBounds(443, 277, 125, 28);
		panel_1.add(btnVoltarCursoAdicionar);

		tabbedPane.setEnabledAt(1, false);

		String[] colunasGrade = { "ID", "Nome da Disciplina", "Semestre" };
		TabelaFactory.TabelaComponent tabelaGradeComp = criarTabela.criarTabela(colunasGrade, 100, 134, 377, 220);

		tableDisciplinasGrade = tabelaGradeComp.tabela;
		modeloTabelaGrade = tabelaGradeComp.modelo;
		sorterGrade = tabelaGradeComp.sorter;

		sorterGrade = new TableRowSorter<>(modeloTabelaGrade);
		tableDisciplinasGrade.setRowSorter(sorterGrade);

		carregarTabelaDisciplinas();

		JPanel panel_2 = new JPanel();
		panel_2.setBackground(new Color(128, 255, 128));
		tabbedPane.addTab("Modificar", null, panel_2, null);
		tabbedPane.setEnabledAt(2, false);

		panel_2.setLayout(null);

		txtNomeCursoAlterar = new JTextField();
		txtNomeCursoAlterar.setFont(new Font("Tahoma", Font.PLAIN, 12));
		txtNomeCursoAlterar.setColumns(10);
		txtNomeCursoAlterar.setBounds(189, 119, 182, 22);
		panel_2.add(txtNomeCursoAlterar);

		JLabel lblNomeCursos_1 = new JLabel("Nome:");
		lblNomeCursos_1.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNomeCursos_1.setBounds(133, 123, 110, 15);
		panel_2.add(lblNomeCursos_1);

		txtIdCursoAlterar = new JTextField();
		txtIdCursoAlterar.setFont(new Font("Tahoma", Font.PLAIN, 12));
		txtIdCursoAlterar.setColumns(10);
		txtIdCursoAlterar.setBounds(189, 85, 182, 22);
		panel_2.add(txtIdCursoAlterar);

		JLabel lblIDCursos_1 = new JLabel("ID:");
		lblIDCursos_1.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblIDCursos_1.setBounds(133, 88, 28, 15);
		panel_2.add(lblIDCursos_1);

		JLabel lblCampus_1 = new JLabel("Polo:");
		lblCampus_1.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblCampus_1.setBounds(381, 88, 57, 15);
		panel_2.add(lblCampus_1);

		cbPeriodoAlterar = new JComboBox();
		cbPeriodoAlterar.setFont(new Font("Tahoma", Font.PLAIN, 12));
		carregarCB.carregarPeriodos(cbPeriodoAlterar, false);
		cbPeriodoAlterar.setBounds(443, 118, 157, 22);
		panel_2.add(cbPeriodoAlterar);

		JLabel lblPeriodo_1 = new JLabel("Período:");
		lblPeriodo_1.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblPeriodo_1.setBounds(381, 123, 65, 15);
		panel_2.add(lblPeriodo_1);

		JLabel lblDuracao_1 = new JLabel("Duração em Semestres:");
		lblDuracao_1.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblDuracao_1.setBounds(133, 162, 147, 28);
		panel_2.add(lblDuracao_1);

		spDuracaoAlterar = new JSpinner();
		spDuracaoAlterar.setFont(new Font("Tahoma", Font.PLAIN, 12));
		spDuracaoAlterar.setBounds(281, 162, 90, 28);
		panel_2.add(spDuracaoAlterar);

		JButton btnSalvarCurso_1 = new JButton("Gravar Registro");
		btnSalvarCurso_1.setFont(new Font("Tahoma", Font.PLAIN, 12));
		btnSalvarCurso_1.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				curso = new Curso();

				curso.setCodigoFormacao(Integer.parseInt(txtIdCursoAlterar.getText()));
				curso.setNomeFormacao(txtNomeCursoAlterar.getText());
				curso.setTurnoAula(cbPeriodoAlterar.getSelectedItem().toString());
				curso.setQuantidadeSemestres((int) spDuracaoAlterar.getValue());
				curso.setCodigoPolo(((Campus) cbCampusAlterar.getSelectedItem()).getCodigoPolo());

				try {
					dao = new CursoDAO();
					dao.alterar(curso);
					JOptionPane.showMessageDialog(null, "Alterado com sucesso!");

					carregarTabelaCursos();

					tabbedPane.setEnabledAt(0, true);
					tabbedPane.setSelectedIndex(0);
					tabbedPane.setEnabledAt(2, false);

				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Aconteceu erro: " + e1.getMessage());
				}
			}
		});
		btnSalvarCurso_1.setBounds(171, 277, 125, 28);
		panel_2.add(btnSalvarCurso_1);

		JButton btnLimparCurso_1 = new JButton("Limpar");
		btnLimparCurso_1.setFont(new Font("Tahoma", Font.PLAIN, 12));
		btnLimparCurso_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtNomeCursoAlterar.setText("");
				cbCampusAlterar.setSelectedIndex(-1);
				cbPeriodoAlterar.setSelectedIndex(0);
				spDuracaoAlterar.setValue(1);
			}
		});
		btnLimparCurso_1.setBounds(306, 277, 125, 28);
		panel_2.add(btnLimparCurso_1);

		JButton btnVoltarCursoAlterar = new JButton("Voltar");
		btnVoltarCursoAlterar.setFont(new Font("Tahoma", Font.PLAIN, 12));
		btnVoltarCursoAlterar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				tabbedPane.setEnabledAt(0, true); 
				tabbedPane.setSelectedIndex(0); 
				tabbedPane.setEnabledAt(2, false); 
			}
		});
		btnVoltarCursoAlterar.setBounds(443, 277, 125, 28);
		panel_2.add(btnVoltarCursoAlterar);

		cbCampusAlterar = new JComboBox();
		cbCampusAlterar.setFont(new Font("Tahoma", Font.PLAIN, 12));
		cbCampusAlterar.setBounds(443, 84, 157, 22);
		panel_2.add(cbCampusAlterar);

		JPanel panel_3 = new JPanel();
		panel_3.setBackground(new Color(128, 255, 128));
		tabbedPane.addTab("Gerenciar Grade", null, panel_3, null);

		tabbedPane.setEnabledAt(3, false);
		panel_3.setLayout(null);

		panel_3.add(tabelaGradeComp.scrollPane);

		JLabel lblNewLabel_3 = new JLabel("Gerenciamento da Grade do Curso");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_3.setBounds(100, 40, 305, 18);
		panel_3.add(lblNewLabel_3);

		JLabel lblNewLabel_4 = new JLabel("Curso Selecionado:");
		lblNewLabel_4.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNewLabel_4.setBounds(100, 91, 131, 18);
		panel_3.add(lblNewLabel_4);

		txtCursoSelecionadoGrade = new JTextField();
		txtCursoSelecionadoGrade.setFont(new Font("Tahoma", Font.PLAIN, 12));
		txtCursoSelecionadoGrade.setBounds(233, 91, 208, 22);
		panel_3.add(txtCursoSelecionadoGrade);
		txtCursoSelecionadoGrade.setColumns(10);

		JButton btnAdicionarDisciplinaGrade = new JButton("Adicionar Disciplina");
		btnAdicionarDisciplinaGrade.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				int linha = tableFormacoes.getSelectedRow();
				int idCurso = Integer.parseInt(tableFormacoes.getValueAt(linha, 0).toString());
				int duracao = Integer.parseInt(tableFormacoes.getValueAt(linha, 4).toString()); 
				
				String nomeCurso = tableFormacoes.getValueAt(linha, 2).toString();
				txtNomeDoCursoGrade.setText(nomeCurso);

				cbSelecionarSemestreAdicionar.removeAllItems();
				for (int i = 0; i <= duracao; i++) {
					if (i == 0) {
						cbSelecionarSemestreAdicionar.addItem("Selecione uma Opção: ");
					} else {
						cbSelecionarSemestreAdicionar.addItem(i + "º Semestre");
					}
				}

				txtNomeDoCursoGrade.setEditable(false); 
				txtNomeDoCursoGrade.setFocusable(false);
				cursoSelecionadoId = idCurso; 

				tabbedPane.setEnabledAt(4, true);
				tabbedPane.setSelectedIndex(4);
				tabbedPane.setEnabledAt(3, false);

				carregarTabelaAdicionarDisciplinas();
			}
		});
		btnAdicionarDisciplinaGrade.setBounds(509, 161, 160, 31);
		panel_3.add(btnAdicionarDisciplinaGrade);

		JButton btnRemoverDisciplinaGrade = new JButton("Remover Disciplina");
		btnRemoverDisciplinaGrade.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				int linha = tableDisciplinasGrade.getSelectedRow();

				if (linha == -1) {
					JOptionPane.showMessageDialog(null, "Selecione uma disciplina para remover.");
					return;
				}

				int confirmacao = JOptionPane.showConfirmDialog(null, "Deseja remover essa disciplina do curso?",
						"Confirmação", JOptionPane.YES_NO_OPTION);

				if (confirmacao != JOptionPane.YES_OPTION)
					return;

				int idDisciplina = Integer.parseInt(tableDisciplinasGrade.getValueAt(linha, 0).toString());

				try {
					CursoDisciplinaDAO cdDAO = new CursoDisciplinaDAO();
					cdDAO.excluirDisciplinaDoCurso(cursoSelecionadoId, idDisciplina);

					JOptionPane.showMessageDialog(null, "Disciplina removida com sucesso!");
					carregarDisciplinasDoCurso(cursoSelecionadoId);

				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "Erro ao remover: " + ex.getMessage());
				}
			}
		});
		btnRemoverDisciplinaGrade.setBounds(509, 227, 160, 31);
		panel_3.add(btnRemoverDisciplinaGrade);

		JButton btnVoltarGrade = new JButton("Voltar");
		btnVoltarGrade.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				tabbedPane.setEnabledAt(0, true);
				tabbedPane.setSelectedIndex(0);
				tabbedPane.setEnabledAt(3, false); 
			}
		});
		btnVoltarGrade.setBounds(509, 291, 160, 31);
		panel_3.add(btnVoltarGrade);

		JPanel panel_4 = new JPanel();
		panel_4.setBackground(new Color(128, 255, 128));
		tabbedPane.addTab("Adicionar a Grade", null, panel_4, null);
		panel_4.setLayout(null);

		String[] colunasAdicionar = { "Selecionar", "ID", "Matéria" };
		TabelaFactory.TabelaComponent tabelaAddComp = criarTabela.criarTabela(colunasAdicionar, 20, 70, 690, 220);

		panel_4.add(tabelaAddComp.scrollPane);

		tableAdicionarDisciplinas = tabelaAddComp.tabela;
		tableAdicionarDisciplinas.setFont(new Font("Tahoma", Font.PLAIN, 14));
		modeloTabelaAdicionarGrade = tabelaAddComp.modelo;

		tableAdicionarDisciplinas.getColumnModel().getColumn(0)
				.setCellEditor(new javax.swing.DefaultCellEditor(new javax.swing.JCheckBox()));
		tableAdicionarDisciplinas.getColumnModel().getColumn(0)
				.setCellRenderer(tableAdicionarDisciplinas.getDefaultRenderer(Boolean.class));

		txtNomeDoCursoGrade = new JTextField();
		txtNomeDoCursoGrade.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtNomeDoCursoGrade.setColumns(10);
		txtNomeDoCursoGrade.setBounds(89, 19, 286, 22);
		panel_4.add(txtNomeDoCursoGrade);

		JLabel lblNewLabel_5 = new JLabel("Cursos:");
		lblNewLabel_5.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNewLabel_5.setBounds(24, 23, 55, 15);
		panel_4.add(lblNewLabel_5);

		cbSelecionarSemestreAdicionar = new JComboBox();
		cbSelecionarSemestreAdicionar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		cbSelecionarSemestreAdicionar.setBounds(89, 45, 180, 22);
		panel_4.add(cbSelecionarSemestreAdicionar);

		JLabel lblNewLabel_6 = new JLabel("Semestre:");
		lblNewLabel_6.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNewLabel_6.setBounds(24, 49, 70, 15);
		panel_4.add(lblNewLabel_6);

		JButton btnSalvarAdicionarAGrade = new JButton("Gravar");
		btnSalvarAdicionarAGrade.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnSalvarAdicionarAGrade.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				int linha = tableFormacoes.getSelectedRow();
				int totalLinhas = modeloTabelaAdicionarGrade.getRowCount();

				int semestre = cbSelecionarSemestreAdicionar.getSelectedIndex();

				if (cbSelecionarSemestreAdicionar.getSelectedIndex() == 0) {
					JOptionPane.showMessageDialog(null, "⚠️ Selecione um semestre para continuar!", "Aviso",
							JOptionPane.WARNING_MESSAGE);
					return;
				}
				int idCurso = cursoSelecionadoId;

				List<Integer> disciplinasSelecionadas = new ArrayList<>();

				for (int i = 0; i < totalLinhas; i++) {
					Boolean selecionado = (Boolean) modeloTabelaAdicionarGrade.getValueAt(i, 0);
					if (selecionado != null && selecionado) {
						int idDisciplina = Integer.parseInt(modeloTabelaAdicionarGrade.getValueAt(i, 1).toString());
						disciplinasSelecionadas.add(idDisciplina);
					}
				}

				if (disciplinasSelecionadas.isEmpty()) {
					JOptionPane.showMessageDialog(null, "Selecione ao menos uma disciplina.");
					return;
				}

				try {
					CursoDisciplinaDAO cdDAO = new CursoDisciplinaDAO();

					for (int idDisciplina : disciplinasSelecionadas) {
						CursoDisciplina cd = new CursoDisciplina();
						cd.setCodigoFormacao(idCurso);
						cd.setCodigoMateria(idDisciplina);
						cd.setPeriodoLetivo(semestre);
						cdDAO.salvar(cd);
					}

					JOptionPane.showMessageDialog(null, "Disciplinas adicionadas com sucesso!");
					cbSelecionarSemestreAdicionar.setSelectedIndex(0);

					tabbedPane.setEnabledAt(3, true);
					tabbedPane.setSelectedIndex(3);

					carregarDisciplinasDoCurso(idCurso);
					tabbedPane.setEnabledAt(4, false);

				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "Erro ao salvar: " + ex.getMessage());
				}
			}
		});
		btnSalvarAdicionarAGrade.setBounds(248, 321, 100, 35);
		panel_4.add(btnSalvarAdicionarAGrade);

		JButton btnVoltarAdicionarGrade = new JButton("Voltar");
		btnVoltarAdicionarGrade.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnVoltarAdicionarGrade.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				tabbedPane.setEnabledAt(3, true);
				tabbedPane.setSelectedIndex(3);
				tabbedPane.setEnabledAt(4, false); 
			}
		});
		btnVoltarAdicionarGrade.setBounds(374, 321, 100, 35);
		panel_4.add(btnVoltarAdicionarGrade);

		tabbedPane.setEnabledAt(4, false);

		// MOVIDO PARA O FIM DO CONSTRUTOR PARA EVITAR EXCEÇÃO IndexOutOfBoundsException
		tabbedPane.addChangeListener(e -> {

			if (tabbedPane.getSelectedIndex() == 0) {

				carregarTabelaCursos();

				tabbedPane.setEnabledAt(1, false);
				tabbedPane.setEnabledAt(tabbedPane.indexOfTab("Gerenciar Grade"), false);
				tabbedPane.setEnabledAt(tabbedPane.indexOfTab("Adicionar a Grade"), false);
			}

			if (tabbedPane.getSelectedIndex() == tabbedPane.indexOfTab("Gerenciar Grade")) {
				tabbedPane.setEnabledAt(tabbedPane.indexOfTab("Adicionar a Grade"), false);
			}
		});

		carregarTabelaCursos();
	}

	private void carregarTabelaCursos() {
		try {
			dao = new CursoDAO();
			CampusDAO campusDAO = new CampusDAO();
			List<Curso> lista = dao.listarTodos();

			modeloTabela.setRowCount(0);

			for (Curso c : lista) {

				Campus campus = campusDAO.consultarPorId(c.getCodigoPolo());
				String nomeCampus = (campus != null ? campus.getNomePolo() : "N/A");
				modeloTabela.addRow(new Object[] { c.getCodigoFormacao(), nomeCampus, c.getNomeFormacao(), c.getTurnoAula(),
						c.getQuantidadeSemestres(), });
			}
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Erro ao carregar tabela: " + e.getMessage());
		}
	}

	private void aplicarFiltros() {

		List<RowFilter<Object, Object>> filtros = new ArrayList<>();

		String periodo = cbPeriodoFiltrar.getSelectedItem().toString();
		if (!periodo.equals("Todos")) {
			filtros.add(RowFilter.regexFilter("^" + periodo + "$", 3));
		}

		String campus = cbCampusFiltrar.getSelectedItem().toString();
		if (!campus.equals("Todos")) {
			filtros.add(RowFilter.regexFilter("^" + campus + "$", 1));
		}

		String busca = txtCursoFiltrar.getText().trim();
		if (!busca.isEmpty()) {
			filtros.add(RowFilter.regexFilter("(?i)" + busca, 2));
		}

		if (filtros.isEmpty()) {
			sorter.setRowFilter(null);
		} else {
			sorter.setRowFilter(RowFilter.andFilter(filtros));
		}
	}

	private void carregarTabelaDisciplinas() {
		try {
			disciplinaDAO = new DisciplinaDAO();
			List<Disciplina> lista = disciplinaDAO.listarTodos();

			modeloTabelaGrade.setRowCount(0);

			for (Disciplina d : lista) {
				modeloTabelaGrade.addRow(new Object[] { d.getCodigoMateria(), d.getTituloMateria(), });
			}
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Erro ao carregar tabela: " + e.getMessage());
		}
	}

	private void carregarTabelaAdicionarDisciplinas() {
		try {
			disciplinaDAO = new DisciplinaDAO();
			List<Disciplina> lista = disciplinaDAO.listarTodasNaoCadastradas(cursoSelecionadoId);

			modeloTabelaAdicionarGrade.setRowCount(0);

			for (Disciplina d : lista) {
				modeloTabelaAdicionarGrade.addRow(new Object[] { false,
						d.getCodigoMateria(), d.getTituloMateria() });
			}
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Erro ao carregar disciplinas: " + e.getMessage());
		}
	}

	private void carregarDisciplinasDoCurso(int idCurso) {
		try {
			CursoDisciplinaDAO cdDAO = new CursoDisciplinaDAO();
			List<CursoDisciplina> lista = cdDAO.listarDisciplinasPorCurso(idCurso);

			modeloTabelaGrade.setRowCount(0);

			for (CursoDisciplina cd : lista) {
				modeloTabelaGrade.addRow(new Object[] { cd.getMateria().getCodigoMateria(), cd.getMateria().getTituloMateria(),
						cd.getPeriodoLetivo() + "ºSemestre" });
			}
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Erro ao carregar disciplinas do curso: " + e.getMessage());
		}
	}
}