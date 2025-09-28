# 🎓 Enterprise Programming Laboratory

[![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-F2F4F9?style=for-the-badge&logo=spring-boot)](https://spring.io/projects/spring-boot)
[![Hibernate](https://img.shields.io/badge/Hibernate-59666C?style=for-the-badge&logo=Hibernate&logoColor=white)](https://hibernate.org/)
[![MySQL](https://img.shields.io/badge/MySQL-00000F?style=for-the-badge&logo=mysql&logoColor=white)](https://www.mysql.com/)
[![Servlet](https://img.shields.io/badge/Java_Servlet-007396?style=for-the-badge&logo=java&logoColor=white)](https://docs.oracle.com/javaee/6/tutorial/doc/bnafd.html)

> **Semester 5 Enterprise Programming Lab Manual** 📚  
> Complete implementation of advanced Java enterprise technologies

---

## 👨‍🎓 Student Information

| **Field** | **Details** |
|-----------|-------------|
| **Name** | Subhadeep Roy |
| **Enrollment Number** | 2303051050922 |
| **Division** | 5A1 |
| **Semester** | 5 |
| **Subject** | Enterprise Programming |

---

## 📋 Table of Contents

1. [🚀 Quick Start](#-quick-start)
2. [🔧 Prerequisites](#-prerequisites)
3. [📚 Practical Overview](#-practical-overview)
4. [⚙️ Setup Instructions](#%EF%B8%8F-setup-instructions)
5. [🏃‍♂️ Running the Applications](#%EF%B8%8F-running-the-applications)
6. [🛠️ Technologies Used](#%EF%B8%8F-technologies-used)
7. [📁 Project Structure](#-project-structure)
8. [🔍 Detailed Practical Guide](#-detailed-practical-guide)
9. [🤝 Contributing](#-contributing)
10. [📄 License](#-license)

---

## 🚀 Quick Start

```bash
# Clone the repository
git clone https://github.com/bled1908/Enterprise-Programming-Lab.git
cd Enterprise-Programming-Lab

# Choose your practical and follow the specific setup instructions
cd Practical_01  # For JDBC Demo
# or
cd Practical_05  # For Hibernate CRUD
# or  
cd Practical_06  # For Spring Boot CRUD
```

---

## 🔧 Prerequisites

### Software Requirements

| **Technology** | **Version** | **Purpose** |
|----------------|-------------|-------------|
| ☕ **Java JDK** | 8+ | Core development platform |
| 🗄️ **MySQL** | 8.0+ | Database for practicals 1-6 |
| 🔷 **Oracle DB** | 11g+ | Database for practical 4 |
| 🌐 **Apache Tomcat** | 9.0+ | Servlet container for web apps |
| 📦 **Maven** | 3.6+ | Build tool for Spring projects |
| 🏗️ **IDE** | IntelliJ IDEA / Eclipse | Development environment |

### Java Dependencies
- JDBC Drivers (MySQL, Oracle)
- Servlet API
- JSP API
- Hibernate ORM
- Spring Boot Framework
- Spring Data JPA

---

## 📚 Practical Overview

| **Practical** | **Topic** | **Technologies** | **Difficulty** |
|---------------|-----------|------------------|----------------|
| **01** | 🔗 MySQL JDBC Connectivity | JDBC, MySQL | ⭐⭐ |
| **02** | 📊 PreparedStatement & ResultSet | JDBC, Advanced SQL | ⭐⭐ |
| **03** | 🌐 Servlet Programming | Servlets, HTTP, Sessions | ⭐⭐⭐ |
| **04** | 📄 JSP Development | JSP, Oracle DB | ⭐⭐⭐ |
| **05** | 🧠 Hibernate ORM | Hibernate, JPA, CRUD | ⭐⭐⭐⭐ |
| **06** | 🚀 Spring Boot CRUD | Spring Boot, JPA Repository | ⭐⭐⭐⭐ |
| **07** | 🔥 Spring Boot REST API | REST Controllers, Web Services | ⭐⭐⭐⭐⭐ |

---

## ⚙️ Setup Instructions

### 1. Database Setup

#### MySQL Configuration (Practicals 1, 2, 5, 6, 7)
```sql
-- Create database
CREATE DATABASE enterprise_lab;

-- Create user (optional)
CREATE USER 'ep_user'@'localhost' IDENTIFIED BY 'your_password';
GRANT ALL PRIVILEGES ON enterprise_lab.* TO 'ep_user'@'localhost';
FLUSH PRIVILEGES;
```

#### Oracle Configuration (Practical 4)
```sql
-- Connect as SYSTEM user
-- Create necessary tables as per JSP requirements
```

### 2. Environment Configuration

#### Update Database Credentials
**For JDBC Practicals (1, 2):**
```java
private static final String DB_URL = "jdbc:mysql://localhost:3306/enterprise_lab";
private static final String USER = "root";
private static final String PASS = "your_password";
```

**For Hibernate (Practical 5):**
```xml
<!-- Update hibernate.cfg.xml -->
<property name="connection.url">jdbc:mysql://localhost:3306/enterprise_lab</property>
<property name="connection.username">root</property>
<property name="connection.password">your_password</property>
```

**For Spring Boot (Practicals 6, 7):**
```properties
# Update application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/enterprise_lab
spring.datasource.username=root
spring.datasource.password=your_password
```

---

## 🏃‍♂️ Running the Applications

### Standalone Java Applications
```bash
# Compile and run JDBC practicals
javac -cp ".:mysql-connector-java.jar" Practical_1_MySQL_JDBC_Demo.java
java -cp ".:mysql-connector-java.jar" Practical_1_MySQL_JDBC_Demo
```

### Web Applications (Servlet/JSP)
```bash
# Deploy to Tomcat webapps folder
cp -r Practical_03/ $CATALINA_HOME/webapps/
# Access: http://localhost:8080/Practical_03/login.html
```

### Spring Boot Applications
```bash
# Navigate to practical directory
cd Practical_06  # or Practical_07

# Run using Maven
mvn spring-boot:run

# Or compile and run JAR
mvn clean package
java -jar target/hibernate-practical-1.0.jar
```

---

## 🛠️ Technologies Used

### Core Technologies
- **☕ Java 8+** - Primary programming language
- **🔗 JDBC** - Database connectivity layer
- **🌐 Java Servlets** - Server-side Java web technology
- **📄 JSP (JavaServer Pages)** - Dynamic web page creation

### Frameworks & Libraries
- **🏗️ Spring Boot 2.x** - Enterprise application framework
- **🔍 Spring Data JPA** - Data access abstraction
- **🧠 Hibernate ORM 5.x** - Object-relational mapping
- **📦 Maven** - Dependency management and build tool

### Databases
- **🗄️ MySQL 8.0** - Primary relational database
- **🔷 Oracle 11g** - Enterprise database (Practical 4)

### Development Tools
- **🐱‍💻 Apache Tomcat 9** - Servlet container
- **🎯 IntelliJ IDEA** - Integrated development environment
- **📊 MySQL Workbench** - Database administration tool

---

## 📁 Project Structure

```
Enterprise-Programming-Lab/
├── 📄 README.md                              # This comprehensive guide
├── 📋 Subhadeep_Roy_2303051050922_EP_Lab_Manual.docx
│
├── 📁 Practical_01/                          # JDBC Basic Connectivity
│   └── 🔗 Practical_1_MySQL_JDBC_Demo.java
│
├── 📁 Practical_02/                          # Advanced JDBC Operations
│   └── 📊 Practical_2_PS_RS_Demo.java
│
├── 📁 Practical_03/                          # Servlet Programming
│   ├── 🌐 Practical_3_AuthServlet.java      # Authentication servlet
│   ├── 💬 Practical_3_ChatServer.java       # Chat server implementation
│   ├── 👤 Practical_3_ChatClient.java       # Chat client
│   ├── 🔐 login.html                        # Login interface
│   └── 📁 WEB-INF/
│       └── ⚙️ web.xml                       # Web application config
│
├── 📁 Practical_04/                          # JSP Development
│   ├── 📄 Practical_4_Display_Records.jsp   # Data display page
│   └── ➕ Practical_4_Insert_Record.jsp     # Data insertion page
│
├── 📁 Practical_05/                          # Hibernate ORM
│   ├── 🏗️ pom.xml                          # Maven configuration
│   ├── 👨‍💼 Employee.java                    # Entity class
│   ├── 🔄 Practical_5_HibernateCRUD.java    # CRUD operations
│   └── 📁 src/main/resources/
│       └── ⚙️ hibernate.cfg.xml            # Hibernate configuration
│
├── 📁 Practical_06/                          # Spring Boot CRUD
│   ├── 🚀 Application.java                  # Spring Boot main class
│   ├── 👨‍💼 Employee.java                    # JPA entity
│   ├── 🗃️ EmployeeRepository.java           # Data repository
│   ├── 🏃 Practical_6_SpringCRUD.java       # CRUD runner
│   └── ⚙️ application.properties           # Application config
│
└── 📁 Practical_07/                          # Spring Boot REST API
    ├── 🚀 Practical_7_Application.java      # Main application
    ├── 🌐 EmployeeController.java           # REST controller
    ├── 🔧 EmployeeService.java              # Service layer
    ├── 🗃️ EmployeeRepository.java           # Data access layer
    ├── 👨‍💼 Employee.java                    # JPA entity
    └── ⚙️ application.properties           # Configuration
```

---

## 🔍 Detailed Practical Guide

### 🔗 Practical 01: MySQL JDBC Demo
**🎯 Objective:** Learn basic JDBC connectivity and database operations

**✨ Features:**
- ✅ Database connection establishment
- ✅ Table creation and manipulation
- ✅ CRUD operations using Statement
- ✅ Proper resource management
- ✅ Exception handling

**📋 Prerequisites:**
- MySQL server running
- MySQL Connector/J JAR file
- Database `enterprise_lab` created

**🚀 Run Command:**
```bash
javac -cp ".:mysql-connector-java-8.0.33.jar" Practical_1_MySQL_JDBC_Demo.java
java -cp ".:mysql-connector-java-8.0.33.jar" Practical_1_MySQL_JDBC_Demo
```

---

### 📊 Practical 02: PreparedStatement & ResultSet Demo
**🎯 Objective:** Master advanced JDBC features and security best practices

**✨ Features:**
- 🛡️ SQL injection prevention using PreparedStatement
- 📊 Advanced ResultSet navigation
- 🔍 Dynamic query building
- 📈 Performance optimization techniques
- 🔄 Batch processing operations

**🚀 Run Command:**
```bash
javac -cp ".:mysql-connector-java-8.0.33.jar" Practical_2_PS_RS_Demo.java
java -cp ".:mysql-connector-java-8.0.33.jar" Practical_2_PS_RS_Demo
```

---

### 🌐 Practical 03: Advanced Servlet Programming
**🎯 Objective:** Develop dynamic web applications using Servlets

**✨ Features:**
- 🔐 User authentication system
- 🍪 Cookie management
- 📝 Session handling
- 🌐 HTTP request/response processing
- 💬 Real-time chat application
- 📋 Form processing

**📋 Deployment:**
1. Copy the entire `Practical_03` folder to Tomcat's `webapps` directory
2. Start Tomcat server
3. Access: `http://localhost:8080/Practical_03/login.html`

**🔐 Login Credentials:**
- Username: `subha`
- Password: `epj123`

---

### 📄 Practical 04: JSP Development
**🎯 Objective:** Create dynamic web pages using JSP technology

**✨ Features:**
- 🎨 Dynamic HTML generation
- 🔗 Database integration with Oracle
- 📊 Data display in tabular format
- ➕ Record insertion functionality
- 🎭 Embedded Java code in HTML

**📋 Setup:**
1. Configure Oracle database connection
2. Deploy JSP files to Tomcat
3. Access the application through web browser

---

### 🧠 Practical 05: Hibernate ORM Framework
**🎯 Objective:** Implement Object-Relational Mapping using Hibernate

**✨ Features:**
- 🗃️ Entity mapping with annotations
- 🔄 Complete CRUD operations
- ⚙️ Hibernate configuration
- 💾 Session management
- 🔍 HQL (Hibernate Query Language)

**🚀 Run Commands:**
```bash
cd Practical_05
mvn compile exec:java -Dexec.mainClass="Practical_5_HibernateCRUD"
```

**📊 Key Concepts:**
- Entity annotations (@Entity, @Id, @Column)
- SessionFactory and Session management
- Transaction handling
- Hibernate lifecycle methods

---

### 🚀 Practical 06: Spring Boot CRUD Application
**🎯 Objective:** Build enterprise applications using Spring Boot

**✨ Features:**
- 🏗️ Auto-configuration
- 🗃️ Spring Data JPA repositories
- ⚡ Embedded server (Tomcat)
- 🔧 Dependency injection
- 📊 CommandLineRunner for testing

**🚀 Run Commands:**
```bash
cd Practical_06
mvn spring-boot:run
```

**📋 Application Flow:**
1. Spring Boot auto-configures the application
2. JPA repositories handle data access
3. CommandLineRunner executes CRUD operations
4. Results displayed in console

---

### 🔥 Practical 07: Spring Boot REST API
**🎯 Objective:** Develop RESTful web services with Spring Boot

**✨ Features:**
- 🌐 REST controller with full CRUD endpoints
- 🏗️ Layered architecture (Controller → Service → Repository)
- 📡 JSON request/response handling
- ⚡ Embedded Tomcat server
- 🔍 Spring Data JPA integration

**🚀 Run Commands:**
```bash
cd Practical_07
mvn spring-boot:run
```

**📡 API Endpoints:**
```http
GET    /api/employees          # Get all employees
GET    /api/employees/{id}     # Get employee by ID
POST   /api/employees          # Create new employee
PUT    /api/employees/{id}     # Update employee
DELETE /api/employees/{id}     # Delete employee
```

**🧪 Test with cURL:**
```bash
# Get all employees
curl http://localhost:8080/api/employees

# Create new employee
curl -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d '{"name":"John Doe","email":"john@example.com","department":"IT"}'
```

---

## 🎯 Learning Outcomes

After completing all practicals, students will master:

### 🔗 **Database Connectivity**
- JDBC fundamentals and advanced features
- Connection pooling and resource management
- SQL injection prevention techniques

### 🌐 **Web Development**
- Servlet lifecycle and HTTP processing
- JSP syntax and embedded Java code
- Session management and state handling

### 🏗️ **Enterprise Frameworks**
- Hibernate ORM concepts and configuration
- Spring Boot auto-configuration
- Dependency injection and IoC containers

### 📡 **Web Services**
- RESTful API design principles
- JSON serialization/deserialization
- HTTP status codes and error handling

### 🏛️ **Architectural Patterns**
- MVC (Model-View-Controller) pattern
- Layered architecture design
- Repository pattern implementation

---

## 🤝 Contributing

We welcome contributions to improve this lab manual! Here's how you can help:

### 🐛 Bug Reports
1. Check existing issues first
2. Create detailed bug reports with:
   - Environment details
   - Steps to reproduce
   - Expected vs actual behavior
   - Screenshots (if applicable)

### ✨ Feature Requests
1. Propose new practicals or improvements
2. Provide clear use cases
3. Consider backward compatibility

### 🔧 Code Contributions
1. Fork the repository
2. Create a feature branch: `git checkout -b feature/amazing-feature`
3. Commit changes: `git commit -m 'Add amazing feature'`
4. Push to branch: `git push origin feature/amazing-feature`
5. Open a Pull Request

### 📝 Documentation
- Improve README sections
- Add code comments
- Create tutorial videos
- Write blog posts

---

## 📞 Support & Contact

### 🎓 Academic Support
- **Instructor:** [Your Instructor Name]
- **Lab Assistant:** [Assistant Name]
- **Office Hours:** [Time and Location]

### 💻 Technical Issues
- **GitHub Issues:** [Create an Issue](https://github.com/bled1908/Enterprise-Programming-Lab/issues)
- **Email:** [your-email@university.edu]
- **Discord/Slack:** [Lab Group Chat]

### 📚 Additional Resources
- [Oracle Java Documentation](https://docs.oracle.com/javase/)
- [Spring Boot Reference Guide](https://docs.spring.io/spring-boot/docs/current/reference/htmlsingle/)
- [Hibernate User Guide](https://docs.jboss.org/hibernate/orm/current/userguide/html_single/Hibernate_User_Guide.html)

---

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

```
MIT License

Copyright (c) 2024 Subhadeep Roy

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```

---

## 🏆 Acknowledgments

### 👨‍🏫 Special Thanks
- **University Faculty** for providing comprehensive curriculum
- **Open Source Community** for amazing frameworks and tools
- **Fellow Students** for collaboration and feedback

### 🛠️ Tools & Technologies
- **JetBrains IntelliJ IDEA** - Ultimate IDE for Java development
- **Visual Studio Code** - Lightweight editor for web development
- **GitHub** - Version control and collaboration platform
- **Stack Overflow** - Community-driven Q&A platform

---

<div align="center">

### 🌟 Star this repository if it helped you! 🌟

[![GitHub stars](https://img.shields.io/github/stars/bled1908/Enterprise-Programming-Lab?style=social)](https://github.com/bled1908/Enterprise-Programming-Lab/stargazers)
[![GitHub forks](https://img.shields.io/github/forks/bled1908/Enterprise-Programming-Lab?style=social)](https://github.com/bled1908/Enterprise-Programming-Lab/network/members)

**Made with ❤️ by [Subhadeep Roy](https://github.com/bled1908)**

---

*🎓 "Learning never exhausts the mind." - Leonardo da Vinci*

</div>