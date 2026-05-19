package br.fatec.sistemaacademico.util;

import java.util.List;

import javax.swing.JComboBox;
import javax.swing.JOptionPane;

import br.fatec.sistemaacademico.dao.AlunoDisciplinaDAO;
import br.fatec.sistemaacademico.dao.CampusDAO;
import br.fatec.sistemaacademico.dao.CursoDAO;
import br.fatec.sistemaacademico.model.Campus;
import br.fatec.sistemaacademico.model.Curso;
import br.fatec.sistemaacademico.model.CursoDisciplina;

public class CarregarComboBox {

	public void carregarCampus(JComboBox combo, boolean incluirTodos) {
		combo.removeAllItems();

		if (incluirTodos)
			combo.addItem("Todos");
		else
			combo.addItem("Selecione uma opção");

		try {
			CampusDAO campusDAO = new CampusDAO();
			for (Campus c : campusDAO.listarTodos())
				combo.addItem(c);
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(null, "Erro ao carregar campus: " + ex.getMessage());
		}

		combo.setSelectedIndex(0);
	}

	public void carregarCursos(JComboBox combo, int idCampus, boolean incluirTodos) {
		combo.removeAllItems();

		if (incluirTodos)
			combo.addItem("Todos");
		else
			combo.addItem("Selecione uma opção");

		try {
			CursoDAO cursoDAO = new CursoDAO();
			for (Curso c : cursoDAO.listarPorCampus(idCampus))
				combo.addItem(c);
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(null, "Erro ao carregar cursos: " + ex.getMessage());
		}

		combo.setSelectedIndex(0);
	}

	public void carregarPeriodos(JComboBox combo, boolean incluirTodos) {
		try {
			combo.removeAllItems();

			if (incluirTodos)
				combo.addItem("Todos");
			else
				combo.addItem("Selecione uma opção");

			combo.addItem("Matutino");
			combo.addItem("Vespertino");
			combo.addItem("Noturno");

			combo.setSelectedIndex(0);
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(null, "Erro ao carregar períodos: " + ex.getMessage());
		}
	}

	public void carregarDisciplinasPorAluno(JComboBox combo, String ra) {
		try {
			combo.removeAllItems();

			combo.addItem("Selecione uma disciplina");

			AlunoDisciplinaDAO adDAO = new AlunoDisciplinaDAO();
			List<CursoDisciplina> lista = adDAO.listarDisciplinasPorAluno(Long.parseLong(ra));

			for (CursoDisciplina cd : lista) {
				combo.addItem(cd);
			}

			combo.setSelectedIndex(0);
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Erro ao carregar disciplinas: " + e.getMessage());
		}
	}

}