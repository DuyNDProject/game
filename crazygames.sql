-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Máy chủ: localhost
-- Thời gian đã tạo: Th2 28, 2026 lúc 02:01 AM
-- Phiên bản máy phục vụ: 8.4.6
-- Phiên bản PHP: 8.4.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Cơ sở dữ liệu: `crazygames`
--

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `category`
--

CREATE TABLE `category` (
  `category_id` int NOT NULL,
  `category_name` char(255) COLLATE utf8mb4_general_ci NOT NULL,
  `category_description` char(255) COLLATE utf8mb4_general_ci NOT NULL,
  `category_icon` char(255) COLLATE utf8mb4_general_ci NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `category`
--

INSERT INTO `category` (`category_id`, `category_name`, `category_description`, `category_icon`) VALUES
(1, 'Minigames', 'Got 5 Minutes to Play Some Free Minigames? Reach Your Highest Score Yet Then Get Back to Whatever It Is You Were Doing Before!', ''),
(2, 'Card Games', 'Play a range of fun card games in your web browser, featuring classics like rummy, poker, solitaire (patience), and Uno!', 'https://imgs.crazygames.com/icon/mono-sidebar-icons-2/Card.svg'),
(3, 'Casual Games', 'Play our selection of free casual games. You\'ll find all things casual from hyper-casual to hybrid-casual games.', 'https://imgs.crazygames.com/icon/mono-sidebar-icons-2/Casual.svg'),
(5, 'cate test', 'cate desc2', 'https://imgs.crazygames.com/icon/mono-sidebar-icons-2/Originals.svg');

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `category_relationship`
--

CREATE TABLE `category_relationship` (
  `game_id` int NOT NULL,
  `category_id` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `category_relationship`
--

INSERT INTO `category_relationship` (`game_id`, `category_id`) VALUES
(2, 1),
(3, 1),
(5, 1),
(23, 1),
(24, 1),
(27, 1),
(29, 1),
(31, 1),
(2, 2),
(23, 2),
(27, 2),
(2, 3),
(23, 3);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `game`
--

CREATE TABLE `game` (
  `game_id` int NOT NULL,
  `game_name` char(255) COLLATE utf8mb4_general_ci NOT NULL,
  `game_description` char(255) COLLATE utf8mb4_general_ci NOT NULL,
  `game_folder` char(255) COLLATE utf8mb4_general_ci NOT NULL,
  `game_avatar` char(255) COLLATE utf8mb4_general_ci NOT NULL,
  `game_active` tinyint(1) NOT NULL,
  `play_count` int DEFAULT '0'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `game`
--

INSERT INTO `game` (`game_id`, `game_name`, `game_description`, `game_folder`, `game_avatar`, `game_active`, `play_count`) VALUES
(2, 'Memory', 'Memory Game', 'memory-game/index.html', 'https://img.freepik.com/free-vector/hand-drawn-memory-game-cards_23-2150120462.jpg', 1, 15),
(3, 'Tic Tac', 'Tic Tac Game', 'tictac/index.html', 'https://i.pinimg.com/564x/47/11/a2/4711a221362793b46189555e8cc78002.jpg', 1, 9),
(5, 'Flappy Bird', 'Flappy Bird Game', 'flappy-bird/index.html', 'https://upload.wikimedia.org/wikipedia/vi/0/0a/Flappy_Bird_icon.png', 1, 0),
(23, 'Contra', 'Classic shooting game', 'contra', 'contra.png', 1, 0),
(24, 'Mario', 'Classic', 'mario', 'mario.png', 1, 0),
(27, 'Mario1234', 'Classic games', 'tictac/index.html', '/images/default.png', 1, 0),
(29, '1', '1', 'tictac/index.html', '1', 1, 0),
(31, 'tic test', 'test', 'tictac/index.html', 'https://upload.wikimedia.org/wikipedia/vi/0/0a/Flappy_Bird_icon.png', 1, 0);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `game_comment`
--

CREATE TABLE `game_comment` (
  `comment_id` int NOT NULL,
  `game_id` int NOT NULL,
  `user_id` int NOT NULL,
  `content` text COLLATE utf8mb4_general_ci NOT NULL,
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `game_comment`
--

INSERT INTO `game_comment` (`comment_id`, `game_id`, `user_id`, `content`, `created_at`, `updated_at`) VALUES
(4, 2, 2, 'test comment\n', '2026-02-23 08:08:54', NULL),
(5, 2, 2, 'success comment\n', '2026-02-23 08:09:00', '2026-02-23 08:12:32'),
(6, 2, 3, 'ccc', '2026-02-23 09:43:44', NULL);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `game_reaction`
--

CREATE TABLE `game_reaction` (
  `user_id` int NOT NULL,
  `game_id` int NOT NULL,
  `reaction` tinyint NOT NULL,
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `game_reaction`
--

INSERT INTO `game_reaction` (`user_id`, `game_id`, `reaction`, `created_at`) VALUES
(2, 2, 1, '2026-02-23 15:09:07'),
(3, 2, 1, '2026-02-23 10:55:08'),
(3, 3, 1, '2026-02-23 11:03:46'),
(3, 31, -1, '2026-02-23 16:45:10');

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `user`
--

CREATE TABLE `user` (
  `user_id` int NOT NULL,
  `username` char(255) COLLATE utf8mb4_general_ci NOT NULL,
  `password` char(255) COLLATE utf8mb4_general_ci NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `user`
--

INSERT INTO `user` (`user_id`, `username`, `password`) VALUES
(2, 'admin', '123456789'),
(3, '1', '2'),
(4, '', ''),
(5, '', ''),
(6, '', ''),
(7, '', ''),
(8, '', ''),
(9, '1', '12'),
(10, '', ''),
(11, '', ''),
(12, '', ''),
(13, '', ''),
(14, '', ''),
(15, '', ''),
(16, '', ''),
(17, '', ''),
(18, '', ''),
(19, '', ''),
(20, '', '');

--
-- Chỉ mục cho các bảng đã đổ
--

--
-- Chỉ mục cho bảng `category`
--
ALTER TABLE `category`
  ADD PRIMARY KEY (`category_id`);

--
-- Chỉ mục cho bảng `category_relationship`
--
ALTER TABLE `category_relationship`
  ADD PRIMARY KEY (`game_id`,`category_id`),
  ADD KEY `category_id` (`category_id`);

--
-- Chỉ mục cho bảng `game`
--
ALTER TABLE `game`
  ADD PRIMARY KEY (`game_id`);

--
-- Chỉ mục cho bảng `game_comment`
--
ALTER TABLE `game_comment`
  ADD PRIMARY KEY (`comment_id`),
  ADD KEY `game_id` (`game_id`),
  ADD KEY `user_id` (`user_id`);

--
-- Chỉ mục cho bảng `game_reaction`
--
ALTER TABLE `game_reaction`
  ADD PRIMARY KEY (`user_id`,`game_id`),
  ADD KEY `game_id` (`game_id`);

--
-- Chỉ mục cho bảng `user`
--
ALTER TABLE `user`
  ADD PRIMARY KEY (`user_id`);

--
-- AUTO_INCREMENT cho các bảng đã đổ
--

--
-- AUTO_INCREMENT cho bảng `category`
--
ALTER TABLE `category`
  MODIFY `category_id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT cho bảng `game`
--
ALTER TABLE `game`
  MODIFY `game_id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=32;

--
-- AUTO_INCREMENT cho bảng `game_comment`
--
ALTER TABLE `game_comment`
  MODIFY `comment_id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT cho bảng `user`
--
ALTER TABLE `user`
  MODIFY `user_id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=21;

--
-- Các ràng buộc cho các bảng đã đổ
--

--
-- Các ràng buộc cho bảng `category_relationship`
--
ALTER TABLE `category_relationship`
  ADD CONSTRAINT `category_relationship_ibfk_1` FOREIGN KEY (`game_id`) REFERENCES `game` (`game_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  ADD CONSTRAINT `category_relationship_ibfk_2` FOREIGN KEY (`category_id`) REFERENCES `category` (`category_id`) ON DELETE RESTRICT ON UPDATE RESTRICT;

--
-- Các ràng buộc cho bảng `game_comment`
--
ALTER TABLE `game_comment`
  ADD CONSTRAINT `game_comment_ibfk_1` FOREIGN KEY (`game_id`) REFERENCES `game` (`game_id`) ON DELETE CASCADE,
  ADD CONSTRAINT `game_comment_ibfk_2` FOREIGN KEY (`user_id`) REFERENCES `user` (`user_id`) ON DELETE CASCADE;

--
-- Các ràng buộc cho bảng `game_reaction`
--
ALTER TABLE `game_reaction`
  ADD CONSTRAINT `game_reaction_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `user` (`user_id`) ON DELETE CASCADE,
  ADD CONSTRAINT `game_reaction_ibfk_2` FOREIGN KEY (`game_id`) REFERENCES `game` (`game_id`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
