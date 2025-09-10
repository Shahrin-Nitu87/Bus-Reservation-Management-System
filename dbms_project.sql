-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Sep 10, 2025 at 12:05 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `dbms_project`
--

-- --------------------------------------------------------

--
-- Table structure for table `bus`
--

CREATE TABLE `bus` (
  `bus_id` int(11) NOT NULL,
  `bus_name` varchar(50) DEFAULT NULL,
  `source` varchar(50) DEFAULT NULL,
  `destination` varchar(50) DEFAULT NULL,
  `seat` int(11) DEFAULT NULL,
  `starting_time` varchar(20) DEFAULT NULL,
  `starting_place` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `bus`
--

INSERT INTO `bus` (`bus_id`, `bus_name`, `source`, `destination`, `seat`, `starting_time`, `starting_place`) VALUES
(1, 'United Express', 'Sylhet', 'Dhaka', 40, '2:00PM', 'Sylhet Bus Terminal'),
(3, 'Green Line', 'Dhaka', 'Chittagong', 50, '09:30 AM', 'Dhaka Sadarghat'),
(4, 'Hanif Paribahan', 'Dhaka', 'Rajshahi', 42, '07:45 AM', 'Gabtoli Bus Stand'),
(5, 'Shyamoli', 'Chittagong', 'Dhaka', 48, '06:00 AM', 'Chittagong Bus Terminal'),
(6, 'SR', 'Sylhet', 'Naogoan', 40, '9:00PM', 'Sylhet bus terminal'),
(7, 'Unique Paribahan', 'Dhaka', 'Sylhet', 45, '5:00AM', 'Mirpur Bus Terminal'),
(8, 'sagorika enterprise', 'sylhet', 'rajshahi', 30, '3:00PM', 'kodomtoli');

-- --------------------------------------------------------

--
-- Table structure for table `passenger`
--

CREATE TABLE `passenger` (
  `passenger_id` int(11) NOT NULL,
  `passenger_name` varchar(50) DEFAULT NULL,
  `age` int(11) DEFAULT NULL,
  `gender` varchar(10) DEFAULT NULL,
  `contact_num` varchar(20) DEFAULT NULL,
  `email` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `passenger`
--

INSERT INTO `passenger` (`passenger_id`, `passenger_name`, `age`, `gender`, `contact_num`, `email`) VALUES
(1, 'Nitu', 21, 'Female', '018******', 'nitu******'),
(2, 'Niha', 12, 'Female', '018*****', 'niha******'),
(3, 'Joya', 21, 'Female', '019*****', 'joya*****'),
(4, 'Fahiyan', 23, 'Male', '013*****', 'fahiyan*****'),
(5, 'Shayonti', 22, 'Female', '019******', 'shayonti******'),
(6, 'Ahona', 21, 'Female', '013******', 'ahona******'),
(7, 'fiha', 22, 'Female', '013****', 'fiha****');

-- --------------------------------------------------------

--
-- Table structure for table `reservation`
--

CREATE TABLE `reservation` (
  `reservation_id` int(11) NOT NULL,
  `bus_id` int(11) DEFAULT NULL,
  `bus_name` varchar(50) DEFAULT NULL,
  `passenger_id` int(11) DEFAULT NULL,
  `passenger_name` varchar(50) DEFAULT NULL,
  `seat_number` int(11) DEFAULT NULL,
  `reservation_date` date DEFAULT NULL,
  `reservation_time` varchar(20) DEFAULT NULL,
  `travel_date` date DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `reservation`
--

INSERT INTO `reservation` (`reservation_id`, `bus_id`, `bus_name`, `passenger_id`, `passenger_name`, `seat_number`, `reservation_date`, `reservation_time`, `travel_date`) VALUES
(1, 7, 'Unique Paribahan', 1, 'Nitu', 1, '2025-09-07', '14:44:36', '2025-09-09'),
(3, 4, 'Hanif Paribahan', 3, 'Joya', 2, '2025-09-08', '07:44:20', '2025-12-30'),
(4, 4, 'Hanif Paribahan', 4, 'Fahiyan', 6, '2025-09-08', '07:45:03', '2025-10-22'),
(5, 4, 'Hanif Paribahan', 5, 'Shayonti', 10, '2025-09-08', '07:45:55', '2025-10-20'),
(6, 1, 'United Express', 6, 'Ahona', 5, '2025-09-08', '07:46:56', '2025-10-22');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `bus`
--
ALTER TABLE `bus`
  ADD PRIMARY KEY (`bus_id`);

--
-- Indexes for table `passenger`
--
ALTER TABLE `passenger`
  ADD PRIMARY KEY (`passenger_id`);

--
-- Indexes for table `reservation`
--
ALTER TABLE `reservation`
  ADD PRIMARY KEY (`reservation_id`),
  ADD KEY `bus_id` (`bus_id`),
  ADD KEY `passenger_id` (`passenger_id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `bus`
--
ALTER TABLE `bus`
  MODIFY `bus_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT for table `passenger`
--
ALTER TABLE `passenger`
  MODIFY `passenger_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT for table `reservation`
--
ALTER TABLE `reservation`
  MODIFY `reservation_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `reservation`
--
ALTER TABLE `reservation`
  ADD CONSTRAINT `reservation_ibfk_1` FOREIGN KEY (`bus_id`) REFERENCES `bus` (`bus_id`),
  ADD CONSTRAINT `reservation_ibfk_2` FOREIGN KEY (`passenger_id`) REFERENCES `passenger` (`passenger_id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
