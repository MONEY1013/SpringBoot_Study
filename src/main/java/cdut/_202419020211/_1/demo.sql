create database if not exists SpringBoot_ai;
use SpringBoot_ai;
CREATE TABLE student (
                         id INT PRIMARY KEY AUTO_INCREMENT,
                         name VARCHAR(50) NOT NULL,
                         age INT NOT NULL,
                         gender VARCHAR(10) NOT NULL,
                         address VARCHAR(255) NOT NULL,
                         enrollment_date DATE NOT NULL
);
-- 插入10条随机学生数据
INSERT INTO student (name, age, gender, address, enrollment_date) VALUES
                                                                      ('张三', 18, '男', '北京市海淀区', '2024-09-01'),
                                                                      ('李四', 19, '女', '上海市浦东新区', '2024-09-01'),
                                                                      ('王五', 17, '男', '广州市天河区', '2023-09-01'),
                                                                      ('赵六', 18, '女', '深圳市南山区', '2024-09-01'),
                                                                      ('钱七', 19, '男', '成都市锦江区', '2023-09-01'),
                                                                      ('孙八', 17, '女', '杭州市西湖区', '2024-09-01'),
                                                                      ('周九', 18, '男', '武汉市武昌区', '2023-09-01'),
                                                                      ('吴十', 19, '女', '重庆市渝中区', '2024-09-01'),
                                                                      ('郑一', 17, '男', '南京市玄武区', '2023-09-01'),
                                                                      ('王二', 18, '女', '天津市和平区', '2024-09-01');