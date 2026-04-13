# Selenium Data-Driven Testing with Apache POI

Demonstrates **Data-Driven Testing** in Selenium using Apache POI to read/write Excel files — a key skill in automation frameworks.

## 📋 Topics Covered

| File | Description |
|------|-------------|
| `ReadDataFromExcel.java` | Read a single cell value from an Excel file |
| `ReadDataFromExcel1.java` | Read data from a specific row/column |
| `ReadMultipleData.java` | Read multiple rows from Excel in a loop |
| `WriteDataIntoExcel.java` | Write test results back into Excel |
| `FileInput.java` | Using FileInputStream to open Excel files |
| `DataDrivenFramework.java` | Basic data-driven test framework skeleton |

## 📂 Excel File Setup

Create a folder `ExcelFile` and place your `.xlsx` test data file there.

**Example Excel structure:**
```
| Username      | Password |
|---------------|----------|
| testuser1     | pass123  |
| testuser2     | pass456  |
```

> 💡 Update the file path in each class to match your local setup, or use a relative path like `./testdata/data.xlsx`.

## 🛠️ Tech Stack
- Java 17
- Selenium WebDriver 4.x
- Apache POI 5.x (Excel read/write)
- TestNG
- WebDriverManager 6.x

## ⚙️ Setup

```bash
git clone https://github.com/yourusername/selenium-data-driven.git
cd selenium-data-driven
mvn install
```

## 🔑 Prerequisites
- Java 17+
- Maven 3.6+
- Google Chrome installed
- An `.xlsx` test data file (sample provided in `testdata/` folder)
