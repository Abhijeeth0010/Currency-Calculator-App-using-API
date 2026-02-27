# 💱 Currency Calculator App Using API

A simple **Spring Boot** web application that lets users convert currencies from one to another using live exchange rates.  
This mini project was built to understand how to use external APIs in a Java web app and how to map between different pages/views.

---

## 🛠️ Features

- 💡 Convert between different world currencies  
- 📡 Uses a public exchange rate API to fetch real-time rates  
- 🧠 Built to learn **API integration** and **Spring MVC**  
- 🗂️ Clean page flow with one main input and result display  
- 🚀 Easy to extend & customize

---

## 📦 Technologies Used

- **Java** (backend logic)  
- **Spring Boot** (web framework)  
- **HTML** (frontend interface)  
- Exchange rate API for real-time currency conversion

---

## 🪄 How It Works

1. The user selects a **base currency** and a **target currency**  
2. Enters an amount to convert  
3. The app calls a currency exchange API with selected currencies  
4. Gets the latest exchange rate  
5. Displays the converted amount on the page

This pattern demonstrates how to call an HTTP API endpoint from a Java service, parse the JSON response, and render the result back to the UI.

---

## 🧪 Usage & Setup

### 📌 Requirements
- Java 11 or higher
- Maven

### 🚀 Run Locally

```bash
# 1. Clone the repo
git clone https://github.com/Abhijeeth0010/Currency-Calculator-App-using-API.git

# 2. Go to project root
cd Currency-Calculator-App-using-API

# 3. Build & run
mvn spring-boot:run
