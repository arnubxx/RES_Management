# 🍽️ Restaurant Management System

A comprehensive Java-based desktop application for managing restaurant operations including reservations, orders, billing, and employee management.

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-005C84?style=for-the-badge&logo=mysql&logoColor=white)
![Swing](https://img.shields.io/badge/Swing-GUI-blue?style=for-the-badge)

## 📸 Screenshots

### Login Screen
![Login Screen](screenshots/Login.png)

### Login Options
![Login Options](screenshots/Login_Option.png)

### Admin Dashboard
![Admin Dashboard](screenshots/Admin_Work.png)

### Home Screen
![Home Screen](screenshots/Home.png)

### Create Order
![Create Order](screenshots/Create_Order.png)

### Update Order
![Update Order](screenshots/Update_Order.png)

### Cancel Order
![Cancel Order](screenshots/Cancel_Order.png)

### Update Employee
![Update Employee](screenshots/Update_Employee.png)

### Generate Bill
![Generate Bill](screenshots/Generate_Bill.png)

## ✨ Features

- 🔐 **Secure Authentication** - User login and signup functionality
- 📋 **Table Reservation Management** - Book and manage table reservations
- 🍔 **Menu & Item Management** - Add, update, and delete menu items
- 📦 **Order Processing** - Create, update, and cancel orders
- 💰 **Billing System** - Generate and check customer bills
- 👥 **Employee Management** - Add, update, and delete employee records
- 🗄️ **MySQL Database Integration** - Persistent data storage
- 🎨 **Intuitive GUI** - User-friendly interface built with Java Swing

## 🛠️ Technologies Used

- **Language**: Java
- **GUI Framework**: Java Swing
- **Database**: MySQL
- **Connectivity**: JDBC (Java Database Connectivity)
- **Build Tool**: Apache Ant
- **IDE**: NetBeans

## 📋 Prerequisites

Before running this application, ensure you have:

- Java JDK 8 or higher
- MySQL Server (5.7 or higher)
- NetBeans IDE (recommended) or Apache Ant
- MySQL JDBC Driver

## 🚀 Installation & Setup

### 1. Clone the Repository
```bash
git clone https://github.com/arnubxx/RES_Management.git
cd RES_Management
```

### 2. Set Up MySQL Database
```sql
-- Create database
CREATE DATABASE rms;

-- Use the database
USE rms;

-- Create necessary tables (example structure)
-- Add your table creation scripts here
```

### 3. Configure Database Connection

Update the database credentials in `src/Restaurant_Management/Connectionclass.java`:

```java
con = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/rms",
    "YOUR_USERNAME",  // Change to your MySQL username
    "YOUR_PASSWORD"   // Change to your MySQL password
);
```

### 4. Build and Run

#### Option A: Using NetBeans IDE
1. Open NetBeans
2. File → Open Project
3. Navigate to the `RES_Management` folder
4. Right-click on project → Clean and Build
5. Right-click on project → Run

#### Option B: Using Command Line (Ant)
```bash
# Clean previous builds
ant clean

# Compile the project
ant compile

# Create JAR file
ant jar

# Run the application
java -jar dist/Res_Management_System.jar
```

## 📁 Project Structure

```
RES_Management/
├── src/
│   └── Restaurant_Management/
│       ├── AboutPage.java
│       ├── Add_Item.java
│       ├── Admin.java
│       ├── Cancel_Order.java
│       ├── Check_Bill.java
│       ├── Connectionclass.java
│       ├── CreateOrder.java
│       ├── Delete_Employee.java
│       ├── Delete_Item.java
│       ├── Generate_Bill.java
│       ├── Home.java
│       ├── Index.java
│       ├── Jlabel.java
│       ├── LogIn.java
│       ├── Signup.java
│       ├── Update_Employee.java
│       ├── Update_Order.java
│       └── Icon/
├── build/
├── nbproject/
├── build.xml
└── README.md
```

## 🎯 Key Modules

| Module | Description |
|--------|-------------|
| **Login/Signup** | User authentication and registration |
| **Admin Panel** | Administrative dashboard and controls |
| **Order Management** | Create, update, cancel orders |
| **Item Management** | Add, update, delete menu items |
| **Employee Management** | Manage employee records |
| **Billing** | Generate and check bills |
| **Database** | MySQL connectivity and operations |

## 💡 How to Use

1. **Login/Register**: Start the application and login with credentials or create a new account
2. **Navigate Dashboard**: Access different modules from the main menu
3. **Manage Orders**: Create new orders, update existing ones, or cancel orders
4. **Handle Billing**: Generate bills for customers and check payment status
5. **Manage Items**: Add new menu items or update existing inventory
6. **Employee Records**: Maintain employee information and records

## 🔧 Troubleshooting

### Common Issues

**Database Connection Error:**
- Ensure MySQL server is running
- Verify database credentials in `Connectionclass.java`
- Check if database `rms` exists

**ClassNotFoundException:**
- Ensure MySQL JDBC driver is in the classpath
- Add `mysql-connector-java.jar` to project libraries

**Build Errors:**
- Clean and rebuild the project
- Check Java version compatibility

## 👨‍💻 Developer

**Arnub Datta**
- GitHub: [@arnubxx](https://github.com/arnubxx)
- LinkedIn: [Add your LinkedIn profile]
- Email: [Add your email]

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

## 🙏 Acknowledgments

- Built with Java Swing for GUI components
- MySQL for reliable data storage
- NetBeans IDE for development environment

---

⭐ **If you found this project useful, please consider giving it a star!** ⭐
