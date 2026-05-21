-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Tempo de geração: 21/05/2026 às 23:03
-- Versão do servidor: 10.4.32-MariaDB
-- Versão do PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Banco de dados: `bd_sistema_academico`
--

-- --------------------------------------------------------

--
-- Estrutura para tabela `desempenho_estudante`
--

CREATE TABLE `desempenho_estudante` (
  `id_geral` int(11) NOT NULL,
  `codigo_matricula_materia` int(11) NOT NULL,
  `avaliacao_1` decimal(5,2) DEFAULT NULL,
  `avaliacao_2` decimal(5,2) DEFAULT NULL,
  `quantidade_ausencias` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Despejando dados para a tabela `desempenho_estudante`
--

INSERT INTO `desempenho_estudante` (`id_geral`, `codigo_matricula_materia`, `avaliacao_1`, `avaliacao_2`, `quantidade_ausencias`) VALUES
(27, 27, 9.50, 10.00, 0),
(28, 28, 9.00, 9.50, 1),
(29, 29, 10.00, 9.50, 0),
(30, 30, 8.50, 9.00, 2),
(31, 31, 8.50, 8.00, 0),
(32, 32, 8.50, 9.00, 1),
(33, 33, 9.00, 8.50, 1),
(34, 34, 9.50, 9.00, 0),
(35, 35, 9.00, 9.50, 2),
(36, 36, 8.00, 8.50, 3),
(37, 37, 9.00, 9.00, 0),
(38, 38, 8.50, 9.50, 1),
(39, 39, 5.00, 4.50, 5),
(40, 40, 6.00, 6.00, 1),
(41, 41, 0.00, 0.00, 0),
(42, 42, 0.00, 0.00, 0);

-- --------------------------------------------------------

--
-- Estrutura para tabela `estudantes`
--

CREATE TABLE `estudantes` (
  `matricula_id` bigint(20) UNSIGNED NOT NULL,
  `nome_estudante` varchar(50) NOT NULL,
  `telefone_celular` varchar(15) DEFAULT NULL,
  `data_nascimento` varchar(10) DEFAULT NULL,
  `registro_cpf` varchar(14) DEFAULT NULL,
  `endereco_email` varchar(100) DEFAULT NULL,
  `logradouro` varchar(255) DEFAULT NULL,
  `numero_residencia` int(10) UNSIGNED DEFAULT NULL,
  `codigo_postal` char(9) DEFAULT NULL,
  `municipio` varchar(100) DEFAULT NULL,
  `provincia_estado` varchar(50) DEFAULT NULL,
  `sigla_uf` char(2) DEFAULT NULL,
  `id_formacao` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Despejando dados para a tabela `estudantes`
--

INSERT INTO `estudantes` (`matricula_id`, `nome_estudante`, `telefone_celular`, `data_nascimento`, `registro_cpf`, `endereco_email`, `logradouro`, `numero_residencia`, `codigo_postal`, `municipio`, `provincia_estado`, `sigla_uf`, `id_formacao`) VALUES
(1670482400000, 'Pedrinho Inho Teste Teste', '(11) 99999-9999', '01/01/2000', '000.000.000-00', 'teste@email.com', 'Rua Teste', 123, '07000-000', 'Guarulhos', 'São Paulo', 'SP', 1),
(1670482419384, 'Arthur Germano', '(11) 98762-3419', '2002-03-15', '482.913.748-12', 'arthur.germano@fatec.sp.gov.br', 'Praça Tereza Cristina - Centro', 142, '07023-070', 'Guarulhos', 'São Paulo', 'SP', 1),
(1670482430492, 'João Antonio Freitas Lima', '(11) 96321-4475', '10/07/2003', '128.475.928-03', 'joao.lima@fatec.sp.gov.br', 'Av. Tiradentes', 47, '01124-010', 'São Paulo', 'São Paulo', 'SP', 1),
(1670482457103, 'Luccas Moreira Rodrigues', '(11) 98901-2234', '22/11/2002', '502.834.192-76', 'luccas.rodrigues@fatec.sp.gov.br', 'Rua Carlos de Campos', 1093, '08773-000', 'Mogi das Cruzes', 'São Paulo', 'SP', 1),
(1670482485721, 'Davi de Souza Públio', '(11) 97145-9088', '28/03/2004', '395.102.837-99', 'davi.publio@fatec.sp.gov.br', 'Rua Jamil João Zarif', 885, '07140-000', 'Guarulhos', 'São Paulo', 'SP', 1),
(1670482492647, 'Matheus Silkinaite de Brito', '(11) 95488-1290', '05/05/2001', '274.958.310-45', 'matheus.brito@fatec.sp.gov.br', 'Av. Águia de Haia', 214, '03694-000', 'São Paulo', 'São Paulo', 'SP', 1),
(9321893193819, 'Rony Rustico', '(11) 92839-2831', '2000-12-06', '182.837.183-71', 'rony@rustico.com.br', 'Travessa Leão XIII - Campina', 3213, '66010-130', 'Belém', 'Pará', 'PA', 7);

-- --------------------------------------------------------

--
-- Estrutura para tabela `formacao_academica`
--

CREATE TABLE `formacao_academica` (
  `id_formacao` int(11) NOT NULL,
  `nome_formacao` varchar(100) NOT NULL,
  `codigo_polo` int(11) NOT NULL,
  `turno_aula` enum('Matutino','Vespertino','Noturno') NOT NULL,
  `quantidade_semestres` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Despejando dados para a tabela `formacao_academica`
--

INSERT INTO `formacao_academica` (`id_formacao`, `nome_formacao`, `codigo_polo`, `turno_aula`, `quantidade_semestres`) VALUES
(1, 'ADS - Análise e Desenvolvimento de Sistemas', 1, 'Noturno', 6),
(2, 'DSM - Desenvolvimento de Software Multiplataforma', 1, 'Matutino', 6),
(3, 'GTI - Gestão da Tecnologia da Informação', 2, 'Noturno', 6),
(4, 'Segurança da Informação', 3, 'Noturno', 6),
(5, 'Logística', 4, 'Vespertino', 6),
(6, 'Jogos Digitais', 6, 'Matutino', 6),
(7, 'Curso de Futebol', 1, 'Vespertino', 1);

-- --------------------------------------------------------

--
-- Estrutura para tabela `grade_curricular`
--

CREATE TABLE `grade_curricular` (
  `id_geral` int(11) NOT NULL,
  `id_formacao` int(11) NOT NULL,
  `codigo_materia` int(11) NOT NULL,
  `periodo_letivo` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Despejando dados para a tabela `grade_curricular`
--

INSERT INTO `grade_curricular` (`id_geral`, `id_formacao`, `codigo_materia`, `periodo_letivo`) VALUES
(1, 1, 1, 1),
(2, 1, 2, 2),
(3, 1, 3, 3),
(4, 1, 4, 2),
(5, 2, 1, 1),
(6, 2, 2, 2),
(7, 2, 9, 1),
(8, 2, 10, 3),
(9, 3, 2, 1),
(10, 3, 5, 2),
(11, 3, 10, 2),
(12, 4, 6, 1),
(13, 4, 7, 2),
(14, 4, 5, 3),
(15, 6, 1, 1),
(16, 6, 4, 2),
(17, 6, 9, 1),
(18, 7, 10, 1),
(19, 7, 11, 1);

-- --------------------------------------------------------

--
-- Estrutura para tabela `materia`
--

CREATE TABLE `materia` (
  `codigo_materia` int(11) NOT NULL,
  `titulo_materia` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Despejando dados para a tabela `materia`
--

INSERT INTO `materia` (`codigo_materia`, `titulo_materia`) VALUES
(1, 'Algoritmos'),
(2, 'Banco de Dados'),
(3, 'Engenharia de Software'),
(4, 'Programação Orientada a Objetos'),
(5, 'Sistemas Operacionais'),
(6, 'Redes de Computadores'),
(7, 'Segurança de Sistemas'),
(8, 'Cálculo Aplicado'),
(9, 'Interface Homem-Computador'),
(10, 'Metodologias Ágeis'),
(11, 'Faltas de Trivela');

-- --------------------------------------------------------

--
-- Estrutura para tabela `matricula_materia`
--

CREATE TABLE `matricula_materia` (
  `id_geral` int(11) NOT NULL,
  `matricula_id` bigint(20) UNSIGNED NOT NULL,
  `codigo_grade` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Despejando dados para a tabela `matricula_materia`
--

INSERT INTO `matricula_materia` (`id_geral`, `matricula_id`, `codigo_grade`) VALUES
(27, 1670482485721, 1),
(28, 1670482485721, 2),
(29, 1670482485721, 3),
(30, 1670482430492, 1),
(31, 1670482430492, 2),
(32, 1670482430492, 3),
(33, 1670482457103, 1),
(34, 1670482457103, 2),
(35, 1670482457103, 3),
(36, 1670482492647, 1),
(37, 1670482492647, 2),
(38, 1670482492647, 3),
(39, 1670482400000, 1),
(40, 1670482400000, 2),
(41, 9321893193819, 19),
(42, 9321893193819, 18);

-- --------------------------------------------------------

--
-- Estrutura para tabela `polo_educacional`
--

CREATE TABLE `polo_educacional` (
  `codigo_polo` int(11) NOT NULL,
  `nome_polo` varchar(100) NOT NULL,
  `codigo_postal` varchar(9) NOT NULL,
  `logradouro` varchar(255) DEFAULT NULL,
  `numero_residencia` int(10) UNSIGNED DEFAULT NULL,
  `municipio` varchar(100) DEFAULT NULL,
  `provincia_estado` varchar(50) DEFAULT NULL,
  `sigla_uf` varchar(2) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Despejando dados para a tabela `polo_educacional`
--

INSERT INTO `polo_educacional` (`codigo_polo`, `nome_polo`, `codigo_postal`, `logradouro`, `numero_residencia`, `municipio`, `provincia_estado`, `sigla_uf`) VALUES
(1, 'Fatec Guarulhos', '07023-070', 'Av. Salgado Filho', 3500, 'Guarulhos', 'São Paulo', 'SP'),
(2, 'Fatec São Paulo', '01124-010', 'Av. Tiradentes', 600, 'São Paulo', 'São Paulo', 'SP'),
(3, 'Fatec Zona Leste', '03694-000', 'Av. Águia de Haia', 2600, 'São Paulo', 'São Paulo', 'SP'),
(4, 'Fatec Mogi das Cruzes', '08773-000', 'Rua Carlos de Campos', 30, 'Mogi das Cruzes', 'São Paulo', 'SP'),
(5, 'Fatec Baixada Santista', '11015-002', 'Av. Conselheiro Nébias', 589, 'Santos', 'São Paulo', 'SP'),
(6, 'Fatec São Caetano do Sul', '09540-400', 'Rua Bell Aliança', 225, 'São Caetano do Sul', 'São Paulo', 'SP');

-- --------------------------------------------------------

--
-- Estrutura stand-in para view `v_consulta_estudantes`
-- (Veja abaixo para a visão atual)
--
CREATE TABLE `v_consulta_estudantes` (
`matricula_id` bigint(20) unsigned
,`nome` varchar(50)
,`endereco_email` varchar(100)
,`logradouro` varchar(255)
,`municipio` varchar(100)
,`provincia_estado` varchar(50)
,`sigla_uf` char(2)
,`data_nascimento_formatada` varchar(10)
,`cpf_formatado` varchar(14)
,`celular_formatado` varchar(15)
);

-- --------------------------------------------------------

--
-- Estrutura para view `v_consulta_estudantes`
--
DROP TABLE IF EXISTS `v_consulta_estudantes`;

CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `v_consulta_estudantes`  AS SELECT `estudantes`.`matricula_id` AS `matricula_id`, `estudantes`.`nome_estudante` AS `nome`, `estudantes`.`endereco_email` AS `endereco_email`, `estudantes`.`logradouro` AS `logradouro`, `estudantes`.`municipio` AS `municipio`, `estudantes`.`provincia_estado` AS `provincia_estado`, `estudantes`.`sigla_uf` AS `sigla_uf`, date_format(str_to_date(`estudantes`.`data_nascimento`,'%d/%m/%Y'),'%d/%m/%Y') AS `data_nascimento_formatada`, `estudantes`.`registro_cpf` AS `cpf_formatado`, `estudantes`.`telefone_celular` AS `celular_formatado` FROM `estudantes` ;

--
-- Índices para tabelas despejadas
--

--
-- Índices de tabela `desempenho_estudante`
--
ALTER TABLE `desempenho_estudante`
  ADD PRIMARY KEY (`id_geral`),
  ADD KEY `codigo_matricula_materia` (`codigo_matricula_materia`);

--
-- Índices de tabela `estudantes`
--
ALTER TABLE `estudantes`
  ADD PRIMARY KEY (`matricula_id`),
  ADD KEY `fk_aluno_curso` (`id_formacao`);

--
-- Índices de tabela `formacao_academica`
--
ALTER TABLE `formacao_academica`
  ADD PRIMARY KEY (`id_formacao`),
  ADD KEY `codigo_polo` (`codigo_polo`);

--
-- Índices de tabela `grade_curricular`
--
ALTER TABLE `grade_curricular`
  ADD PRIMARY KEY (`id_geral`),
  ADD KEY `id_formacao` (`id_formacao`),
  ADD KEY `codigo_materia` (`codigo_materia`);

--
-- Índices de tabela `materia`
--
ALTER TABLE `materia`
  ADD PRIMARY KEY (`codigo_materia`);

--
-- Índices de tabela `matricula_materia`
--
ALTER TABLE `matricula_materia`
  ADD PRIMARY KEY (`id_geral`),
  ADD KEY `matricula_id` (`matricula_id`),
  ADD KEY `codigo_grade` (`codigo_grade`);

--
-- Índices de tabela `polo_educacional`
--
ALTER TABLE `polo_educacional`
  ADD PRIMARY KEY (`codigo_polo`);

--
-- AUTO_INCREMENT para tabelas despejadas
--

--
-- AUTO_INCREMENT de tabela `desempenho_estudante`
--
ALTER TABLE `desempenho_estudante`
  MODIFY `id_geral` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=43;

--
-- AUTO_INCREMENT de tabela `formacao_academica`
--
ALTER TABLE `formacao_academica`
  MODIFY `id_formacao` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT de tabela `grade_curricular`
--
ALTER TABLE `grade_curricular`
  MODIFY `id_geral` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=20;

--
-- AUTO_INCREMENT de tabela `materia`
--
ALTER TABLE `materia`
  MODIFY `codigo_materia` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=12;

--
-- AUTO_INCREMENT de tabela `matricula_materia`
--
ALTER TABLE `matricula_materia`
  MODIFY `id_geral` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=43;

--
-- AUTO_INCREMENT de tabela `polo_educacional`
--
ALTER TABLE `polo_educacional`
  MODIFY `codigo_polo` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- Restrições para tabelas despejadas
--

--
-- Restrições para tabelas `desempenho_estudante`
--
ALTER TABLE `desempenho_estudante`
  ADD CONSTRAINT `aluno_nota_falta_ibfk_1` FOREIGN KEY (`codigo_matricula_materia`) REFERENCES `matricula_materia` (`id_geral`);

--
-- Restrições para tabelas `estudantes`
--
ALTER TABLE `estudantes`
  ADD CONSTRAINT `fk_aluno_curso` FOREIGN KEY (`id_formacao`) REFERENCES `formacao_academica` (`id_formacao`);

--
-- Restrições para tabelas `formacao_academica`
--
ALTER TABLE `formacao_academica`
  ADD CONSTRAINT `curso_ibfk_1` FOREIGN KEY (`codigo_polo`) REFERENCES `polo_educacional` (`codigo_polo`);

--
-- Restrições para tabelas `grade_curricular`
--
ALTER TABLE `grade_curricular`
  ADD CONSTRAINT `curso_disciplina_ibfk_1` FOREIGN KEY (`id_formacao`) REFERENCES `formacao_academica` (`id_formacao`),
  ADD CONSTRAINT `curso_disciplina_ibfk_2` FOREIGN KEY (`codigo_materia`) REFERENCES `materia` (`codigo_materia`);

--
-- Restrições para tabelas `matricula_materia`
--
ALTER TABLE `matricula_materia`
  ADD CONSTRAINT `aluno_disciplina_ibfk_1` FOREIGN KEY (`matricula_id`) REFERENCES `estudantes` (`matricula_id`),
  ADD CONSTRAINT `aluno_disciplina_ibfk_2` FOREIGN KEY (`codigo_grade`) REFERENCES `grade_curricular` (`id_geral`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
