-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: localhost
-- Tiempo de generación: 17-06-2026 a las 16:37:15
-- Versión del servidor: 10.4.28-MariaDB
-- Versión de PHP: 8.2.4

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `mundial_simulador`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `partidos`
--

CREATE TABLE `partidos` (
  `id_partido` int(11) NOT NULL,
  `id_torneo` int(11) NOT NULL,
  `fase` varchar(30) NOT NULL,
  `local_iso` varchar(3) NOT NULL,
  `visitante_iso` varchar(3) NOT NULL,
  `goles_local` int(11) DEFAULT 0,
  `goles_visitante` int(11) DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `selecciones`
--

CREATE TABLE `selecciones` (
  `codigo_iso` varchar(3) NOT NULL,
  `nombre` varchar(50) NOT NULL,
  `nivel_potencia` int(11) DEFAULT NULL CHECK (`nivel_potencia` between 1 and 100),
  `mundiales_ganados` int(11) DEFAULT 0,
  `puntos` int(11) DEFAULT 0,
  `goles_favor` int(11) DEFAULT 0,
  `goles_contra` int(11) DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `selecciones`
--

INSERT INTO `selecciones` (`codigo_iso`, `nombre`, `nivel_potencia`, `mundiales_ganados`, `puntos`, `goles_favor`, `goles_contra`) VALUES
('ALG', 'Algeria', 75, 0, 0, 0, 0),
('ARG', 'Argentina', 90, 3, 0, 0, 0),
('AUS', 'Australia', 80, 0, 0, 0, 0),
('BEL', 'Belgium', 80, 0, 0, 0, 0),
('BOS', 'Bosnia and Herzegovina', 80, 0, 0, 0, 0),
('BRA', 'Brasil', 92, 5, 0, 0, 0),
('CAN', 'Canada', 80, 0, 0, 0, 0),
('CAP', 'Cape Verde', 80, 0, 0, 0, 0),
('CHI', 'Chile', 82, 0, 0, 0, 0),
('COL', 'Colombia', 80, 0, 0, 0, 0),
('CRO', 'Croatia', 75, 0, 0, 0, 0),
('CUR', 'Curaçao', 75, 0, 0, 0, 0),
('CZE', 'Czech Republic', 80, 0, 0, 0, 0),
('DEM', 'Democratic Republic of the Congo', 80, 0, 0, 0, 0),
('ECU', 'Ecuador', 75, 0, 0, 0, 0),
('EGY', 'Egypt', 80, 0, 0, 0, 0),
('ENG', 'Inglaterra', 86, 1, 0, 0, 0),
('ESP', 'España', 95, 1, 0, 0, 0),
('FRA', 'Francia', 91, 2, 0, 0, 0),
('GER', 'Alemania', 87, 4, 0, 0, 0),
('GHA', 'Ghana', 80, 0, 0, 0, 0),
('HAI', 'Haiti', 80, 0, 0, 0, 0),
('IRA', 'Iraq', 75, 0, 0, 0, 0),
('ITA', 'Italia', 85, 4, 0, 0, 0),
('IVO', 'Ivory Coast', 75, 0, 0, 0, 0),
('JAP', 'Japan', 80, 0, 0, 0, 0),
('JOR', 'Jordan', 80, 0, 0, 0, 0),
('MEX', 'Mexico', 75, 0, 0, 0, 0),
('MOR', 'Morocco', 80, 0, 0, 0, 0),
('NET', 'Netherlands', 80, 0, 0, 0, 0),
('NEW', 'New Zealand', 80, 0, 0, 0, 0),
('NOR', 'Norway', 80, 0, 0, 0, 0),
('PAN', 'Panama', 80, 0, 0, 0, 0),
('PAR', 'Paraguay', 79, 0, 0, 0, 0),
('POR', 'Portugal', 86, 0, 0, 0, 0),
('QAT', 'Qatar', 80, 0, 0, 0, 0),
('SAU', 'Saudi Arabia', 75, 0, 0, 0, 0),
('SCO', 'Scotland', 75, 0, 0, 0, 0),
('SEN', 'Senegal', 75, 0, 0, 0, 0),
('SOU', 'South Korea', 80, 0, 0, 0, 0),
('SPA', 'Spain', 80, 0, 0, 0, 0),
('SWE', 'Sweden', 75, 0, 0, 0, 0),
('SWI', 'Switzerland', 75, 0, 0, 0, 0),
('TUN', 'Tunisia', 80, 0, 0, 0, 0),
('TUR', 'Turkey', 75, 0, 0, 0, 0),
('UNI', 'United States', 80, 0, 0, 0, 0),
('URU', 'Uruguay', 80, 0, 0, 0, 0),
('UZB', 'Uzbekistan', 75, 0, 0, 0, 0);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `torneos`
--

CREATE TABLE `torneos` (
  `id_torneo` int(11) NOT NULL,
  `fecha_simulacion` timestamp NOT NULL DEFAULT current_timestamp(),
  `campeon_iso` varchar(3) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `partidos`
--
ALTER TABLE `partidos`
  ADD PRIMARY KEY (`id_partido`),
  ADD KEY `id_torneo` (`id_torneo`),
  ADD KEY `local_iso` (`local_iso`),
  ADD KEY `visitante_iso` (`visitante_iso`);

--
-- Indices de la tabla `selecciones`
--
ALTER TABLE `selecciones`
  ADD PRIMARY KEY (`codigo_iso`),
  ADD UNIQUE KEY `nombre` (`nombre`);

--
-- Indices de la tabla `torneos`
--
ALTER TABLE `torneos`
  ADD PRIMARY KEY (`id_torneo`),
  ADD KEY `campeon_iso` (`campeon_iso`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `partidos`
--
ALTER TABLE `partidos`
  MODIFY `id_partido` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `torneos`
--
ALTER TABLE `torneos`
  MODIFY `id_torneo` int(11) NOT NULL AUTO_INCREMENT;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `partidos`
--
ALTER TABLE `partidos`
  ADD CONSTRAINT `partidos_ibfk_1` FOREIGN KEY (`id_torneo`) REFERENCES `torneos` (`id_torneo`) ON DELETE CASCADE,
  ADD CONSTRAINT `partidos_ibfk_2` FOREIGN KEY (`local_iso`) REFERENCES `selecciones` (`codigo_iso`) ON DELETE CASCADE,
  ADD CONSTRAINT `partidos_ibfk_3` FOREIGN KEY (`visitante_iso`) REFERENCES `selecciones` (`codigo_iso`) ON DELETE CASCADE;

--
-- Filtros para la tabla `torneos`
--
ALTER TABLE `torneos`
  ADD CONSTRAINT `torneos_ibfk_1` FOREIGN KEY (`campeon_iso`) REFERENCES `selecciones` (`codigo_iso`) ON DELETE SET NULL;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
