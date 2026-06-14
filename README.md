# 🎬 JEE 电影管理系统

> JEE 2026 Exam — Spring Boot + JPA 电影管理 CRUD 系统

[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![JPA](https://img.shields.io/badge/JPA-Hibernate-59666C.svg)](https://hibernate.org/orm/)
[![Thymeleaf](https://img.shields.io/badge/Thymeleaf-3.0-005F0F.svg)](https://www.thymeleaf.org/)
[![Gradle](https://img.shields.io/badge/Gradle-8.x-02303A.svg)](https://gradle.org/)
[![License](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)

## 📖 项目简介

Spring Boot 课程考试项目，实现电影信息的管理功能，包括 CRUD 操作、文件上传、数据校验等。

## ✨ 功能特性

- 🎥 **电影管理**：增删改查电影信息
- 📤 **文件上传**：电影海报/封面上传
- ✅ **数据校验**：表单输入校验
- 🌍 **国际化**：i18n 消息配置
- 🗄️ **HSQLDB**：内嵌数据库，开箱即用
- ⚠️ **全局异常处理**：统一错误响应

## 🛠 技术栈

| 层级 | 技术 |
|------|------|
| **框架** | Spring Boot 3.x |
| **ORM** | Spring Data JPA (Hibernate) |
| **模板引擎** | Thymeleaf |
| **数据库** | HSQLDB (内嵌) |
| **构建工具** | Gradle |
| **Java** | JDK 17 |

## 📁 项目结构

```
jee-movie-management/
├── src/main/java/cn/jee/
│   ├── controller/
│   │   └── MovieController.java    # 电影 CRUD 控制器
│   ├── entity/
│   │   ├── Movie.java              # 电影实体
│   │   └── User.java               # 用户实体
│   ├── repository/
│   │   ├── MovieRepository.java    # 电影 JPA 仓库
│   │   └── UserRepository.java     # 用户 JPA 仓库
│   ├── exception/
│   │   └── GlobalExceptionHandler.java
│   ├── DataInitializer.java        # 数据初始化
│   └── Jee2026ExamAApplication.java
├── src/main/resources/
│   └── templates/                  # Thymeleaf 模板
│       ├── index.html
│       ├── movies.html
│       ├── movieForm.html
│       └── uploadForm.html
├── build.gradle
└── settings.gradle
```

## 🚀 快速开始

```bash
# 启动（内嵌 HSQLDB，零配置）
./gradlew bootRun
```

访问 http://localhost:8080

## 📄 License

MIT License — 仅供学习交流使用
