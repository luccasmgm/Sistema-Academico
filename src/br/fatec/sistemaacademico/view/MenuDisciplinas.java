package br.fatec.sistemaacademico.view;

import java.awt.Color;
import java.awt.Font;
import java.awt.Panel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import br.fatec.sistemaacademico.dao.DisciplinaDAO;
import br.fatec.sistemaacademico.model.Disciplina;
import br.fatec.sistemaacademico.util.TabelaFactory;

public class MenuDisciplinas extends JPanel {

	private static final long serialVersionUID = 1L;
	private DefaultTableModel modeloTabela;
	private JTable tableMaterias;
	private JTextField txtDisciplinasFiltrar;
	private TableRowSorter<DefaultTableModel> sorter;
	private JTextField txtNomeAdicionar;
	private JTextField txtIdAdicionar;

	private Disciplina disciplina;
	private DisciplinaDAO dao;
	private JTextField txtIdDisciplinaAlterar;
	private JTextField txtNomeDisciplinaAlterar;

	
	public MenuDisciplinas() {
		setBackground(new Color(128, 128, 128));
		setLayout(null);

		TabelaFactory criarTabela = new TabelaFactory();

		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		tabbedPane.setBounds(44, 55, 739, 431);
		add(tabbedPane);

		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 255, 128));
		tabbedPane.addTab("Ver Registros", null, panel, null);
		panel.setLayout(null);

		String[] colunasDisciplina = { "ID", "Nome da Disciplina" };

		TabelaFactory.TabelaComponent tabelaDisciplinaComp = criarTabela.criarTabela(colunasDisciplina, 20, 55, 690,
				220);

		panel.add(tabelaDisciplinaComp.scrollPane);

		tableMaterias = tabelaDisciplinaComp.tabela;
		modeloTabela = tabelaDisciplinaComp.modelo;
		sorter = tabelaDisciplinaComp.sorter;

		carregarTabelaDisciplinas();

		JButton btnAdicionar = new JButton("Adicionar");
		btnAdicionar.setFont(new Font("Segoe UI", Font.BOLD, 18));
		btnAdicionar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				tabbedPane.setEnabledAt(1, true);
				tabbedPane.setSelectedIndex(1);

				tabbedPane.setEnabledAt(0, false);

				txtIdAdicionar.setText("Auto");
				txtNomeAdicionar.setText("");
			}
		});
		btnAdicionar.setBounds(90, 315, 130, 60);
		panel.add(btnAdicionar);

		JPanel panel_1 = new JPanel();
		panel_1.setBackground(new Color(255, 255, 128));
		tabbedPane.addTab("Adicionar", null, panel_1, null);
		panel_1.setLayout(null);

		txtNomeAdicionar = new JTextField();
		txtNomeAdicionar.setBounds(208, 190, 438, 26);
		panel_1.add(txtNomeAdicionar);
		txtNomeAdicionar.setColumns(10);

		txtIdAdicionar = new JTextField();
		txtIdAdicionar.setBounds(208, 123, 102, 26);
		panel_1.add(txtIdAdicionar);
		txtIdAdicionar.setColumns(10);

		JButton btnGravarRegistro = new JButton("Gravar");
		btnGravarRegistro.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		btnGravarRegistro.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				disciplina = new Disciplina();

				if (txtNomeAdicionar.getText().isEmpty()) {

					JOptionPane.showMessageDialog(null, "Preencha todos os campos obrigatórios.");
					return;
				}

				disciplina.setTituloMateria(txtNomeAdicionar.getText());

				try {

					dao = new DisciplinaDAO();

					dao.salvar(disciplina);

					JOptionPane.showMessageDialog(null, "Salvo com sucesso");

					carregarTabelaDisciplinas();

					tabbedPane.setEnabledAt(0, true);
					tabbedPane.setSelectedIndex(0);

				} catch (Exception erro) {

					JOptionPane.showMessageDialog(null, "Aconteceu erro: " + erro.getMessage());
				}
			}
		});
		btnGravarRegistro.setBounds(180, 300, 130, 60);
		panel_1.add(btnGravarRegistro);

		JLabel lblNewLabel = new JLabel("ID:");
		lblNewLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		lblNewLabel.setBounds(145, 120, 44, 25);
		panel_1.add(lblNewLabel);

		JLabel lblNewLabel_1 = new JLabel("Nome:");
		lblNewLabel_1.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		lblNewLabel_1.setBounds(145, 187, 130, 25);
		panel_1.add(lblNewLabel_1);

		JButton btnVoltar = new JButton("Voltar");
		btnVoltar.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		btnVoltar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				tabbedPane.setEnabledAt(0, true);
				tabbedPane.setSelectedIndex(0);

				tabbedPane.setEnabledAt(1, false);

			}
		});
		btnVoltar.setBounds(410, 300, 130, 60);
		panel_1.add(btnVoltar);

		txtDisciplinasFiltrar = new JTextField();
		txtDisciplinasFiltrar.addKeyListener(new KeyAdapter() {

			@Override
			public void keyReleased(KeyEvent e) {

				aplicarFiltros();
			}
		});
		txtDisciplinasFiltrar.setBounds(196, 15, 515, 26);
		panel.add(txtDisciplinasFiltrar);
		txtDisciplinasFiltrar.setColumns(10);

		JButton btnModificarRegistro = new JButton("Editar");
		btnModificarRegistro.setFont(new Font("Segoe UI", Font.BOLD, 18));
		btnModificarRegistro.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int linhaSelecionada = tableMaterias.getSelectedRow();

				if (linhaSelecionada == -1) {
					JOptionPane.showMessageDialog(null, "Selecione uma disciplina para alterar.");
					return;
				}

				String id = tableMaterias.getValueAt(linhaSelecionada, 0).toString();
				String nome = tableMaterias.getValueAt(linhaSelecionada, 1).toString();

				tabbedPane.setEnabledAt(2, true);
				tabbedPane.setSelectedIndex(2);

				tabbedPane.setEnabledAt(0, false);

				txtIdDisciplinaAlterar.setText(id);
				txtIdDisciplinaAlterar.setEditable(false);
				txtIdDisciplinaAlterar.setEnabled(false);	
				txtNomeDisciplinaAlterar.setText(nome);
			}
		});
		btnModificarRegistro.setBounds(290, 315, 130, 60);
		panel.add(btnModificarRegistro);

		JButton btnRemoverRegistro = new JButton("Remover");
		btnRemoverRegistro.setFont(new Font("Segoe UI", Font.BOLD, 18));
		btnRemoverRegistro.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				disciplina = new Disciplina();

				int linhaSelecionada = tableMaterias.getSelectedRow();

				if (linhaSelecionada == -1) {
					JOptionPane.showMessageDialog(null, "Selecione uma disciplina para excluir.");
					return;
				}

				int confirmacao = JOptionPane.showConfirmDialog(null, "Tem certeza que deseja excluir esta disciplina?",
						"Confirmação", JOptionPane.YES_NO_OPTION);

				if (confirmacao != JOptionPane.YES_OPTION)
					return;
				;

				int id = Integer.parseInt(tableMaterias.getValueAt(linhaSelecionada, 0).toString());

				try {
					dao = new DisciplinaDAO();
					disciplina = new Disciplina();
					disciplina.setCodigoMateria(id);
					dao.excluir(disciplina);
					JOptionPane.showMessageDialog(null, "Excluído com sucesso!");

					carregarTabelaDisciplinas();

				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Erro ao excluir: " + e1.getMessage());
				}

			}
		});
		btnRemoverRegistro.setBounds(490, 315, 130, 60);
		panel.add(btnRemoverRegistro);

		JLabel lblFiltro = new JLabel("Selecione uma disciplina:");
		lblFiltro.setFont(new Font("Segoe UI", Font.PLAIN, 15));
		lblFiltro.setBounds(21, 15, 181, 25);
		panel.add(lblFiltro);

		tabbedPane.addChangeListener(e -> {

			if (tabbedPane.getSelectedIndex() == 0) {

				carregarTabelaDisciplinas();

				tabbedPane.setEnabledAt(1, false);
				tabbedPane.setEnabledAt(2, false);

			}
		});

		tabbedPane.setEnabledAt(1, false);

		Panel panel_2 = new Panel();
		panel_2.setBackground(new Color(255, 255, 128));
		tabbedPane.addTab("Modificar", null, panel_2, null);
		panel_2.setLayout(null);

		tabbedPane.setEnabledAt(2, false);

		JLabel lblNewLabel_2 = new JLabel("ID:");
		lblNewLabel_2.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		lblNewLabel_2.setBounds(145, 120, 44, 25);
		panel_2.add(lblNewLabel_2);

		JLabel lblNewLabel_3 = new JLabel("Nome:");
		lblNewLabel_3.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		lblNewLabel_3.setBounds(145, 187, 130, 25);
		panel_2.add(lblNewLabel_3);

		txtIdDisciplinaAlterar = new JTextField();
		txtIdDisciplinaAlterar.setBounds(208, 123, 102, 26);
		panel_2.add(txtIdDisciplinaAlterar);
		txtIdDisciplinaAlterar.setColumns(10);

		txtNomeDisciplinaAlterar = new JTextField();
		txtNomeDisciplinaAlterar.setBounds(208, 190, 438, 26);
		panel_2.add(txtNomeDisciplinaAlterar);
		txtNomeDisciplinaAlterar.setColumns(10);

		JButton btnSalvar_1 = new JButton("Gravar Alterações");
		btnSalvar_1.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		btnSalvar_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				disciplina = new Disciplina();

				disciplina.setCodigoMateria(Integer.parseInt(txtIdDisciplinaAlterar.getText()));
				disciplina.setTituloMateria(txtNomeDisciplinaAlterar.getText());

				// Chama CursoDAO >> abre o banco de dados
				try {
					dao = new DisciplinaDAO();
					dao.alterar(disciplina);
					JOptionPane.showMessageDialog(null, "Alterado com sucesso!");

					carregarTabelaDisciplinas();

					tabbedPane.setEnabledAt(0, true);
					tabbedPane.setSelectedIndex(0);

				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Aconteceu erro: " + e1.getMessage());
				}

			}
		});
		btnSalvar_1.setBounds(180, 300, 176, 60);
		panel_2.add(btnSalvar_1);

		JButton btnVoltar_1 = new JButton("Voltar");
		btnVoltar_1.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		btnVoltar_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				tabbedPane.setEnabledAt(0, true);
				tabbedPane.setSelectedIndex(0);

				tabbedPane.setEnabledAt(2, false);
			}
		});
		btnVoltar_1.setBounds(410, 300, 130, 60);
		panel_2.add(btnVoltar_1);

	}

	private void aplicarFiltros() {

		List<RowFilter<Object, Object>> filtros = new ArrayList<>();

		String busca = txtDisciplinasFiltrar.getText().trim();
		if (!busca.isEmpty()) {
			filtros.add(RowFilter.regexFilter("(?i)" + busca, 1));
		}

		if (filtros.isEmpty()) {
			sorter.setRowFilter(null);
		} else {
			sorter.setRowFilter(RowFilter.andFilter(filtros));
		}
	}

	private void carregarTabelaDisciplinas() {
		try {
			dao = new DisciplinaDAO();
			DisciplinaDAO disciplinaDAO = new DisciplinaDAO();
			List<Disciplina> lista = dao.listarTodos();

			modeloTabela.setRowCount(0);

			for (Disciplina d : lista) {
				modeloTabela.addRow(new Object[] { d.getCodigoMateria(), d.getTituloMateria(), });
			}
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Erro ao carregar tabela: " + e.getMessage());
		}
	}
}