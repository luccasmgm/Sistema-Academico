-- phpMyAdmin SQL Dump
-- version 5.2.1

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Banco de dados: `bdprojetomvc`
--
CREATE DATABASE IF NOT EXISTS `bdprojetomvc` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE `bdprojetomvc`;

-- --------------------------------------------------------

--
-- Estrutura para tabela `polo_educacional`
--
DROP TABLE IF EXISTS `polo_educacional`;
CREATE TABLE `polo_educacional` (
  `codigo_polo` int NOT NULL AUTO_INCREMENT,
  `nome_polo` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `codigo_postal` varchar(9) COLLATE utf8mb4_unicode_ci NOT NULL,
  `logradouro` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `numero_residencia` int UNSIGNED DEFAULT NULL,
  `municipio` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `provincia_estado` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `sigla_uf` varchar(2) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`codigo_polo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO `polo_educacional` (`codigo_polo`, `nome_polo`, `codigo_postal`, `logradouro`, `numero_residencia`, `municipio`, `provincia_estado`, `sigla_uf`) VALUES
(1, 'Fatec Guarulhos', '07023-070', 'Av. Salgado Filho', 3500, 'Guarulhos', 'São Paulo', 'SP'),
(2, 'Fatec São Paulo', '01124-010', 'Av. Tiradentes', 600, 'São Paulo', 'São Paulo', 'SP'),
(3, 'Fatec Campinas', '13083-970', 'Av. Cônego Antônio Roccato', 593, 'Campinas', 'São Paulo', 'SP'),
(4, 'Fatec São José dos Campos', '12246-000', 'Rod. Pres. Dutra', 100, 'São José dos Campos', 'São Paulo', 'SP');

-- --------------------------------------------------------

--
-- Estrutura para tabela `formacao_academica`
--
DROP TABLE IF EXISTS `formacao_academica`;
CREATE TABLE `formacao_academica` (
  `id_formacao` int NOT NULL AUTO_INCREMENT,
  `nome_formacao` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `codigo_polo` int NOT NULL,
  `turno_aula` enum('Matutino','Vespertino','Noturno') COLLATE utf8mb4_unicode_ci NOT NULL,
  `quantidade_semestres` int NOT NULL,
  PRIMARY KEY (`id_formacao`),
  KEY `codigo_polo` (`codigo_polo`),
  CONSTRAINT `curso_ibfk_1` FOREIGN KEY (`codigo_polo`) REFERENCES `polo_educacional` (`codigo_polo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO `formacao_academica` (`id_formacao`, `nome_formacao`, `codigo_polo`, `turno_aula`, `quantidade_semestres`) VALUES
(1, 'ADS - Análise e Desenvolvimento de Sistemas', 1, 'Noturno', 6),
(2, 'Logística', 1, 'Matutino', 6),
(3, 'ADS - Análise e Desenvolvimento de Sistemas', 2, 'Noturno', 6),
(4, 'Gestão da Tecnologia da Informação', 3, 'Vespertino', 6),
(5, 'Segurança da Informação', 4, 'Noturno', 6),
(6, 'Ciência de Dados', 2, 'Matutino', 6);

-- --------------------------------------------------------

--
-- Estrutura para tabela `materia`
--
DROP TABLE IF EXISTS `materia`;
CREATE TABLE `materia` (
  `codigo_materia` int NOT NULL AUTO_INCREMENT,
  `titulo_materia` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  PRIMARY KEY (`codigo_materia`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO `materia` (`codigo_materia`, `titulo_materia`) VALUES
(1, 'Algoritmos'),
(2, 'Banco de Dados'),
(3, 'Engenharia de Software'),
(4, 'Logística Básica'),
(5, 'Transporte e Distribuição'),
(6, 'Redes de Computadores'),
(7, 'Sistemas Operacionais'),
(8, 'Gestão de Projetos'),
(9, 'Matemática Discreta'),
(10, 'Programação Orientada a Objetos');

-- --------------------------------------------------------

--
-- Estrutura para tabela `grade_curricular`
--
DROP TABLE IF EXISTS `grade_curricular`;
CREATE TABLE `grade_curricular` (
  `id_geral` int NOT NULL AUTO_INCREMENT,
  `id_formacao` int NOT NULL,
  `codigo_materia` int NOT NULL,
  `periodo_letivo` int NOT NULL,
  PRIMARY KEY (`id_geral`),
  KEY `id_formacao` (`id_formacao`),
  KEY `codigo_materia` (`codigo_materia`),
  CONSTRAINT `curso_disciplina_ibfk_1` FOREIGN KEY (`id_formacao`) REFERENCES `formacao_academica` (`id_formacao`),
  CONSTRAINT `curso_disciplina_ibfk_2` FOREIGN KEY (`codigo_materia`) REFERENCES `materia` (`codigo_materia`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO `grade_curricular` (`id_geral`, `id_formacao`, `codigo_materia`, `periodo_letivo`) VALUES
(1, 1, 1, 1), (2, 1, 2, 2), (3, 1, 3, 3), (4, 1, 9, 1), (5, 1, 10, 2),
(6, 2, 4, 1), (7, 2, 5, 2), (8, 2, 8, 3),
(9, 3, 1, 1), (10, 3, 2, 2), (11, 3, 3, 3), (12, 3, 6, 2),
(13, 4, 8, 1), (14, 4, 2, 2), (15, 4, 6, 3),
(16, 5, 6, 1), (17, 5, 7, 2), (18, 5, 1, 1),
(19, 6, 1, 1), (20, 6, 2, 2), (21, 6, 9, 1);

-- --------------------------------------------------------

--
-- Estrutura para tabela `estudantes`
--
DROP TABLE IF EXISTS `estudantes`;
CREATE TABLE `estudantes` (
  `matricula_id` bigint UNSIGNED NOT NULL,
  `nome_estudante` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `telefone_celular` varchar(15) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `data_nascimento` varchar(10) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `registro_cpf` varchar(14) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `endereco_email` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `logradouro` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `numero_residencia` int UNSIGNED DEFAULT NULL,
  `codigo_postal` char(9) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `municipio` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `provincia_estado` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `sigla_uf` char(2) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `id_formacao` int DEFAULT NULL,
  PRIMARY KEY (`matricula_id`),
  KEY `fk_aluno_curso` (`id_formacao`),
  CONSTRAINT `fk_aluno_curso` FOREIGN KEY (`id_formacao`) REFERENCES `formacao_academica` (`id_formacao`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO `estudantes` (`matricula_id`, `nome_estudante`, `telefone_celular`, `data_nascimento`, `registro_cpf`, `endereco_email`, `logradouro`, `numero_residencia`, `codigo_postal`, `municipio`, `provincia_estado`, `sigla_uf`, `id_formacao`) VALUES
(1000000000001, 'João Silva', '(11) 98888-7777', '2001-05-10', '123.456.789-01', 'joao@email.com', 'Rua A - Centro', 10, '07000-000', 'Guarulhos', 'São Paulo', 'SP', 1),
(1000000000002, 'Maria Santos', '(11) 99999-6666', '2002-09-21', '234.567.890-12', 'maria@email.com', 'Rua B - Vila Galvão', 20, '07000-000', 'Guarulhos', 'São Paulo', 'SP', 1),
(1000000000003, 'Carlos Oliveira', '(11) 97777-5555', '2003-01-15', '345.678.901-23', 'carlos@email.com', 'Avenida Paulista', 30, '01100-000', 'São Paulo', 'São Paulo', 'SP', 3),
(1000000000004, 'Ana Pereira', '(11) 99111-2222', '2001-08-12', '456.789.012-34', 'ana@email.com', 'Rua D - Maia', 40, '07000-100', 'Guarulhos', 'São Paulo', 'SP', 2),
(1000000000005, 'Bruno Costa', '(19) 99222-3333', '2002-03-25', '567.890.123-45', 'bruno@email.com', 'Rua Barão de Jaguara', 50, '13000-200', 'Campinas', 'São Paulo', 'SP', 4),
(1000000000006, 'Juliana Alves', '(12) 99333-4444', '2000-11-10', '678.901.234-56', 'juliana@email.com', 'Av. Cassiano Ricardo', 60, '12200-300', 'São José dos Campos', 'São Paulo', 'SP', 5),
(1000000000007, 'Lucas Rocha', '(11) 99444-5555', '2001-02-18', '789.012.345-67', 'lucas@email.com', 'Av. Brigadeiro Faria Lima', 15, '01100-400', 'São Paulo', 'São Paulo', 'SP', 6);

-- --------------------------------------------------------

--
-- Estrutura para tabela `matricula_materia`
--
DROP TABLE IF EXISTS `matricula_materia`;
CREATE TABLE `matricula_materia` (
  `id_geral` int NOT NULL AUTO_INCREMENT,
  `matricula_id` bigint UNSIGNED NOT NULL,
  `codigo_grade` int NOT NULL,
  PRIMARY KEY (`id_geral`),
  KEY `matricula_id` (`matricula_id`),
  KEY `codigo_grade` (`codigo_grade`),
  CONSTRAINT `aluno_disciplina_ibfk_1` FOREIGN KEY (`matricula_id`) REFERENCES `estudantes` (`matricula_id`),
  CONSTRAINT `aluno_disciplina_ibfk_2` FOREIGN KEY (`codigo_grade`) REFERENCES `grade_curricular` (`id_geral`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO `matricula_materia` (`id_geral`, `matricula_id`, `codigo_grade`) VALUES
(1, 1000000000001, 1), (2, 1000000000001, 2), (3, 1000000000001, 3),
(4, 1000000000002, 1), (5, 1000000000002, 2),
(6, 1000000000003, 9), (7, 1000000000003, 10),
(8, 1000000000004, 6), (9, 1000000000004, 7),
(10, 1000000000005, 13), (11, 1000000000005, 14),
(12, 1000000000006, 16), (13, 1000000000006, 17),
(14, 1000000000007, 19), (15, 1000000000007, 20);

-- --------------------------------------------------------

--
-- Estrutura para tabela `desempenho_estudante`
--
DROP TABLE IF EXISTS `desempenho_estudante`;
CREATE TABLE `desempenho_estudante` (
  `id_geral` int NOT NULL AUTO_INCREMENT,
  `codigo_matricula_materia` int NOT NULL,
  `avaliacao_1` decimal(5,2) DEFAULT NULL,
  `avaliacao_2` decimal(5,2) DEFAULT NULL,
  `quantidade_ausencias` int DEFAULT NULL,
  PRIMARY KEY (`id_geral`),
  KEY `codigo_matricula_materia` (`codigo_matricula_materia`),
  CONSTRAINT `aluno_nota_falta_ibfk_1` FOREIGN KEY (`codigo_matricula_materia`) REFERENCES `matricula_materia` (`id_geral`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO `desempenho_estudante` (`id_geral`, `codigo_matricula_materia`, `avaliacao_1`, `avaliacao_2`, `quantidade_ausencias`) VALUES
(1, 1, 8.5, 9.0, 2), (2, 2, 7.0, 7.5, 0), (3, 3, 9.0, 8.5, 1),
(4, 4, 6.5, 7.0, 4), (5, 5, 8.0, 8.0, 0),
(6, 6, 7.5, 8.5, 2), (7, 7, 9.5, 9.0, 0),
(8, 8, 6.0, 6.5, 5), (9, 9, 8.0, 7.5, 1),
(10, 10, 9.0, 9.5, 0), (11, 11, 8.5, 8.0, 2),
(12, 12, 7.0, 8.0, 0), (13, 13, 9.0, 9.5, 1),
(14, 14, 10.0, 9.5, 0), (15, 15, 8.5, 9.0, 1);

-- --------------------------------------------------------

--
-- Estrutura para view `v_consulta_estudantes`
--
DROP VIEW IF EXISTS `v_consulta_estudantes`;
CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `v_consulta_estudantes`  AS 
SELECT 
`estudantes`.`matricula_id` AS `matricula_id`, 
`estudantes`.`nome_estudante` AS `nome`, 
`estudantes`.`endereco_email` AS `endereco_email`, 
`estudantes`.`logradouro` AS `logradouro`, 
`estudantes`.`municipio` AS `municipio`, 
`estudantes`.`provincia_estado` AS `provincia_estado`, 
`estudantes`.`sigla_uf` AS `sigla_uf`, 
DATE_FORMAT(STR_TO_DATE(`estudantes`.`data_nascimento`,'%Y-%m-%d'),'%d/%m/%Y') AS `data_nascimento_formatada`, 
`estudantes`.`registro_cpf` AS `cpf_formatado`, 
`estudantes`.`telefone_celular` AS `celular_formatado` 
FROM `estudantes` ;

COMMIT;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;