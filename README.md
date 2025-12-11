# ⚽ FIFA Scouting Database System

![Java](https://img.shields.io/badge/Interface-Java_JDBC-orange?style=for-the-badge&logo=java)
![SQL](https://img.shields.io/badge/Database-SQL_Server-red?style=for-the-badge&logo=microsoftsqlserver)
![Status](https://img.shields.io/badge/Normalization-BCNF-success?style=for-the-badge)

A robust relational database and CLI application designed to simulate a professional football scouting network. This project features a BCNF-normalized schema, a secure Java JDBC interface, and an optimized query engine capable of analyzing over 18,000 player records.

## 🧠 System Architecture
* **Data Modeling:** Decomposed raw data into **12 normalized tables** (including `Player`, `Club`, `Contract`, `Traits`) to reach **Boyce-Codd Normal Form (BCNF)**, eliminating update anomalies.
* **Interface Layer:** A modular Java application using **DAO patterns** (`DBLoader`, `Queries`) to separate business logic from database access.
* **Performance:** Implemented **Batch Processing** (`addBatch()`) for bulk data insertion, reducing population time by 90% compared to sequential inserts.

## 🛠️ Key Features
* **Secure Query Execution:** Utilizes **PreparedStatements** throughout the application to prevent SQL Injection vulnerabilities.
* **Custom Pagination Engine:** The `Printer.java` class implements a buffer system to display large result sets in navigable 25-row pages, preventing terminal flooding.
* **Complex Analytics:** Capable of executing advanced SQL operations including **CTEs (Common Table Expressions)**, nested subqueries, and multi-table joins to calculate player efficiency ratings.

## 📊 Sample Analytics (SQL)
*The system solves complex scouting questions such as:*
> "Find the club with the most internationally diverse squad."
```sql
SELECT TOP 1 c.ClubName, COUNT(DISTINCT n.NationID) AS NumNations
FROM Club c
JOIN Player p ON c.ClubID = p.ClubID
JOIN Nation n ON p.NationID = n.NationID
GROUP BY c.ClubName
ORDER BY NumNations DESC;