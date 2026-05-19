package br.fatec.sistemaacademico.view;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.List;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import br.fatec.sistemaacademico.dao.CampusDAO;
import br.fatec.sistemaacademico.model.Campus;
import br.fatec.sistemaacademico.model.Endereco;
import br.fatec.sistemaacademico.util.AplicarMascaras;
import br.fatec.sistemaacademico.util.BuscaPorAPI;
import br.fatec.sistemaacademico.util.TabelaFactory;
import br.fatec.sistemaacademico.util.ValidarCampos;
import java.awt.Color;

public class MenuUnidades extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTable tablePolos;
	private JTextField txtNomeCampus;
	private JTextField txtEnderecoCampus;
	private JTextField txtUFCampus;
	private JTextField txtNumeroCampus;
	private JTextField txtIdCampus;
	private JFormattedTextField txtCepCampus;
	private JComboBox cbCidadeCampus;
	private JComboBox cbEstadoCampus;
	private DefaultTableModel modeloTabela;

	private Campus campus;
	private CampusDAO dao;

	private BuscaPorAPI buscaApi;

	private JTextField txtNomeCampusAlterar;
	private JTextField txtEnderecoCampusAlterar;
	private JTextField txtUFCampusAlterar;
	private JTextField txtNumeroCampusAlterar;
	private JFormattedTextField txtCepCampusAlterar;
	private JTextField txtIdCampusAlterar;
	private JComboBox cbCidadeCampusAlterar;
	private JComboBox cbEstadoCampusAlterar;

	
	public MenuUnidades() {
		setBackground(new Color(128, 128, 128));
		setLayout(null);

		ValidarCampos validarCampos = new ValidarCampos();
		TabelaFactory criarTabela = new TabelaFactory();

		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		tabbedPane.setBounds(44, 55, 739, 431);
		add(tabbedPane);

		JPanel pnVisualizar = new JPanel();
		pnVisualizar.setBackground(new Color(255, 128, 128));
		tabbedPane.addTab("Ver Registros", null, pnVisualizar, null);
		pnVisualizar.setLayout(null);

		String[] colunasCampus = { "ID", "Nome Completo", "CEP", "Logradouro", "Nº", "Município", "Província", "UF" };

		TabelaFactory.TabelaComponent tabelaCampusComp = criarTabela.criarTabela(colunasCampus, 20, 55, 690, 220);

		pnVisualizar.add(tabelaCampusComp.scrollPane);

		tablePolos = tabelaCampusComp.tabela;
		modeloTabela = tabelaCampusComp.modelo;

		JButton btnAdicionarCampus = new JButton("Adicionar");
		btnAdicionarCampus.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		btnAdicionarCampus.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				tabbedPane.setEnabledAt(1, true);
				tabbedPane.setSelectedIndex(1);

				tabbedPane.setEnabledAt(0, false);

				limparCamposCampus();
			}
		});
		btnAdicionarCampus.setBounds(90, 315, 130, 60);
		pnVisualizar.add(btnAdicionarCampus);

		JButton btnExcluirCampus = new JButton("Remover");
		btnExcluirCampus.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		btnExcluirCampus.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				campus = new Campus();

				int linhaSelecionada = tablePolos.getSelectedRow();

				if (linhaSelecionada == -1) {
					JOptionPane.showMessageDialog(null, "Selecione um campus para excluir.");
					return;
				}

				int confirmacao = JOptionPane.showConfirmDialog(null, "Tem certeza que deseja excluir este campus?",
						"Confirmação", JOptionPane.YES_NO_OPTION);

				if (confirmacao != JOptionPane.YES_OPTION)
					return;
				;

				int id = Integer.parseInt(tablePolos.getValueAt(linhaSelecionada, 0).toString());

				try {
					dao = new CampusDAO();
					campus = new Campus();
					campus.setCodigoPolo(id);
					dao.excluir(campus);
					JOptionPane.showMessageDialog(null, "Excluído com sucesso!");

					carregarTabelaCampus();

				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Erro ao excluir: " + e1.getMessage());
				}
			}
		});
		btnExcluirCampus.setBounds(490, 315, 130, 60);
		pnVisualizar.add(btnExcluirCampus);

		JPanel pnAdicionar = new JPanel();
		pnAdicionar.setBackground(new Color(255, 128, 128));
		tabbedPane.addTab("Adicionar", null, pnAdicionar, null);
		pnAdicionar.setLayout(null);

		tabbedPane.setEnabledAt(1, false);

		txtNomeCampus = new JTextField();
		txtNomeCampus.setFont(new Font("Perpetua", Font.PLAIN, 18));
		txtNomeCampus.setBounds(312, 44, 401, 26);
		pnAdicionar.add(txtNomeCampus);
		txtNomeCampus.setColumns(10);

		JLabel lblNomeCampus = new JLabel("Nome Completo:");
		lblNomeCampus.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		lblNomeCampus.setBounds(185, 45, 155, 25);
		pnAdicionar.add(lblNomeCampus);

		JLabel lblEnderecoCampus = new JLabel("Logradouro:");
		lblEnderecoCampus.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		lblEnderecoCampus.setBounds(70, 152, 118, 25);
		pnAdicionar.add(lblEnderecoCampus);

		txtEnderecoCampus = new JTextField();
		txtEnderecoCampus.setFont(new Font("Dialog", Font.PLAIN, 12));
		txtEnderecoCampus.setColumns(10);
		txtEnderecoCampus.setBounds(161, 153, 298, 26);
		pnAdicionar.add(txtEnderecoCampus);

		JLabel lblCidadeCampus = new JLabel("Município:");
		lblCidadeCampus.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		lblCidadeCampus.setBounds(70, 255, 96, 25);
		pnAdicionar.add(lblCidadeCampus);

		JLabel lblUfCampus = new JLabel("UF:");
		lblUfCampus.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		lblUfCampus.setBounds(469, 200, 32, 25);
		pnAdicionar.add(lblUfCampus);

		JLabel lblEstadoCampus = new JLabel("Estado:");
		lblEstadoCampus.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		lblEstadoCampus.setBounds(70, 200, 72, 25);
		pnAdicionar.add(lblEstadoCampus);

		cbCidadeCampus = new JComboBox();
		cbCidadeCampus.setFont(new Font("Perpetua", Font.PLAIN, 15));
		cbCidadeCampus.setBounds(161, 255, 298, 26);
		pnAdicionar.add(cbCidadeCampus);

		cbEstadoCampus = new JComboBox();
		cbEstadoCampus.setFont(new Font("Dialog", Font.PLAIN, 16));
		cbEstadoCampus.setBounds(161, 199, 298, 26);
		pnAdicionar.add(cbEstadoCampus);

		// Adicionei os estados manualmente na ComboBox para evitar chamar a API
		cbEstadoCampus.setModel(new DefaultComboBoxModel(new String[] { "Selecione uma opção:", "Acre", "Alagoas",
				"Amapá", "Amazonas", "Bahia", "Ceará", "Distrito Federal", "Espírito Santo", "Goiás", "Maranhão",
				"Mato Grosso do Sul", "Mato Grosso", "Minas Gerais", "Pará", "Paraíba", "Paraná", "Pernambuco", "Piauí",
				"Rio de Janeiro", "Rio Grande do Norte", "Rio Grande do Sul", "Rondônia", "Roraima", "Santa Catarina",
				"São Paulo", "Sergipe", "Tocantins" }));
		cbEstadoCampus.addItemListener(new ItemListener() {

			public void itemStateChanged(ItemEvent e) {

				// Classe que tem os métodos para buscar na API
				BuscaPorAPI buscaApi = new BuscaPorAPI();

				if (e.getStateChange() == ItemEvent.SELECTED) {

					String estadoSelecionado = e.getItem().toString();

					if (!estadoSelecionado.equals("Selecione uma Opção:")) {
						try {

							txtUFCampus.setText(buscaApi.buscarSiglaPorEstado(estadoSelecionado));

							cbCidadeCampus.removeAllItems();

							cbCidadeCampus.setModel(new DefaultComboBoxModel(
									buscaApi.buscarCidadesPorSigla(txtUFCampus.getText()).toArray()));
						} catch (Exception ex) {

							ex.printStackTrace();
						}
					}
				}
			}
		});

		txtUFCampus = new JTextField();
		txtUFCampus.setFont(new Font("Dialog", Font.PLAIN, 15));
		txtUFCampus.setEditable(false);
		txtUFCampus.setColumns(10);
		txtUFCampus.setBounds(497, 200, 84, 25);
		pnAdicionar.add(txtUFCampus);

		JLabel lblCepCampus = new JLabel("CEP:");
		lblCepCampus.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		lblCepCampus.setBounds(70, 103, 72, 25);
		pnAdicionar.add(lblCepCampus);

		txtCepCampus = new JFormattedTextField();
		txtCepCampus.setFont(new Font("Perpetua", Font.PLAIN, 18));
		txtCepCampus.setBounds(105, 102, 294, 26);
		pnAdicionar.add(txtCepCampus);

		AplicarMascaras.aplicar(txtCepCampus, "CEP");

		JButton btnBuscarCepCampus = new JButton("BUSCAR");
		btnBuscarCepCampus.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		btnBuscarCepCampus.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				buscaApi = new BuscaPorAPI();

				// Classe para representar o Endereço na busca por API
				Endereco endereco = new Endereco();

				try {

					String cepDigitado = txtCepCampus.getText().replace("-", "").trim();

					if (!validarCampos.cep(txtCepCampus.getText()))
						return;

					endereco = buscaApi.buscarEnderecoPorCEP(cepDigitado);

					if (endereco == null) {
						JOptionPane.showMessageDialog(null, "CEP não encontrado. Verifique e tente novamente.");
						return;
					}

					txtEnderecoCampus.setText(endereco.getLogradouro() + " - " + endereco.getBairro());
					txtEnderecoCampus.setEnabled(false);
					txtUFCampus.setText(endereco.getSiglaUf());
					cbEstadoCampus.setSelectedItem(endereco.getProvinciaEstado());
					cbEstadoCampus.setEnabled(false);
					cbCidadeCampus.removeAllItems();
					List<String> cidades = buscaApi.buscarCidadesPorSigla(endereco.getSiglaUf());
					cbCidadeCampus.setModel(new DefaultComboBoxModel(cidades.toArray()));
					cbCidadeCampus.setEnabled(false);

					String cidadeEndereco = buscaApi.normalizar(endereco.getMunicipio());
					for (String cidadeLista : cidades) {
						if (buscaApi.normalizar(cidadeLista).equals(cidadeEndereco)) {
							cbCidadeCampus.setSelectedItem(cidadeLista);
							break;
						}
					}
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "Erro ao buscar o CEP: " + ex.getMessage());
				}
			}
		});
		btnBuscarCepCampus.setBounds(431, 98, 150, 38);
		pnAdicionar.add(btnBuscarCepCampus);

		JLabel lblNumeroAluno = new JLabel("Nº:");
		lblNumeroAluno.setFont(new Font("Segoe Ui", Font.PLAIN, 15));
		lblNumeroAluno.setBounds(469, 152, 72, 25);
		pnAdicionar.add(lblNumeroAluno);

		txtNumeroCampus = new JTextField();
		txtNumeroCampus.setFont(new Font("Dialog", Font.PLAIN, 16));
		txtNumeroCampus.setColumns(10);
		txtNumeroCampus.setBounds(497, 152, 84, 25);
		pnAdicionar.add(txtNumeroCampus);

		JButton btnSalvarCampus = new JButton("Gravar Registro");
		btnSalvarCampus.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		btnSalvarCampus.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				campus = new Campus();

				if (txtNomeCampus.getText().isEmpty() || txtCepCampus.getText().isEmpty()) {

					JOptionPane.showMessageDialog(null, "Preencha todos os campos obrigatórios.");
					return;
				}

				campus.setNomePolo(txtNomeCampus.getText());
				campus.setCepPolo(txtCepCampus.getText());
				campus.setLogradouroPolo(txtEnderecoCampus.getText());
				campus.setNumeroPolo(Integer.parseInt(txtNumeroCampus.getText()));
				campus.setMunicipioPolo(cbCidadeCampus.getSelectedItem().toString());
				campus.setEstadoPolo(cbEstadoCampus.getSelectedItem().toString());
				campus.setUfPolo(txtUFCampus.getText());

				try {
					dao = new CampusDAO();

					dao.salvar(campus);

					JOptionPane.showMessageDialog(null, "Salvo com sucesso");

					carregarTabelaCampus();

					limparCamposCampus();

					tabbedPane.setEnabledAt(0, true);
					tabbedPane.setSelectedIndex(0);

				} catch (Exception erro) {

					JOptionPane.showMessageDialog(null, "Aconteceu erro: " + erro.getMessage());
				}
			}
		});
		btnSalvarCampus.setBounds(185, 309, 155, 55);
		pnAdicionar.add(btnSalvarCampus);

		JButton btnAlterarCampus = new JButton("Editar");
		btnAlterarCampus.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		btnAlterarCampus.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				int linhaSelecionada = tablePolos.getSelectedRow();

				if (linhaSelecionada == -1) {
					JOptionPane.showMessageDialog(null, "Selecione um campus para alterar.");
					return;
				}
				String id = tablePolos.getValueAt(linhaSelecionada, 0).toString();
				String nome = tablePolos.getValueAt(linhaSelecionada, 1).toString();
				String cep = tablePolos.getValueAt(linhaSelecionada, 2).toString();
				String logradouro = tablePolos.getValueAt(linhaSelecionada, 3).toString();
				String numero = tablePolos.getValueAt(linhaSelecionada, 4).toString();
				String municipio = tablePolos.getValueAt(linhaSelecionada, 5).toString();
				String provincia = tablePolos.getValueAt(linhaSelecionada, 6).toString();
				String uf = tablePolos.getValueAt(linhaSelecionada, 7).toString();

				txtIdCampusAlterar.setText(id);
				txtNomeCampusAlterar.setText(nome);
				txtCepCampusAlterar.setText(cep);
				txtEnderecoCampusAlterar.setText(logradouro);
				txtNumeroCampusAlterar.setText(numero);
				cbEstadoCampusAlterar.setSelectedItem(provincia);
				txtUFCampusAlterar.setText(uf);

				// Instancia a classe da API caso ela ainda não tenha sido usada
				if (buscaApi == null) {
					buscaApi = new BuscaPorAPI();
				}
				
				cbCidadeCampusAlterar.setModel(
						new DefaultComboBoxModel(buscaApi.buscarCidadesPorSigla(txtUFCampusAlterar.getText()).toArray()));
				cbCidadeCampusAlterar.setSelectedItem(municipio);

				// Desabilitar edição em campos preenchidos pela API
				txtEnderecoCampusAlterar.setEnabled(false);
				cbEstadoCampusAlterar.setEnabled(false);
				cbCidadeCampusAlterar.setEnabled(false);

				tabbedPane.setEnabledAt(2, true);
				tabbedPane.setSelectedIndex(2);

				tabbedPane.setEnabledAt(0, false);
			}
		});
		btnAlterarCampus.setBounds(290, 315, 130, 60);
		pnVisualizar.add(btnAlterarCampus);

		JPanel pnAlterar = new JPanel();
		pnAlterar.setBackground(new Color(255, 128, 128));
		tabbedPane.addTab("Alterar", null, pnAlterar, null);
		pnAlterar.setLayout(null);

		tabbedPane.setEnabledAt(2, false);

		JLabel lblNomeCampusAlterar = new JLabel("Nome Completo:");
		lblNomeCampusAlterar.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		lblNomeCampusAlterar.setBounds(185, 45, 155, 25);
		pnAlterar.add(lblNomeCampusAlterar);

		txtNomeCampusAlterar = new JTextField();
		txtNomeCampusAlterar.setFont(new Font("Perpetua", Font.PLAIN, 18));
		txtNomeCampusAlterar.setColumns(10);
		txtNomeCampusAlterar.setBounds(312, 44, 401, 26);
		pnAlterar.add(txtNomeCampusAlterar);

		JLabel lblEnderecoCampusAlterar = new JLabel("Logradouro:");
		lblEnderecoCampusAlterar.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		lblEnderecoCampusAlterar.setBounds(70, 152, 118, 25);
		pnAlterar.add(lblEnderecoCampusAlterar);

		txtEnderecoCampusAlterar = new JTextField();
		txtEnderecoCampusAlterar.setFont(new Font("Dialog", Font.PLAIN, 12));
		txtEnderecoCampusAlterar.setColumns(10);
		txtEnderecoCampusAlterar.setBounds(161, 153, 298, 26);
		pnAlterar.add(txtEnderecoCampusAlterar);

		JLabel lblCidadeCampusAlterar = new JLabel("Município:");
		lblCidadeCampusAlterar.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		lblCidadeCampusAlterar.setBounds(70, 255, 96, 25);
		pnAlterar.add(lblCidadeCampusAlterar);

		cbCidadeCampusAlterar = new JComboBox();
		cbCidadeCampusAlterar.setFont(new Font("Perpetua", Font.PLAIN, 15));
		cbCidadeCampusAlterar.setBounds(161, 255, 298, 26);
		pnAlterar.add(cbCidadeCampusAlterar);

		JLabel lblUfCampusAlterar = new JLabel("UF:");
		lblUfCampusAlterar.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		lblUfCampusAlterar.setBounds(469, 200, 32, 25);
		pnAlterar.add(lblUfCampusAlterar);

		txtUFCampusAlterar = new JTextField();
		txtUFCampusAlterar.setFont(new Font("Dialog", Font.PLAIN, 15));
		txtUFCampusAlterar.setEditable(false);
		txtUFCampusAlterar.setColumns(10);
		txtUFCampusAlterar.setBounds(497, 200, 84, 25);
		pnAlterar.add(txtUFCampusAlterar);

		JLabel lblCepCampusAlterar = new JLabel("CEP:");
		lblCepCampusAlterar.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		lblCepCampusAlterar.setBounds(70, 103, 72, 25);
		pnAlterar.add(lblCepCampusAlterar);

		txtCepCampusAlterar = new JFormattedTextField();
		txtCepCampusAlterar.setFont(new Font("Perpetua", Font.PLAIN, 18));
		txtCepCampusAlterar.setBounds(105, 102, 294, 26);
		pnAlterar.add(txtCepCampusAlterar);

		AplicarMascaras.aplicar(txtCepCampusAlterar, "CEP");

		JButton btnBuscarCepCampusAlterar = new JButton("BUSCAR");
		btnBuscarCepCampusAlterar.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				buscaApi = new BuscaPorAPI();

				// Classe para representar o Endereço na busca por API
				Endereco endereco = new Endereco();

				try {

					String cepDigitado = txtCepCampusAlterar.getText().replace("-", "").trim();

					if (!validarCampos.cep(txtCepCampusAlterar.getText()))
						return;

					endereco = buscaApi.buscarEnderecoPorCEP(cepDigitado);

					if (endereco == null) {
						JOptionPane.showMessageDialog(null, "CEP não encontrado. Verifique e tente novamente.");
						return;
					}

					txtEnderecoCampusAlterar.setText(endereco.getLogradouro() + " - " + endereco.getBairro());
					txtEnderecoCampusAlterar.setEnabled(false);
					txtUFCampusAlterar.setText(endereco.getSiglaUf());
					cbEstadoCampusAlterar.setSelectedItem(endereco.getProvinciaEstado());
					cbEstadoCampusAlterar.setEnabled(false);
					cbCidadeCampusAlterar.removeAllItems();
					List<String> cidades = buscaApi.buscarCidadesPorSigla(endereco.getSiglaUf());
					cbCidadeCampusAlterar.setModel(new DefaultComboBoxModel(cidades.toArray()));
					cbCidadeCampusAlterar.setEnabled(false);

					String cidadeEndereco = buscaApi.normalizar(endereco.getMunicipio());
					for (String cidadeLista : cidades) {
						if (buscaApi.normalizar(cidadeLista).equals(cidadeEndereco)) {
							cbCidadeCampusAlterar.setSelectedItem(cidadeLista);
							break;
						}
					}
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "Erro ao buscar o CEP: " + ex.getMessage());
				}
			}
		});
		btnBuscarCepCampusAlterar.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		btnBuscarCepCampusAlterar.setBounds(431, 98, 150, 38);
		pnAlterar.add(btnBuscarCepCampusAlterar);

		JLabel lblNumeroCampusAlterar = new JLabel("Nº:");
		lblNumeroCampusAlterar.setFont(new Font("Segoe Ui", Font.PLAIN, 15));
		lblNumeroCampusAlterar.setBounds(469, 152, 72, 25);
		pnAlterar.add(lblNumeroCampusAlterar);

		txtNumeroCampusAlterar = new JTextField();
		txtNumeroCampusAlterar.setFont(new Font("Dialog", Font.PLAIN, 16));
		txtNumeroCampusAlterar.setColumns(10);
		txtNumeroCampusAlterar.setBounds(497, 152, 84, 25);
		pnAlterar.add(txtNumeroCampusAlterar);

		JButton btnAlterarCampusGravar = new JButton("Gravar Alterações");
		btnAlterarCampusGravar.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				campus = new Campus();

				if (txtIdCampusAlterar.getText().isEmpty() || txtNomeCampusAlterar.getText().isEmpty()
						|| txtCepCampusAlterar.getText().isEmpty()) {

					JOptionPane.showMessageDialog(null, "Preencha todos os campos obrigatórios.");
					return;
				}

				campus.setCodigoPolo(Integer.parseInt(txtIdCampusAlterar.getText()));
				campus.setNomePolo(txtNomeCampusAlterar.getText());
				campus.setCepPolo(txtCepCampusAlterar.getText());
				campus.setLogradouroPolo(txtEnderecoCampusAlterar.getText());
				campus.setNumeroPolo(Integer.parseInt(txtNumeroCampusAlterar.getText()));
				campus.setMunicipioPolo(cbCidadeCampusAlterar.getSelectedItem().toString());
				campus.setEstadoPolo(cbEstadoCampusAlterar.getSelectedItem().toString());
				campus.setUfPolo(txtUFCampusAlterar.getText());

				try {
					dao = new CampusDAO();

					dao.alterar(campus);

					JOptionPane.showMessageDialog(null, "Alterado com sucesso!");

					carregarTabelaCampus();

					limparCamposCampus();

					tabbedPane.setEnabledAt(0, true);
					tabbedPane.setSelectedIndex(0);

				} catch (Exception erro) {

					JOptionPane.showMessageDialog(null, "Aconteceu erro: " + erro.getMessage());
				}
			}
		});
		btnAlterarCampusGravar.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		btnAlterarCampusGravar.setBounds(185, 309, 181, 55);
		pnAlterar.add(btnAlterarCampusGravar);

		JLabel lblEstadoCampusAlterar = new JLabel("Estado:");
		lblEstadoCampusAlterar.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		lblEstadoCampusAlterar.setBounds(70, 200, 72, 25);
		pnAlterar.add(lblEstadoCampusAlterar);

		cbEstadoCampusAlterar = new JComboBox();
		cbEstadoCampusAlterar.setFont(new Font("Dialog", Font.PLAIN, 16));
		cbEstadoCampusAlterar.setBounds(161, 199, 298, 26);
		pnAlterar.add(cbEstadoCampusAlterar);

		// Adicionei os estados manualmente na ComboBox para evitar chamar a API
		cbEstadoCampusAlterar.setModel(new DefaultComboBoxModel(new String[] { "Selecione uma opção:", "Acre",
				"Alagoas", "Amapá", "Amazonas", "Bahia", "Ceará", "Distrito Federal", "Espírito Santo", "Goiás",
				"Maranhão", "Mato Grosso do Sul", "Mato Grosso", "Minas Gerais", "Pará", "Paraíba", "Paraná",
				"Pernambuco", "Piauí", "Rio de Janeiro", "Rio Grande do Norte", "Rio Grande do Sul", "Rondônia",
				"Roraima", "Santa Catarina", "São Paulo", "Sergipe", "Tocantins" }));

		cbEstadoCampusAlterar.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {

				// Classe que tem os métodos para buscar na API
				BuscaPorAPI buscaApi = new BuscaPorAPI();

				if (e.getStateChange() == ItemEvent.SELECTED) {

					String estadoSelecionado = e.getItem().toString();

					if (!estadoSelecionado.equals("Selecione uma Opção:")) {
						try {

							txtUFCampusAlterar.setText(buscaApi.buscarSiglaPorEstado(estadoSelecionado));

							cbCidadeCampusAlterar.removeAllItems();

							cbCidadeCampusAlterar.setModel(new DefaultComboBoxModel(
									buscaApi.buscarCidadesPorSigla(txtUFCampusAlterar.getText()).toArray()));
						} catch (Exception ex) {

							ex.printStackTrace();
						}
					}
				}
			}
		});

		JLabel lblIdCampusAlterar = new JLabel("ID:");
		lblIdCampusAlterar.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		lblIdCampusAlterar.setBounds(78, 45, 51, 25);
		pnAlterar.add(lblIdCampusAlterar);

		txtIdCampusAlterar = new JTextField();
		txtIdCampusAlterar.setFont(new Font("Perpetua", Font.PLAIN, 18));
		txtIdCampusAlterar.setEditable(false);
		txtIdCampusAlterar.setColumns(10);
		txtIdCampusAlterar.setBounds(105, 44, 72, 26);
		pnAlterar.add(txtIdCampusAlterar);

		JButton btnCancelarAlterar = new JButton("Voltar");
		btnCancelarAlterar.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				limparCamposCampus();

				tabbedPane.setEnabledAt(0, true);
				tabbedPane.setSelectedIndex(0);

				tabbedPane.setEnabledAt(2, false);
			}
		});
		btnCancelarAlterar.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		btnCancelarAlterar.setBounds(404, 309, 155, 55);
		pnAlterar.add(btnCancelarAlterar);

		JLabel lblIdCampus = new JLabel("ID:");
		lblIdCampus.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		lblIdCampus.setBounds(78, 45, 51, 25);
		pnAdicionar.add(lblIdCampus);

		txtIdCampus = new JTextField();
		txtIdCampus.setFont(new Font("Perpetua", Font.PLAIN, 18));
		txtIdCampus.setEnabled(false);
		txtIdCampus.setText("Auto");
		txtIdCampus.setColumns(10);
		txtIdCampus.setBounds(105, 44, 72, 26);
		pnAdicionar.add(txtIdCampus);

		JButton btnCancelarCampus = new JButton("Voltar");
		btnCancelarCampus.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				limparCamposCampus();

				tabbedPane.setEnabledAt(0, true);
				tabbedPane.setSelectedIndex(0);

				tabbedPane.setEnabledAt(1, false);
			}
		});
		btnCancelarCampus.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		btnCancelarCampus.setBounds(404, 309, 155, 55);
		pnAdicionar.add(btnCancelarCampus);

		carregarTabelaCampus();

	}

	private void carregarTabelaCampus() {
		try {
			dao = new CampusDAO();
			List<Campus> lista = dao.listarTodos();

			modeloTabela.setRowCount(0);

			for (Campus p : lista) {
				modeloTabela.addRow(new Object[] { p.getCodigoPolo(), p.getNomePolo(), p.getCepPolo(),
						p.getLogradouroPolo(), p.getNumeroPolo(), p.getMunicipioPolo(), p.getEstadoPolo(), p.getUfPolo() });
			}
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Erro ao listar campus: " + e.getMessage());
		}
	}

	private void limparCamposCampus() {

		txtIdCampus.setText("Auto");
		txtNomeCampus.setText("");
		txtCepCampus.setText("");
		txtEnderecoCampus.setText("");
		txtNumeroCampus.setText("");
		cbCidadeCampus.setSelectedIndex(-1);
		cbEstadoCampus.setSelectedIndex(0);
		txtUFCampus.setText("");

		txtEnderecoCampus.setEnabled(true);
		cbEstadoCampus.setEnabled(true);
		cbCidadeCampus.setEnabled(true);

		txtIdCampusAlterar.setText("");
		txtNomeCampusAlterar.setText("");
		txtCepCampusAlterar.setText("");
		txtEnderecoCampusAlterar.setText("");
		txtNumeroCampusAlterar.setText("");
		cbCidadeCampusAlterar.setSelectedIndex(-1);
		cbEstadoCampusAlterar.setSelectedIndex(0);
		txtUFCampusAlterar.setText("");

		txtEnderecoCampusAlterar.setEnabled(true);
		cbEstadoCampusAlterar.setEnabled(true);
		cbCidadeCampusAlterar.setEnabled(true);
	}
}