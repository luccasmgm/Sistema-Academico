# Sistema Acadêmico - Fatec

Um sistema de gestão acadêmica desktop desenvolvido em Java. Este projeto aplica o padrão de arquitetura MVC (Model-View-Controller) e realiza o gerenciamento completo de alunos, disciplinas, polos educacionais e notas.

## Funcionalidades

* **Gestão de Alunos:** Cadastro, alteração, exclusão e consulta de estudantes.
* **Gestão Acadêmica:** Controle de polos/unidades, cursos e turmas.
* **Avaliações e Frequência:** Lançamento de notas (Avaliação 1 e 2) e controle de faltas.
* **Integração com API Externa:** Busca automática de endereço (logradouro, bairro, cidade, estado) a partir do CEP via API ViaCEP.
* **Emissão de Boletim:** Geração automática e visualização de boletim acadêmico em formato HTML.

## Tecnologias Utilizadas

* **Java SE (Swing / WindowBuilder):** Criação da interface gráfica e lógica de negócios.
* **MySQL:** Banco de dados relacional para persistência de dados.
* **JDBC:** Comunicação e transações com o banco de dados.
* **Padrão MVC:** Organização estrutural em pacotes (`model`, `view`, `dao`, `util`, `service`).

## Como executar o projeto

1. Clone este repositório: `git clone https://github.com/publiodavi/project-sistema-academico.git`
2. Importe o projeto na sua IDE (Eclipse, IntelliJ, etc.).
3. Configure o banco de dados MySQL executando os scripts `.sql` localizados na raiz do projeto (`bd_sistema_academico.sql`).
4. Ajuste as credenciais do banco de dados (usuário e senha) no ficheiro `src/br/fatec/sistemaacademico/util/ConnectionFactory.java`.
5. Execute a classe `MenuPrincipal.java` para abrir o sistema.
6. Certifique-se de ter o Java na versão 21+ na sua máquina.

## Equipe de Desenvolvimento

Projeto desenvolvido pelos alunos da FATEC Guarulhos e orientados pelo professor Jadir Custodio Mendonça Junior:
* Arthur Germano
* Davi de Souza Públio
* João Antonio Freitas Lima
* Luccas Moreira Rodrigues
* Matheus Silkinaite de Brito