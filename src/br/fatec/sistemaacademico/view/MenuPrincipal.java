package br.fatec.sistemaacademico.view;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.UIManager;
import javax.swing.UIManager.LookAndFeelInfo;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Font;
import java.awt.Toolkit;

public class MenuPrincipal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	private JanelaEstudantes telaAlunos;

	public static void main(String[] args) {
		try {
			UIManager.setLookAndFeel("com.jtattoo.plaf.mcwin.McWinLookAndFeel");
		} catch (Exception e) {
			System.out.println("Falha ao iniciar o tema JTattoo. Usando tema padrão.");
		}
		
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MenuPrincipal frame = new MenuPrincipal();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public MenuPrincipal() {
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\davi\\Downloads\\Coruja.png"));
		setTitle("Sistema Acadêmico");
		setBackground(new Color(128, 128, 128));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 834, 580);

		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);

		JMenu mnAluno = new JMenu("Alunos");
		mnAluno.setFont(new Font("Arial Black", Font.PLAIN, 12));
		menuBar.add(mnAluno);

		JMenuItem mntmGerenciarAluno = new JMenuItem("Gerenciar");
		mntmGerenciarAluno.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				contentPane.removeAll();

				JanelaEstudantes painelGerenciarAlunos = new JanelaEstudantes();
				painelGerenciarAlunos.setBounds(0, 0, contentPane.getWidth(), contentPane.getHeight());
				contentPane.add(painelGerenciarAlunos);

				contentPane.revalidate();
				contentPane.repaint();
			}

		});
		mnAluno.add(mntmGerenciarAluno);

		JMenu mnCampus = new JMenu("Unidades");
		mnCampus.setFont(new Font("Arial Black", Font.PLAIN, 12));
		menuBar.add(mnCampus);

		JMenuItem mnGerenciarCampus = new JMenuItem("Gerenciar");
		mnGerenciarCampus.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				contentPane.removeAll();

				JanelaPolos painelCampus = new JanelaPolos();
				painelCampus.setBounds(0, 0, contentPane.getWidth(), contentPane.getHeight());
				contentPane.add(painelCampus);

				contentPane.revalidate();
				contentPane.repaint();
			}
		});
		mnCampus.add(mnGerenciarCampus);

		JMenu mnCurso = new JMenu("Cursos");
		mnCurso.setFont(new Font("Arial Black", Font.PLAIN, 12));
		menuBar.add(mnCurso);

		JMenuItem mntmGerenciarCurso = new JMenuItem("Gerenciar");
		mntmGerenciarCurso.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				contentPane.removeAll();

				JanelaFormacoes painelCurso = new JanelaFormacoes();
				painelCurso.setBounds(0, 0, contentPane.getWidth(), contentPane.getHeight());
				contentPane.add(painelCurso);

				contentPane.revalidate();
				contentPane.repaint();
			}
		});
		mnCurso.add(mntmGerenciarCurso);

		JMenu mnDisciplinas = new JMenu("Disciplinas");
		mnDisciplinas.setFont(new Font("Arial Black", Font.PLAIN, 12));
		menuBar.add(mnDisciplinas);

		JMenuItem mntmGerenciarDisciplinas = new JMenuItem("Gerenciar");
		mntmGerenciarDisciplinas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				contentPane.removeAll();

				JanelaMaterias painelDisciplina = new JanelaMaterias();
				painelDisciplina.setBounds(0, 0, contentPane.getWidth(), contentPane.getHeight());
				contentPane.add(painelDisciplina);

				contentPane.revalidate();
				contentPane.repaint();
			}
		});
		mnDisciplinas.add(mntmGerenciarDisciplinas);

		JMenu mnSair = new JMenu("Sair");
		mnSair.setFont(new Font("Arial Black", Font.PLAIN, 12));
		menuBar.add(mnSair);

		mnSair.addMouseListener(new java.awt.event.MouseAdapter() {
			@Override
			public void mouseClicked(java.awt.event.MouseEvent e) {
				int opcao = JOptionPane.showConfirmDialog(null, "Deseja realmente sair?", "Confirmação",
						JOptionPane.YES_NO_OPTION);
				if (opcao == JOptionPane.YES_OPTION) {
					System.exit(0);
				}
			}
		});

		contentPane = new JPanel();
		contentPane.setBackground(new Color(192, 192, 192));
		contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout());

		telaAlunos = new JanelaEstudantes();
		telaAlunos.setBackground(new Color(128, 128, 128));
		contentPane.add(telaAlunos, BorderLayout.CENTER);
	}
}