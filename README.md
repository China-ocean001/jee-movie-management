# 🎬 JEE 电影管理系统

> JEE 2026 Exam — Spring Boot + JPA + Thymeleaf 电影管理 CRUD 系统

<div align="center">

[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-brightgreen?style=flat&logo=springboot)](https://spring.io/projects/spring-boot)
[![JPA](https://img.shields.io/badge/JPA-Hibernate-59666C?style=flat&logo=hibernate)](https://hibernate.org/orm/)
[![Thymeleaf](https://img.shields.io/badge/Thymeleaf-3.0-005F0F?style=flat)](https://www.thymeleaf.org/)
[![HSQLDB](https://img.shields.io/badge/HSQLDB-Embedded-8B0000?style=flat)](http://hsqldb.org/)
[![Gradle](https://img.shields.io/badge/Gradle-8.x-02303A?style=flat&logo=gradle)](https://gradle.org/)
[![JDK17](https://img.shields.io/badge/JDK-17-orange?style=flat&logo=openjdk)](https://openjdk.org/)
[![License](https://img.shields.io/badge/License-MIT-yellow?style=flat)](LICENSE)

</div>

---

## 📑 目录

- [📖 项目简介](#-项目简介)
- [✨ 功能特性](#-功能特性)
- [🏗️ 技术架构](#️-技术架构)
- [📁 项目结构](#-项目结构)
- [🗄️ 数据库设计](#️-数据库设计)
- [🚀 快速开始](#-快速开始)
- [📡 API 接口](#-api-接口)
- [🧪 测试](#-测试)

---

## 📖 项目简介

JEE (Java Enterprise Edition) 课程考试项目，基于 Spring Boot 3.x + Spring Data JPA 构建的电影信息管理系统。使用内嵌 HSQLDB 数据库，零配置即可运行，支持电影 CRUD、文件上传、数据校验、国际化等功能。

### 学习要点

- Spring Boot 3.x 基础配置与自动装配
- Spring Data JPA 数据访问与查询方法
- Thymeleaf 模板引擎页面渲染
- Spring MVC 表单处理与验证
- 文件上传与静态资源管理
- 全局异常处理最佳实践
- Gradle 构建工具使用

---

## ✨ 功能特性

| 功能 | 描述 | 状态 |
|------|------|------|
| 🎥 **电影列表** | 分页展示所有电影，支持搜索 | ✅ |
| ➕ **新增电影** | 表单录入电影信息 | ✅ |
| ✏️ **编辑电影** | 修改电影信息 | ✅ |
| 🗑️ **删除电影** | 确认后删除 | ✅ |
| 📤 **海报上传** | 上传电影海报图片 | ✅ |
| ✅ **数据校验** | 服务端表单验证 | ✅ |
| 🌍 **国际化** | i18n 中英文消息 | ✅ |
| ⚠️ **全局异常** | 统一错误处理 | ✅ |
| 📊 **初始化数据** | 启动时自动导入示例数据 | ✅ |

---

## 🏗️ 技术架构

```
┌─────────────────────────────────────┐
│         视图层 (Thymeleaf)           │
│  index │ movies │ movieForm │ upload │
├─────────────────────────────────────┤
│         控制层 (Controller)          │
│        MovieController              │
│    GET/POST/PUT/DELETE 映射         │
├─────────────────────────────────────┤
│         持久层 (JPA Repository)      │
│   MovieRepository                  │
│   UserRepository                   │
│   (继承 JpaRepository)             │
├─────────────────────────────────────┤
│         数据层                       │
│   HSQLDB (内嵌)                     │
│   ┌────────────┐  ┌────────────┐   │
│   │   Movie    │  │    User    │   │
│   └────────────┘  └────────────┘   │
└─────────────────────────────────────┘
```

---

## 🛠 技术栈

| 层级 | 技术 | 说明 |
|------|------|------|
| **框架** | Spring Boot 3.x | 新一代 Spring |
| **ORM** | Spring Data JPA (Hibernate) | 自动 CRUD |
| **模板** | Thymeleaf 3.0 | 服务端渲染 |
| **数据库** | HSQLDB (内嵌) | 零配置 |
| **校验** | Bean Validation | 注解校验 |
| **构建** | Gradle 8.x | Groovy DSL |
| **Java** | JDK 17 | LTS 版本 |

---

## 📁 项目结构

```
jee-movie-management/
├── build.gradle                        # Gradle 构建配置
├── settings.gradle                     # 项目设置
├── gradlew / gradlew.bat               # Gradle Wrapper
│
├── src/main/java/cn/jee/
│   ├── Jee2026ExamAApplication.java    # 🚀 Spring Boot 启动类
│   │
│   ├── controller/
│   │   └── MovieController.java        # 🎬 电影 CRUD 控制器
│   │       ├── listMovies()            # GET  /movies
│   │       ├── showCreateForm()        # GET  /movies/new
│   │       ├── createMovie()           # POST /movies
│   │       ├── showEditForm()          # GET  /movies/{id}/edit
│   │       ├── updateMovie()           # POST /movies/{id}
│   │       └── deleteMovie()           # GET  /movies/{id}/delete
│   │
│   ├── entity/
│   │   ├── Movie.java                  # 📦 电影实体
│   │   │   ├── id (Long, PK)
│   │   │   ├── title (String)
│   │   │   ├── director (String)
│   │   │   ├── year (Integer)
│   │   │   ├── genre (String)
│   │   │   └── posterUrl (String)
│   │   └── User.java                   # 📦 用户实体
│   │
│   ├── repository/
│   │   ├── MovieRepository.java        # 🗄️ 电影 JPA 仓库
│   │   └── UserRepository.java         # 🗄️ 用户 JPA 仓库
│   │
│   ├── exception/
│   │   └── GlobalExceptionHandler.java # ⚠️ 全局异常处理
│   │
│   └── DataInitializer.java            # 📊 启动数据初始化
│
├── src/main/resources/
│   ├── application.properties          # 应用配置
│   ├── messages.properties             # 国际化 (中文)
│   └── templates/
│       ├── index.html                  # 首页
│       ├── movies.html                 # 电影列表
│       ├── movieForm.html              # 添加/编辑表单
│       └── uploadForm.html             # 上传页面
│
├── src/test/java/cn/jee/
│   └── Jee2026ExamAApplicationTests.java  # 🧪 测试类
│
└── db/                                 # HSQLDB 数据文件
    ├── test.script
    ├── test.properties
    └── test.lck
```

---

## 🗄️ 数据库设计

### Movie (电影表)

| 字段 | 类型 | 约束 | 说明 |
|------|------|------|------|
| id | BIGINT | PK, AUTO | 电影ID |
| title | VARCHAR(100) | NOT NULL | 电影名称 |
| director | VARCHAR(50) | - | 导演 |
| year | INTEGER | - | 上映年份 |
| genre | VARCHAR(30) | - | 类型 |
| poster_url | VARCHAR(255) | - | 海报路径 |

### User (用户表)

| 字段 | 类型 | 约束 | 说明 |
|------|------|------|------|
| id | BIGINT | PK, AUTO | 用户ID |
| username | VARCHAR(50) | UNIQUE | 用户名 |
| password | VARCHAR(100) | - | 密码 |

---

## 🚀 快速开始

### 📋 环境要求

| 软件 | 版本 |
|------|------|
| JDK | 17+ |
| Gradle | 8.x (或使用 Wrapper) |

### 🔧 启动

```bash
# 方式一：Gradle Wrapper (推荐，无需安装Gradle)
./gradlew bootRun           # macOS/Linux
gradlew.bat bootRun         # Windows

# 方式二：直接运行 Jar
./gradlew bootJar
java -jar build/libs/*.jar
```

访问 http://localhost:8080

---

## 📡 API 接口

| 方法 | 路径 | 说明 | 返回 |
|------|------|------|------|
| GET | `/` | 首页 | index.html |
| GET | `/movies` | 电影列表 | movies.html |
| GET | `/movies/new` | 新增表单 | movieForm.html |
| POST | `/movies` | 保存电影 | redirect:/movies |
| GET | `/movies/{id}/edit` | 编辑表单 | movieForm.html |
| POST | `/movies/{id}` | 更新电影 | redirect:/movies |
| GET | `/movies/{id}/delete` | 删除电影 | redirect:/movies |
| GET | `/upload` | 上传页面 | uploadForm.html |

### 示例数据

启动后自动导入 4 部示例电影：
- 《肖申克的救赎》(1994)
- 《阿甘正传》(1994)
- 《盗梦空间》(2010)
- 《星际穿越》(2014)

---

## 🧪 测试

```bash
# 运行所有测试
./gradlew test

# 运行单个测试类
./gradlew test --tests Jee2026ExamAApplicationTests
```

---

## ☕ 支持作者

如果这个项目对你有帮助，欢迎请我喝杯咖啡~

<div align="center">

| <img src="https://raw.githubusercontent.com/China-ocean001/campus-repair-platform/master/sponsor/alipay.jpg" width="260" alt="支付宝"> | <img src="https://raw.githubusercontent.com/China-ocean001/campus-repair-platform/master/sponsor/wechat.jpg" width="260" alt="微信支付"> |
|:---:|:---:|
| **支付宝** | **微信支付** |

</div>

---

## 📄 License

MIT License — 仅供学习交流使用

---

<div align="center">

**⭐ 如果这个项目对你有帮助，请给一个 Star！**

</div>
