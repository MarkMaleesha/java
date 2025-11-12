# Lottery Results Application - Setup Guide

## Project Structure

\`\`\`
lottery-app/
├── src/
│   ├── main/
│   │   ├── java/com/lottery/
│   │   │   ├── LotteryApplication.java
│   │   │   ├── controller/
│   │   │   │   └── LotteryController.java
│   │   │   ├── entity/
│   │   │   │   └── LotteryResult.java
│   │   │   ├── repository/
│   │   │   │   └── LotteryResultRepository.java
│   │   │   └── service/
│   │   │       └── LotteryScraperService.java
│   │   └── resources/
│   │       └── application.properties
├── pom.xml
└── schema.sql
\`\`\`

## Prerequisites

1. **Java 17 or higher**
   \`\`\`bash
   java -version
   \`\`\`

2. **Maven 3.6+**
   \`\`\`bash
   mvn -version
   \`\`\`

3. **MySQL 8.0+** (Already provided)
   - Host: 13.234.242.165
   - Username: iDevice
   - Password: iDevice_123456
   - Database: a1

## Setup Instructions

### Step 1: Create Spring Boot Project

Using IntelliJ IDEA:
1. File → New → Project
2. Select "Spring Boot" → "Spring Boot Project"
3. Name: `lottery-app`
4. Group: `com.lottery`
5. Use Java 17
6. Add dependencies: Web, Data JPA, MySQL Driver

### Step 2: Add Dependencies

Copy the `pom.xml` content into your project's pom.xml

### Step 3: Create Database Schema

Run the `schema.sql` in MySQL:
\`\`\`sql
mysql -h 13.234.242.165 -u iDevice -p a1 < schema.sql
\`\`\`

### Step 4: Configure Application

Update `application.properties` with the provided credentials

### Step 5: Create Package Structure

\`\`\`
src/main/java/com/lottery/
├── LotteryApplication.java
├── controller/
│   └── LotteryController.java
├── entity/
│   └── LotteryResult.java
├── repository/
│   └── LotteryResultRepository.java
└── service/
    └── LotteryScraperService.java
\`\`\`

### Step 6: Copy Java Classes

Copy all Java files into their respective packages

### Step 7: Update Scraper URLs

In `LotteryScraperService.java`, update the actual lottery website URLs:
\`\`\`java
private static final String JAYODA_URL = "https://actual-jayoda-site.com";
private static final String JOVISETHA_URL = "https://actual-jovisetha-site.com";
\`\`\`

Then inspect the HTML structure and adjust CSS selectors in the scraping methods accordingly.

### Step 8: Run the Application

\`\`\`bash
mvn spring-boot:run
\`\`\`

Application will start on: `http://localhost:8080`

## API Endpoints

### 1. Health Check
\`\`\`
GET http://localhost:8080/api/lottery/health
\`\`\`

### 2. Scrape All Results
\`\`\`
POST http://localhost:8080/api/lottery/scrape
\`\`\`

### 3. Scrape Specific Lottery
\`\`\`
POST http://localhost:8080/api/lottery/scrape/jayoda
POST http://localhost:8080/api/lottery/scrape/jovisetha
\`\`\`

### 4. Get Results by Lottery
\`\`\`
GET http://localhost:8080/api/lottery/results/jayoda
GET http://localhost:8080/api/lottery/results/jovisetha
\`\`\`

### 5. Get All Results
\`\`\`
GET http://localhost:8080/api/lottery/results
\`\`\`

## Testing with cURL

\`\`\`bash
# Test health
curl http://localhost:8080/api/lottery/health

# Trigger scraping
curl -X POST http://localhost:8080/api/lottery/scrape

# Get results
curl http://localhost:8080/api/lottery/results/jayoda
\`\`\`

## Connecting Frontend to Backend

Update `components/lottery-dashboard.tsx`:
\`\`\`typescript
const API_BASE = 'http://localhost:8080/api/lottery';

const handleRefresh = async () => {
  setIsLoading(true);
  try {
    await fetch(`${API_BASE}/scrape`, { method: 'POST' });
    // Refetch results
  } catch (error) {
    console.error('Error:', error);
  } finally {
    setIsLoading(false);
  }
};
\`\`\`

## Troubleshooting

1. **Database Connection Error**
   - Verify MySQL is running
   - Check credentials in application.properties
   - Ensure database `a1` exists

2. **Scraping Not Working**
   - Verify actual website URLs
   - Inspect HTML using browser dev tools
   - Update CSS selectors in LotteryScraperService

3. **CORS Issues**
   - @CrossOrigin annotation is already added to LotteryController
   - If issues persist, add to application.properties:
     \`\`\`
     server.servlet.context-path=/api
     \`\`\`

## Assignment Submission

When submitting:
1. Screenshot showing console output of scraping
2. Screenshot showing MySQL table with data
3. Complete source code
4. This entire `java-backend` folder

All in a zip file to: synapsemvas@gmail.com
