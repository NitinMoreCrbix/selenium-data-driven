# Test Data

Place your `.xlsx` Excel files here.

**Sample format for `data.xlsx`:**

| Username   | Password |
|------------|----------|
| testuser1  | pass123  |
| testuser2  | pass456  |

Update the file paths in the Java source files to use:
```java
new FileInputStream("./testdata/data.xlsx")
```
