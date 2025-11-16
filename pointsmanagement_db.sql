/*
 Navicat Premium Data Transfer

 Source Server         : My
 Source Server Type    : MySQL
 Source Server Version : 50717
 Source Host           : localhost:3306
 Source Schema         : pointsmanagement_db

 Target Server Type    : MySQL
 Target Server Version : 50717
 File Encoding         : 65001

 Date: 13/06/2025 19:11:43
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for activity_logs
-- ----------------------------
DROP TABLE IF EXISTS `activity_logs`;
CREATE TABLE `activity_logs`  (
  `log_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '日志ID，自增主键',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户ID，外键关联users表',
  `activity_type` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '活动类型(如登录、兑换等)',
  `activity_description` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT ' 活动描述',
  `activity_date` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '活动发生时间，默认为当前时间',
  `ip_address` varchar(45) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用户IP地址',
  PRIMARY KEY (`log_id`) USING BTREE,
  INDEX `user_id`(`user_id`) USING BTREE,
  INDEX `idx_activity_date`(`activity_date`) USING BTREE,
  INDEX `idx_activity_type`(`activity_type`) USING BTREE,
  CONSTRAINT `activity_logs_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of activity_logs
-- ----------------------------
INSERT INTO `activity_logs` VALUES (1, 1, 'login', '用户登录', '2025-05-27 14:30:22', '192.168.1.100');
INSERT INTO `activity_logs` VALUES (2, 2, 'login', '用户登录', '2025-05-28 09:15:10', '192.168.1.101');
INSERT INTO `activity_logs` VALUES (3, 1, 'point_earn', '获得100积分', '2025-05-01 09:00:00', '192.168.1.100');
INSERT INTO `activity_logs` VALUES (4, 1, 'redemption', '兑换商品', '2025-05-05 16:45:00', '192.168.1.100');
INSERT INTO `activity_logs` VALUES (5, 3, 'login', '用户登录', '2025-05-26 16:45:33', '192.168.1.103');
INSERT INTO `activity_logs` VALUES (6, 4, 'profile_update', '更新个人信息', '2025-05-28 08:20:15', '192.168.1.104');
INSERT INTO `activity_logs` VALUES (7, 2, 'point_earn', '获得300积分', '2025-05-04 11:30:00', '192.168.1.101');
INSERT INTO `activity_logs` VALUES (8, 4, 'redemption', '兑换商品', '2025-05-10 13:10:00', '192.168.1.104');
INSERT INTO `activity_logs` VALUES (9, NULL, 'system', '系统维护', '2025-05-25 03:00:00', '127.0.0.1');
INSERT INTO `activity_logs` VALUES (10, 1, 'logout', '用户登出', '2025-05-27 15:45:00', '192.168.1.100');

-- ----------------------------
-- Table structure for admins
-- ----------------------------
DROP TABLE IF EXISTS `admins`;
CREATE TABLE `admins`  (
  `admin_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '管理员ID，自增主键',
  `username` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '管理员用户名，唯一',
  `password_hash` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '密码哈希值',
  `avatar_url` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '头像URL',
  `last_login` datetime(0) NULL DEFAULT NULL COMMENT '最后登录时间',
  `role` enum('admin','teacher','student') CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '角色(admin/teacher/student)',
  `status` enum('active','disabled') CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT 'active' COMMENT '状态(active/disabled)',
  PRIMARY KEY (`admin_id`) USING BTREE,
  UNIQUE INDEX `idx_username`(`username`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of admins
-- ----------------------------
INSERT INTO `admins` VALUES (1, 'admin1', '$2a$10$xJwv5z5v5z5v5z5v5z5v5e', 'avatars/admin1.jpg', '2025-05-28 10:00:00', 'admin', 'active');
INSERT INTO `admins` VALUES (2, 'teacher1', '$2a$10$xJwv5z5v5z5v5z5v5z5v5e', 'avatars/teacher1.jpg', '2025-05-27 15:30:00', 'teacher', 'active');
INSERT INTO `admins` VALUES (3, 'student1', '$2a$10$xJwv5z5v5z5v5z5v5z5v5e', 'avatars/student1.jpg', '2025-05-26 09:20:00', 'student', 'active');

-- ----------------------------
-- Table structure for membership_levels
-- ----------------------------
DROP TABLE IF EXISTS `membership_levels`;
CREATE TABLE `membership_levels`  (
  `level_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '等级ID，自增主键',
  `level_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '等级名称，唯一',
  `min_points_required` int(11) NOT NULL COMMENT '该等级所需最低积分',
  `discount_rate` decimal(5, 2) NOT NULL DEFAULT 0.00 COMMENT '折扣率',
  `benefits` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '会员权益描述',
  PRIMARY KEY (`level_id`) USING BTREE,
  UNIQUE INDEX `idx_level_name`(`level_name`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of membership_levels
-- ----------------------------
INSERT INTO `membership_levels` VALUES (1, 'normal', 0, 0.00, '基础会员，无额外优惠');
INSERT INTO `membership_levels` VALUES (2, 'silver', 500, 5.00, '银牌会员，享受5%折扣');
INSERT INTO `membership_levels` VALUES (3, 'gold', 1000, 10.00, '金牌会员，享受10%折扣，优先兑换');
INSERT INTO `membership_levels` VALUES (4, 'platinum', 2000, 15.00, '白金会员，享受15%折扣，专属礼品，优先兑换');

-- ----------------------------
-- Table structure for point_transactions
-- ----------------------------
DROP TABLE IF EXISTS `point_transactions`;
CREATE TABLE `point_transactions`  (
  `transaction_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '交易ID，自增主键',
  `user_id` int(11) NOT NULL COMMENT '外键关联users表',
  `points_change` int(11) NOT NULL COMMENT '积分变动值(正为增加，负为减少)',
  `transaction_type` enum('earn','spend','adjust','expire') CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '交易类型(earn/spend/adjust/expire)',
  `transaction_date` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '交易时间，默认为当前时间',
  `description` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '交易描述',
  `related_activity` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '相关活动',
  PRIMARY KEY (`transaction_id`) USING BTREE,
  INDEX `idx_user_id`(`user_id`) USING BTREE,
  INDEX `idx_transaction_date`(`transaction_date`) USING BTREE,
  INDEX `idx_transaction_type`(`transaction_type`) USING BTREE,
  CONSTRAINT `point_transactions_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of point_transactions
-- ----------------------------
INSERT INTO `point_transactions` VALUES (1, 1, 100, 'earn', '2025-05-01 09:00:00', '每日签到', 'daily_checkin');
INSERT INTO `point_transactions` VALUES (2, 1, 200, 'earn', '2025-05-03 14:30:00', '完成课程', 'complete_course');
INSERT INTO `point_transactions` VALUES (3, 1, -150, 'spend', '2025-05-05 16:45:00', '兑换咖啡券', 'redemption');
INSERT INTO `point_transactions` VALUES (4, 2, 100, 'earn', '2025-05-02 10:15:00', '每日签到', 'daily_checkin');
INSERT INTO `point_transactions` VALUES (5, 2, 300, 'earn', '2025-05-04 11:30:00', '推荐新用户', 'referral');
INSERT INTO `point_transactions` VALUES (6, 3, 100, 'earn', '2025-05-01 08:45:00', '每日签到', 'daily_checkin');
INSERT INTO `point_transactions` VALUES (7, 4, 500, 'earn', '2025-05-01 15:20:00', '大额消费奖励', 'purchase_bonus');
INSERT INTO `point_transactions` VALUES (8, 4, -800, 'spend', '2025-05-10 13:10:00', '兑换定制T恤', 'redemption');
INSERT INTO `point_transactions` VALUES (9, 1, 50, 'earn', '2025-05-07 09:30:00', '分享活动', 'social_share');
INSERT INTO `point_transactions` VALUES (10, 2, -200, 'spend', '2025-05-08 17:20:00', '兑换咖啡券', 'redemption');

-- ----------------------------
-- Table structure for products
-- ----------------------------
DROP TABLE IF EXISTS `products`;
CREATE TABLE `products`  (
  `product_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '产品ID，自增主键',
  `product_name` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '产品名称',
  `description` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '产品描述',
  `points_cost` int(11) NOT NULL COMMENT '兑换所需积分',
  `product_type` enum('coupon','physical_gift','service') CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '产品类型(coupon/physical_gift/service)',
  `stock_quantity` int(11) NULL DEFAULT NULL COMMENT '库存数量',
  `image_url` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '产品图片URL',
  `status` enum('active','inactive') CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT 'active' COMMENT '状态(active/inactive)',
  `created_at` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '创建时间，默认为当前时间',
  `updated_at` datetime(0) NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  PRIMARY KEY (`product_id`) USING BTREE,
  INDEX `idx_product_type`(`product_type`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of products
-- ----------------------------
INSERT INTO `products` VALUES (1, '星巴克咖啡券', '中杯美式咖啡兑换券', 200, 'coupon', 50, 'products/coffee.jpg', 'active', '2025-06-18 11:00:54', '2025-06-10 10:32:56');
INSERT INTO `products` VALUES (2, '电影票', '任意场次2D电影票', 300, 'coupon', 30, 'products/movie.jpg', 'active', '2025-07-18 11:00:54', '2025-06-10 10:32:45');
INSERT INTO `products` VALUES (3, '蓝牙音箱', '便携式无线蓝牙音箱', 1500, 'physical_gift', 5, 'products/speaker.jpg', 'active', '2025-06-18 11:00:54', '2025-06-10 10:32:39');
INSERT INTO `products` VALUES (4, '1小时课程', '一对一专业课程', 500, 'service', 20, 'products/lesson.jpg', 'active', '2025-06-18 11:00:54', '2025-06-10 10:32:33');
INSERT INTO `products` VALUES (5, '定制T恤', '个性化定制T恤', 800, 'physical_gift', 10, 'products/tshirt.jpg', 'inactive', '2025-06-10 11:00:54', '2025-06-10 10:32:09');

-- ----------------------------
-- Table structure for redemptions
-- ----------------------------
DROP TABLE IF EXISTS `redemptions`;
CREATE TABLE `redemptions`  (
  `redemption_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '兑换ID，自增主键',
  `order_number` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '订单号，唯一',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户ID，外键关联users表',
  `product_id` int(11) NULL DEFAULT NULL COMMENT '产品ID，外键关联products表',
  `points_spent` int(11) NULL DEFAULT NULL COMMENT '花费的积分',
  `redemption_date` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '兑换日期，默认为当前时间',
  `status` enum('completed','pending','failed') CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT 'pending' COMMENT '状态(completed/pending/failed)',
  `notes` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注信息',
  PRIMARY KEY (`redemption_id`) USING BTREE,
  UNIQUE INDEX `idx_order_number`(`order_number`) USING BTREE,
  INDEX `product_id`(`product_id`) USING BTREE,
  INDEX `idx_user_id`(`user_id`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE,
  INDEX `idx_redemption_date`(`redemption_date`) USING BTREE,
  CONSTRAINT `redemptions_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `redemptions_ibfk_2` FOREIGN KEY (`product_id`) REFERENCES `products` (`product_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 22 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of redemptions
-- ----------------------------
INSERT INTO `redemptions` VALUES (1, 'ORD20250505001', 1, 1, 150, '2025-05-05 16:45:00', 'completed', '用户自取');
INSERT INTO `redemptions` VALUES (2, 'ORD20250508001', 2, 1, 200, '2025-05-08 17:20:00', 'completed', '已发送电子券');
INSERT INTO `redemptions` VALUES (3, 'ORD20250510001', 4, 5, 800, '2025-05-10 13:10:00', 'pending', '等待定制');
INSERT INTO `redemptions` VALUES (4, 'ORD20250515001', 1, 3, 1500, '2025-05-15 11:30:00', 'failed', '库存不足');
INSERT INTO `redemptions` VALUES (5, 'ORD20250520001', 4, 2, 300, '2025-05-20 14:25:00', 'completed', '已发送电子票');
INSERT INTO `redemptions` VALUES (6, 'ORD17495168187059005', 1, 1, 200, '2025-06-10 08:53:46', 'pending', '1');
INSERT INTO `redemptions` VALUES (7, 'ORD17495172673242933', 1, 2, 800, '2025-06-10 09:54:57', 'pending', '1');
INSERT INTO `redemptions` VALUES (8, 'ORD17495173056721245', 1, 2, 800, '2025-06-10 09:54:58', 'pending', '1');
INSERT INTO `redemptions` VALUES (9, 'ORD17495173492053724', 1, 1, 200, '2025-06-10 09:02:33', 'pending', '1');
INSERT INTO `redemptions` VALUES (10, 'ORD17495173875575174', 1, 2, 300, '2025-06-10 09:03:12', 'pending', '1');
INSERT INTO `redemptions` VALUES (11, 'ORD17495175820642211', 1, 4, 500, '2025-06-10 09:06:25', 'pending', '1');
INSERT INTO `redemptions` VALUES (12, 'ORD17495176574948512', 1, 3, 1500, '2025-06-10 09:07:41', 'pending', '1');
INSERT INTO `redemptions` VALUES (13, 'ORD17495176859502344', 1, 1, 800, '2025-06-10 09:54:59', 'pending', '1');
INSERT INTO `redemptions` VALUES (14, 'ORD17495177680913644', 1, 2, 300, '2025-06-10 09:09:32', 'pending', '1');
INSERT INTO `redemptions` VALUES (15, 'ORD17495179025860833', 1, 1, 800, '2025-06-10 09:55:00', 'pending', '1');
INSERT INTO `redemptions` VALUES (16, 'ORD17495182488977676', 1, 4, 500, '2025-06-10 09:17:32', 'pending', '11');
INSERT INTO `redemptions` VALUES (17, 'ORD17495193320195633', 1, 2, 300, '2025-06-10 09:35:36', 'pending', '1');
INSERT INTO `redemptions` VALUES (18, 'ORD17495204141187809', 1, 3, 800, '2025-06-10 09:55:01', 'pending', '1');
INSERT INTO `redemptions` VALUES (19, 'ORD17495205133353933', 1, 1, 200, '2025-06-10 09:55:33', 'pending', '收到了吗');
INSERT INTO `redemptions` VALUES (20, 'ORD17495205856528711', 1, 1, 200, '2025-06-10 09:56:31', 'pending', '啊');
INSERT INTO `redemptions` VALUES (21, 'ORD17495227894307094', 1, 2, 300, '2025-06-10 10:33:15', 'pending', '1');

-- ----------------------------
-- Table structure for users
-- ----------------------------
DROP TABLE IF EXISTS `users`;
CREATE TABLE `users`  (
  `user_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '用户ID，自增主键',
  `username` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用户名',
  `phone` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '手机号',
  `password_hash` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '密码哈希值',
  `avatar_url` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '头像URL',
  `register_date` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP COMMENT '注册日期，默认为当前时间',
  `last_login` datetime(0) NULL DEFAULT NULL COMMENT '最后登录时间',
  `status` enum('active','disabled') CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT 'active' COMMENT '状态(active/disabled)',
  `membership_Name` enum('normal','silver','gold','platinum') CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT 'normal' COMMENT '会员等级(normal/silver/gold/platinum)',
  `verified` tinyint(1) NULL DEFAULT 0 COMMENT '是否已验证(0/1)',
  `total_points_earned` int(11) NULL DEFAULT 0 COMMENT '累计获得积分',
  `current_points` int(11) NULL DEFAULT 0 COMMENT '当前可用积分',
  `points_spent` int(11) NULL DEFAULT 0 COMMENT '已花费积分',
  `userType` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`user_id`) USING BTREE,
  INDEX `idx_phone`(`phone`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE,
  INDEX `idx_membership`(`membership_Name`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 32 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of users
-- ----------------------------
INSERT INTO `users` VALUES (1, '邹志向', '18559697526', '123456', '/uploads/avatars/40a81771-faf9-4c54-8d8c-95765bab0fb8.jpg', '2025-05-28 10:59:12', '2025-05-27 14:30:22', 'active', 'gold', 1, 1500, 850, 650, '0');
INSERT INTO `users` VALUES (2, '王铎多', '13900139002', '123456', '/uploads/avatars/ba37326e-e9e7-496e-ba07-8efe2ab09d9d.jpg', '2025-05-28 10:59:12', '2025-05-28 09:15:10', 'active', 'silver', 1, 800, 450, 350, '1');
INSERT INTO `users` VALUES (3, '王五', '13700137003', '$2a$10$xJwv5z5v5z5v5z5v5z5v5e', 'avatars/user3.jpg', '2025-05-28 10:59:12', '2025-05-26 16:45:33', 'active', 'normal', 1, 300, 300, 0, '1');
INSERT INTO `users` VALUES (4, '赵云', '13600235433', '123456', 'avatars/user4.jpg', '2025-05-28 10:59:12', '2025-05-28 10:20:18', 'active', 'platinum', 1, 3000, 1200, 1800, '0');
INSERT INTO `users` VALUES (5, '钱七', '13500135005', '$2a$10$xJwv5z5v5z5v5z5v5z5v5e', 'avatars/user5.jpg', '2025-05-28 10:59:12', '2025-05-25 11:10:45', 'disabled', 'normal', 0, 0, 0, 0, '0');
INSERT INTO `users` VALUES (6, '周八', '13400138006', '$2a$10$xJwv5z5$...', 'avatars/user6.jpg', '2025-05-20 09:15:00', '2025-05-28 14:30:00', 'active', 'gold', 1, 2000, 1100, 900, '0');
INSERT INTO `users` VALUES (7, '吴九', '13300139007', '$2a$10$xJwv5z5$...', 'avatars/user7.png', '2025-05-18 16:45:00', '2025-05-28 11:20:00', 'active', 'silver', 1, 800, 450, 350, '1');
INSERT INTO `users` VALUES (8, '郑十', '13200136008', '$2a$10$xJwv5z5$...', 'avatars/user8.gif', '2025-05-15 10:30:00', '2025-05-27 09:10:00', 'active', 'platinum', 1, 3500, 2000, 1500, '0');
INSERT INTO `users` VALUES (9, '孙十一', '13100135009', '$2a$10$xJwv5z5$...', 'avatars/user9.jpg', '2025-05-10 14:20:00', '2025-05-25 13:45:00', 'disabled', 'normal', 0, 0, 0, 0, '0');
INSERT INTO `users` VALUES (10, '刘十二', '13000134010', '$2a$10$xJwv5z5$...', 'avatars/user10.png', '2025-05-05 11:10:00', '2025-05-28 16:55:00', 'active', 'gold', 1, 1800, 950, 850, '0');
INSERT INTO `users` VALUES (11, '陈祥', '15900138011', '$2a$10$xJwv5z5$...', 'avatars/user11.jpg', '2025-04-28 08:40:00', '2025-05-28 10:15:00', 'active', 'silver', 1, 600, 400, 200, '1');
INSERT INTO `users` VALUES (12, '林十四', '15800139012', '$2a$10$xJwv5z5$...', 'avatars/user12.png', '2025-04-20 13:25:00', '2025-05-27 17:30:00', 'active', 'normal', 0, 200, 200, 0, '0');
INSERT INTO `users` VALUES (13, '黄十五', '15700136013', '$2a$10$xJwv5z5$...', 'avatars/user13.gif', '2025-04-15 09:50:00', '2025-05-28 08:20:00', 'active', 'platinum', 1, 4000, 2500, 1500, '0');
INSERT INTO `users` VALUES (14, '赵十六', '15600135014', '$2a$10$xJwv5z5$...', 'avatars/user14.jpg', '2025-04-10 17:15:00', '2025-05-26 14:10:00', 'disabled', 'normal', 0, 0, 0, 0, '1');
INSERT INTO `users` VALUES (15, '杨十七', '15500134015', '$2a$10$xJwv5z5$...', 'avatars/user15.png', '2025-04-05 10:30:00', '2025-05-28 12:45:00', 'active', 'gold', 1, 2200, 1300, 900, '0');
INSERT INTO `users` VALUES (16, '你哈珀', '123312312', '123456', NULL, '2025-05-29 19:21:50', NULL, 'active', 'normal', 0, 0, 0, 0, '1');
INSERT INTO `users` VALUES (17, '西安市', '123142141', '123456', NULL, '2025-05-30 09:27:42', NULL, 'disabled', 'normal', 0, 0, 0, 0, '1');
INSERT INTO `users` VALUES (22, '雪婷满', '18472312323', '123456', NULL, '2025-05-30 09:44:30', NULL, 'active', 'normal', 0, 0, 0, 0, '0');
INSERT INTO `users` VALUES (24, '皆暮酒归', '13857423521', '123456', NULL, '2025-05-30 10:10:46', NULL, 'active', 'normal', 0, 0, 0, 0, '0');
INSERT INTO `users` VALUES (25, '水水水水水', '13859322441', '123456', NULL, '2025-06-03 09:22:41', NULL, 'active', 'normal', 0, 0, 0, 0, '0');
INSERT INTO `users` VALUES (26, '赵无极', '13852393431', '123456', '/uploads/avatars/bf16a58d-1404-46e2-a8c1-9ff367064229.jpg', '2025-06-04 08:37:06', NULL, 'active', 'normal', 0, 0, 0, 0, '1');
INSERT INTO `users` VALUES (27, '周迅强', '13539531221', '123456', NULL, '2025-06-04 11:42:19', NULL, 'active', 'normal', 0, 0, 0, 0, '0');
INSERT INTO `users` VALUES (28, '吴嘉龙', '13456931232', '123456', '/uploads/avatars/52066711-8d6e-4847-befc-658525632aaa.jpg', '2025-06-04 23:05:55', NULL, 'active', 'normal', 0, 0, 0, 0, '0');
INSERT INTO `users` VALUES (29, '方渐渐', '13852393434', '123456', NULL, '2025-06-04 23:07:51', NULL, 'disabled', 'normal', 0, 0, 0, 0, '0');
INSERT INTO `users` VALUES (30, '林四元', '13852393438', '123456', NULL, '2025-06-04 23:15:57', NULL, 'active', 'normal', 0, 0, 0, 0, '0');
INSERT INTO `users` VALUES (31, '周迅强', '13853912344', '123456', NULL, '2025-06-04 23:28:04', NULL, 'active', 'normal', 0, 0, 0, 0, '0');

SET FOREIGN_KEY_CHECKS = 1;
