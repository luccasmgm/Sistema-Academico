package br.fatec.sistemaacademico.service;

import java.io.ByteArrayInputStream;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

import com.itextpdf.text.Document;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.tool.xml.XMLWorkerHelper;

import br.fatec.sistemaacademico.dao.AlunoDAO;
import br.fatec.sistemaacademico.dao.AlunoNotaFaltaDAO;
import br.fatec.sistemaacademico.dao.CursoDAO;
import br.fatec.sistemaacademico.dao.DisciplinaDAO;
import br.fatec.sistemaacademico.model.Aluno;
import br.fatec.sistemaacademico.model.AlunoNotaFalta;
import br.fatec.sistemaacademico.model.Curso;

public class BoletimService {

	private AlunoDAO alunoDAO;
	private AlunoNotaFaltaDAO nfDAO;
	private CursoDAO cursoDAO;
	private DisciplinaDAO disciplinaDAO;

	public BoletimService() throws Exception {
		this.alunoDAO = new AlunoDAO();
		this.nfDAO = new AlunoNotaFaltaDAO();
		this.cursoDAO = new CursoDAO();
		this.disciplinaDAO = new DisciplinaDAO();
	}

	public String gerarBoletimHtml(long raAluno) throws Exception {

		Aluno aluno = alunoDAO.consultar(raAluno);
		Curso curso = cursoDAO.consultar(aluno.getIdFormacao());
		List<Integer> idsAlunoDisc = alunoDAO.buscarIdsAlunoDisciplinaPorRa(raAluno);

		StringBuilder html = new StringBuilder();

		int anoAtual = java.time.LocalDate.now().getYear();
		String dataCompleta = java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));

		html.append("""
				<html>
				<head>
				<style>
				body {
				    font-family: 'Helvetica Neue', Helvetica, Arial, sans-serif;
				    margin: 30px;
				    font-size: 13px;
				    color: #333333;
				}
				.header {
				    text-align: center;
				    border-bottom: 3px solid #2C3E50;
				    padding-bottom: 15px;
				    margin-bottom: 25px;
				}
				.title {
				    font-size: 24px;
				    font-weight: bold;
				    color: #2C3E50;
				    letter-spacing: 2px;
				    margin-bottom: 5px;
				}
				.subtitle {
				    font-size: 14px;
				    color: #7F8C8D;
				}
				.info-box {
				    border: 1px solid #BDC3C7;
				    background-color: #ECF0F1;
				    padding: 15px;
				    margin-bottom: 25px;
				    border-radius: 5px;
				}
				.info-box p {
				    margin: 5px 0;
				}
				table {
				    width: 100%;
				    border-collapse: collapse;
				    margin-top: 15px;
				}
				th {
				    background-color: #2C3E50;
				    color: #FFFFFF;
				    padding: 10px;
				    border: 1px solid #34495E;
				    text-align: center;
				}
				td {
				    padding: 8px;
				    border: 1px solid #BDC3C7;
				    text-align: center;
				}
				tr:nth-child(even) {
				    background-color: #F9F9F9;
				}
				.disciplina-col {
				    text-align: left;
				    font-weight: bold;
				    color: #2C3E50;
				}
				.aprovado {
				    color: #27AE60;
				    font-weight: bold;
				}
				.reprovado {
				    color: #C0392B;
				    font-weight: bold;
				}
				.footer {
				    margin-top: 40px;
				    font-size: 11px;
				    text-align: center;
				    color: #95A5A6;
				    border-top: 1px solid #BDC3C7;
				    padding-top: 10px;
				}
				</style>
				</head>
				<body>

				<div class='header'>
				    <div class='title'>BOLETIM ACADÊMICO</div>
				    <div class='subtitle'>Ano Letivo """ + anoAtual + """
				    </div>
				</div>
				""");

		html.append("<div class='info-box'>");
		html.append("<p><b>Nome do Aluno:</b> " + aluno.getNomeEstudante() + "</p>");
		html.append("<p><b>Registro Acadêmico (RA):</b> " + aluno.getMatriculaId() + "</p>");
		html.append("<p><b>Curso Matriculado:</b> " + curso.getNomeFormacao() + "</p>");
		html.append("</div>");

		html.append("""
				<table>
				<tr>
				<th style="text-align: left;">Disciplina</th>
				<th>Nota 1</th>
				<th>Nota 2</th>
				<th>Média</th>
				<th>Faltas</th>
				<th>Situação</th>
				</tr>
				""");

		for (int idAD : idsAlunoDisc) {
			AlunoNotaFalta nf = nfDAO.buscarPorAlunoDisciplina(idAD);
			String disciplinaNome = disciplinaDAO.buscarNomeDisciplinaPorAlunoDisciplina(idAD);

			double n1 = nf.getAvaliacao1();
			double n2 = nf.getAvaliacao2();
			double media = (n1 + n2) / 2.0;
			int faltas = nf.getQuantidadeAusencias();

			String situacao;
			
			// 1. Validação de faltas (mais de 20 ausências reprova direto)
			if (faltas > 20) {
				situacao = "<span class='reprovado'>REPROVADO POR FALTAS</span>";
			} 
			// 2. Se as faltas estiverem OK, valida pela média maior ou igual a 6
			else if (media >= 6.0) {
				situacao = "<span class='aprovado'>APROVADO</span>";
			} 
			// 3. Caso contrário, reprovado por nota
			else {
				situacao = "<span class='reprovado'>REPROVADO POR NOTA</span>";
			}

			html.append("<tr>");
			html.append("<td class='disciplina-col'>" + disciplinaNome + "</td>");
			html.append("<td>" + String.format("%.2f", n1) + "</td>");
			html.append("<td>" + String.format("%.2f", n2) + "</td>");
			html.append("<td>" + String.format("%.2f", media) + "</td>");
			html.append("<td>" + faltas + "</td>");
			html.append("<td>" + situacao + "</td>");
			html.append("</tr>");
		}

		html.append("""
				</table>

				<div class='footer'>
				Emitido em """ + dataCompleta + """
				 via Sistema Acadêmico - Documento sem valor oficial
				</div>

				</body>
				</html>
				""");

		return html.toString();
	}

	public void gerarBoletimPDF(long raAluno, String caminhoArquivo) throws Exception {
		String html = gerarBoletimHtml(raAluno);

		Document document = new Document(PageSize.A4);
		PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(caminhoArquivo));
		document.open();

		XMLWorkerHelper.getInstance().parseXHtml(writer, document,
				new ByteArrayInputStream(html.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);

		document.close();
	}
}