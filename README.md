# Product Inventory System (Console)

A **console-based inventory management system** written in Java.
Designed for **team collaboration**: backend/database integration is left as placeholders so teammates can implement it later.

---

## Features

* Add new products (ID, name, quantity)
* Remove products by ID
* List all products
* Modular design for easy backend/database integration

---

## Project Structure

```
src/main/java/com/inventory
│   App.java              <- Main entry point (console menu)
│   InventoryManager.java <- Handles inventory logic
│   Product.java          <- Represents an inventory item
│   BackendService.java   <- Placeholder for future backend/database integration
```

---

## Requirements

* Java 17 or higher
* Maven

---

## How to Run

1. Open terminal in project root (folder with `pom.xml`)
2. Compile the project:

```bash
mvn compile
```

3. Run the application:

```bash
mvn exec:java
```

4. The console menu will appear:

```
--- Inventory System ---
1. List Products
2. Add Product
3. Remove Product
0. Exit
Choose an option:
```

---

## Setup Instructions

### **1. Install Java**

1. Download **Java 17 or higher** from [Adoptium](https://adoptium.net/) or [Oracle](https://www.oracle.com/java/technologies/downloads/).
2. Install it on your system.
3. **Add Java to PATH (Windows):**

   * Press `Win + S`, type **Environment Variables**, select **Edit the system environment variables**
   * Click **Environment Variables** → under **System variables**, select `Path` → Edit → Add Java `bin` folder (e.g., `C:\Program Files\Java\jdk-17.0.x\bin`) → OK
4. Verify installation:

```bash
java -version
```

---

### **2. Install Maven**

1. Download Maven from [Apache Maven](https://maven.apache.org/download.cgi)
2. Extract it to a folder (e.g., `C:\Program Files\apache-maven-3.9.x`)
3. **Add Maven to PATH (Windows):**

   * Open **Environment Variables** → System variables → Path → Edit → Add Maven `bin` folder (e.g., `C:\Program Files\apache-maven-3.9.x\bin`) → OK
4. Verify installation:

```bash
mvn -v
```

---

### **3. Clone the repository**

```bash
git clone https://github.com/Arisuzea/ProductInventory ..
```

---

### **4. Compile and Run**

```bash
mvn compile
mvn exec:java
```

* Follow prompts in the console menu to add, list, or remove products.

---

### **5. Optional: Run from VS Code**

1. Open the project in **VS Code**
2. Install **Java Extension Pack** if not already installed
3. Open `App.java` → click **Run** above the `main` method

---

## Notes for Devs

* `BackendService.java` contains placeholder methods:

  * `saveProduct(Product product)`
  * `deleteProduct(String id)`

* InventoryManager uses an **in-memory map**; data resets on exit.

---

## Future Improvements

* Update product quantity
* Search products by ID or name
* Connect to a database for persistent storage

---
