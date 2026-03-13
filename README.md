# Skill 3 – Working with HQL: Sorting, Pagination & Aggregates

## Prerequisites
- Java 17+
- Maven 3.8+
- MySQL running locally
- Git installed

---

## Project Structure

```
skill3/
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/
        │   └── com/skill3/
        │       ├── entity/
        │       │   └── Product.java          ← JPA entity (Task 1)
        │       ├── util/
        │       │   └── HibernateUtil.java    ← SessionFactory helper
        │       ├── dao/
        │       │   └── ProductDAO.java       ← All HQL queries (Tasks 3–9)
        │       └── main/
        │           └── Main.java             ← Runs all tasks
        └── resources/
            └── hibernate.cfg.xml            ← DB config
```

---

## Setup

1. **Create MySQL database:**
   ```sql
   CREATE DATABASE skill3_db;
   ```

2. **Update credentials** in `src/main/resources/hibernate.cfg.xml`:
   ```xml
   <property name="hibernate.connection.username">root</property>
   <property name="hibernate.connection.password">your_password</property>
   ```

3. **Run the project:**
   ```bash
   mvn compile exec:java -Dexec.mainClass="com.skill3.main.Main"
   ```

---

## Tasks Covered

| Task | Description | Class/Method |
|------|-------------|--------------|
| 1    | Use Product entity from Skill 2 | `Product.java` |
| 2    | Add 5–8 additional product records | `Main.java` – addProduct() calls |
| 3a   | Sort by price ASC | `getProductsSortedByPriceAsc()` |
| 3b   | Sort by price DESC | `getProductsSortedByPriceDesc()` |
| 4    | Sort by quantity DESC | `getProductsSortedByQuantityDesc()` |
| 5a   | Pagination – first 3 | `getFirstThreeProducts()` |
| 5b   | Pagination – next 3 | `getNextThreeProducts()` |
| 6a   | COUNT total products | `countAllProducts()` |
| 6b   | COUNT where quantity > 0 | `countProductsWithQuantityGreaterThanZero()` |
| 6c   | COUNT grouped by description | `countProductsGroupedByDescription()` |
| 6d   | MIN and MAX price | `getMinMaxPrice()` |
| 7    | GROUP BY description | `groupProductsByDescription()` |
| 8    | WHERE price BETWEEN range | `getProductsByPriceRange()` |
| 9a   | LIKE – starts with | `getProductsNameStartingWith()` |
| 9b   | LIKE – ends with | `getProductsNameEndingWith()` |
| 9c   | LIKE – contains substring | `getProductsNameContaining()` |
| 9d   | LIKE – exact character length | `getProductsNameWithExactLength()` |
| 10   | Push to GitHub | See below |

---

## Task 10: Push to GitHub

```bash
# Step 1: Initialize git (inside project folder)
git init

# Step 2: Add all files
git add .

# Step 3: Commit
git commit -m "Skill 3 – HQL Sorting, Pagination & Aggregates"

# Step 4: Create repo on GitHub, then link it
git remote add origin https://github.com/YOUR_USERNAME/hibernate-skill3.git

# Step 5: Push
git branch -M main
git push -u origin main
```
