# 🎓 Sistema Acadêmico - POO

Um sistema de gerenciamento acadêmico desenvolvido em Java para desktop, focado na aplicação prática dos conceitos de Programação Orientada a Objetos (POO). O projeto permite o gerenciamento de alunos, cursos, disciplinas e a geração automatizada de boletins acadêmicos em formato PDF.

## 🚀 Funcionalidades
* Cadastro e consulta de alunos, cursos e disciplinas.
* Lançamento e cálculo automático de notas e faltas.
* Validação de aprovação/reprovação (média >= 6.0 e faltas limite de 20).
* Geração e exportação de Boletim Acadêmico em PDF a partir de templates HTML.

## 🛠️ Tecnologias Utilizadas
* **Linguagem:** Java (utilizando Text Blocks, requer Java 15+)
* **Banco de Dados:** MySQL (via XAMPP)
* **Bibliotecas Adicionais:** 
  * `mysql-connector-java`: Driver JDBC para conexão com o banco.
  * `iTextPDF 5` e `XMLWorker`: Para conversão do layout HTML e emissão dos boletins em PDF.

## ⚙️ Como Executar o Projeto

1. **Banco de Dados:**
   * Inicie o Apache e o MySQL no XAMPP.
   * Crie o banco de dados `bd_sistema_academico` executando o script SQL fornecido na pasta do projeto.
   * *Nota: O projeto está configurado para rodar na porta 3307.*

2. **Configuração da IDE (VS Code / Eclipse):**
   * Clone este repositório.
   * Adicione os arquivos `.jar` (`mysql-connector`, `itextpdf` e `xmlworker`) localizados na pasta `lib` ao *Build Path* / *Referenced Libraries* do seu projeto.
   * Execute a classe principal para iniciar a interface gráfica.

## 👨‍💻 Autores e Créditos

Projeto desenvolvido como requisito acadêmico para o curso de Tecnologia da Informação na **Fatec Guarulhos**, sob orientação do professor **Jadir Custodio Mendonça Junior**.

**Equipe de Desenvolvimento:**
* Luccas Moreira Rodrigues
* Arthur Germano
* Davi de Souza Públio
* João Antonio Freitas Lima
* Matheus Silkinaite de Brito