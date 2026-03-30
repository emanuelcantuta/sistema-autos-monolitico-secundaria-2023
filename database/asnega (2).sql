-- phpMyAdmin SQL Dump
-- version 5.2.0
-- https://www.phpmyadmin.net/
--
-- Servidor: localhost:3307
-- Tiempo de generación: 15-11-2023 a las 16:02:42
-- Versión del servidor: 10.4.24-MariaDB
-- Versión de PHP: 7.4.29

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `asnega`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `autos0km`
--

CREATE TABLE `autos0km` (
  `id` int(50) NOT NULL,
  `marca` varchar(50) NOT NULL,
  `modelo` varchar(50) NOT NULL,
  `sedan` varchar(50) NOT NULL,
  `fecha_fabric` varchar(50) NOT NULL,
  `Stock` int(50) NOT NULL,
  `Precio` int(50) NOT NULL,
  `Moneda` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `autos0km`
--

INSERT INTO `autos0km` (`id`, `marca`, `modelo`, `sedan`, `fecha_fabric`, `Stock`, `Precio`, `Moneda`) VALUES
(16, 'ford', 'dfdf', 'SI', '32334', 23, 45445665, 'pesos'),
(17, 'ford', 'dsfdas', 'SI', '13413', 23, 324234, 'pesos'),
(18, 'ford', 'dfdf', 'SI', '23/08/2013', 232, 232, 'dolares');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `autosusados`
--

CREATE TABLE `autosusados` (
  `id` int(50) NOT NULL,
  `marca` varchar(50) NOT NULL,
  `modelo` varchar(50) NOT NULL,
  `sedan` varchar(50) NOT NULL,
  `fecha_fabric` varchar(50) NOT NULL,
  `stock` int(50) NOT NULL,
  `precio` int(50) NOT NULL,
  `moneda` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `autosusados`
--

INSERT INTO `autosusados` (`id`, `marca`, `modelo`, `sedan`, `fecha_fabric`, `stock`, `precio`, `moneda`) VALUES
(16, 'ford', 'dfdf', 'SI', '32334', 546565, 656567676, 'pesos'),
(18, 'ff', 'fiesta', 'SI', '23/08/2013', 455, 5654, 'pesos');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `cliente`
--

CREATE TABLE `cliente` (
  `idCliente` int(50) NOT NULL,
  `nombre` varchar(100) DEFAULT NULL,
  `apellido` varchar(100) DEFAULT NULL,
  `DNI` int(50) NOT NULL,
  `idAuto` int(50) DEFAULT NULL,
  `modelo` varchar(100) DEFAULT NULL,
  `telefono` varchar(50) DEFAULT NULL,
  `direccion` varchar(100) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `cliente`
--

INSERT INTO `cliente` (`idCliente`, `nombre`, `apellido`, `DNI`, `idAuto`, `modelo`, `telefono`, `direccion`, `email`) VALUES
(1, 'Agus', 'Cantu', 432342, 1, 'GApia', '112131323', 'Easas', 'alanlive20@asd'),
(2, 'Agus', 'Cantu', 432342, 1, 'GApia', '112131323', 'Easas', 'alanlive20@asd'),
(3, 'Agus', 'Cantu', 432342, 1, 'GApia', '112131323', 'Easas', 'alanlive20@asd'),
(4, 'Agus', 'Gimenez', 23524542, 10, 'chevrolet', '34234', 'marticasfsdv', 'marticasfsdv'),
(5, 'Emanuel', 'Cantuta', 46364599, 8, 'chevrolet', '242323', 'marticasfsdv', 'marticasfsdv'),
(6, 'yusepe', 'pereira', 34543345, 1, 'chevrolet', '1234568923', 'ijuiheusi', 'ijuiheusi'),
(7, 'yusepe', 'pereira', 34543345, 7, 'onix', '6767888', 'ijuiheusi', 'ijuiheusi'),
(8, 'mar', 'mosimann', 45540743, 13, 'fiesta', '153586871', 'lumsden 427', 'lumsden 427'),
(9, 'mar', 'mosimann', 45540743, 14, 'fiesta', '1535886871', 'lumsden 427', 'lumsden 427');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `login`
--

CREATE TABLE `login` (
  `user` varchar(50) NOT NULL,
  `password` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `login`
--

INSERT INTO `login` (`user`, `password`) VALUES
('camelia12@gmail.com', '123456'),
('mar23@gmail.com', '654321');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `autos0km`
--
ALTER TABLE `autos0km`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `autosusados`
--
ALTER TABLE `autosusados`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `cliente`
--
ALTER TABLE `cliente`
  ADD PRIMARY KEY (`idCliente`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `autos0km`
--
ALTER TABLE `autos0km`
  MODIFY `id` int(50) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=19;

--
-- AUTO_INCREMENT de la tabla `autosusados`
--
ALTER TABLE `autosusados`
  MODIFY `id` int(50) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=19;

--
-- AUTO_INCREMENT de la tabla `cliente`
--
ALTER TABLE `cliente`
  MODIFY `idCliente` int(50) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
