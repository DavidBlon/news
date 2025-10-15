# news 项目
这是一个包含后端（Java Web）和前端（Vue 3 + Vite）的小型新闻系统项目。
---

## 本地运行（前端）

前端位于仓库的前端子目录，使用 Node + Vite。

前提：已安装 Node.js（建议 16+）和 npm。

在项目根或直接在 `news_ui` 目录运行：
```cmd
cd <前端目录路径>
npm install
npm run dev
```

启动成功后，默认会在控制台显示本地地址（例如 http://localhost:8001/），在浏览器打开即可预览。

要构建生产包：
```cmd
npm run build
```

---

## 本地运行（后端）

后端位于仓库的后端子目录，结构为传统 Java Web 项目（`src`、`web/WEB-INF` 等）。

运行方式取决于你的开发环境：

1. 使用 IDE（推荐）
   - 用 IntelliJ IDEA 或 Eclipse 导入为 Java Web / Maven/Gradle 项目（如果项目中含有 `pom.xml` 或 `build.gradle`，按常规导入）。
   - 配置 Tomcat 或其他 Servlet 容器为运行配置，或将项目导出为 WAR 包部署到 Tomcat 的 `webapps` 下。

2. 手动部署
   - 如果没有构建工具配置，可将 `news/web` 按照标准 WebApp 结构打包为 WAR，部署到 Tomcat。

注意：项目可能需要数据库（请查看后端目录下的 jdbc 配置文件并准备相应的数据库）。

---

## 环境与依赖

- Node.js + npm（用于前端）
- Java + Tomcat（或你常用的 Servlet 容器）
- MySQL（若项目依赖数据库，请根据 `jdbc.properties` 配置创建数据库与表）

---

## 数据库（安装与初始化）

项目使用 MySQL 作为数据库。仓库中已包含示例数据导出文件 `news.sql`，请按下面步骤初始化数据库：

1. 安装 MySQL（或使用已有的 MySQL 实例）。建议版本：MySQL 5.7 / 8.x。
2. 在 MySQL 中创建数据库并设置字符集：

```sql
CREATE DATABASE news CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
```

3. 导入仓库中的 `news.sql` 文件（在项目根）：

命令行示例：
```bash
mysql -u <db_user> -p < news.sql
```
或
```bash
mysql -u <db_user> -p -e "source /path/to/news.sql"
```

4. 配置 JDBC 连接信息：
   - 项目中有 JDBC 配置文件（示例路径在后端子目录下的 `jdbc.properties`），其中包含如下默认配置：

```properties
driverClassName=com.mysql.cj.jdbc.Driver
url=jdbc:mysql://localhost:3306/news
username=root
password=123456
```

   - 请根据你的数据库实际信息修改 `url`、`username` 和 `password`。部署时请避免将明文密码提交到仓库，推荐使用环境变量或在部署管道中注入配置文件。

5. 启动后端应用（使用你的 IDE 或将 war 部署到 Tomcat），确认能连接到数据库并且接口正常工作。

常见问题：
- 若导入时报错字符集或排序规则问题，请确认数据库字符集为 utf8mb4。
- 若连接被拒绝，检查防火墙与 MySQL 的 bind-address 配置（是否允许远程连接）。


## Gitee 仓库管理建议

1. 成员与权限
   - 在 Gitee 仓库页面：点击“设置”->“成员”，添加协作者并设置读写权限（或通过组织/团队管理）。
2. README 与分支保护
   - 可在仓库设置中启用分支保护（main 分支），防止直接强推。
3. CI/CD（可选）
   - Gitee 支持与多种 CI 平台集成（如 GitHub Actions 类似的 Gitee 自带 CI、或者使用 Jenkins）。
   - 常见做法：在前端目录添加构建脚本并配置 CI 文件（例如 GitHub Actions 的 workflow），或使用 Gitee Pages 部署静态前端。

示例（使用 Gitee CI/自托管）流程：
  - 前端：在 CI 中执行 `npm ci && npm run build`，然后将构建产物部署到服务器或 Gitee Pages。
  - 后端：在 CI 中构建并打包（Maven/Gradle），然后部署到目标服务器。

---

如果你希望，我可以：
- 在仓库根添加更完整的运行文档（包含数据库建表语句和端口信息）；
- 帮你在 Gitee 页面上（通过步骤指导）设置成员或分支保护；
- 为前端添加 CI 配置（简单的 GitHub Actions 或 Gitee CI 模板）并提交到仓库。

请告诉我你下一步想要我做的内容。
