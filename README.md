# InfynixTech AI Chatbot

A high-performance, modern, and production-ready **Artificial Intelligence Chatbot** built using Java (Spring Boot) and standard web technologies. This project is structured as an internship assignment demonstrating industry-grade coding standards, clean architectures, and strict adherence to Object-Oriented Programming (OOP) and Concurrent programming patterns.

---

## 🚀 Key Features

*   **Custom NLP & Intent Engine:** An intelligent rule-based text processor employing compiled regular expressions (regex), substring extraction, and semantic analysis to categorize conversational intentions.
*   **Fuzzy FAQ Matching:** Uses **Jaccard Token Similarity** and **Levenshtein Distance** calculations to map user questions to a predefined set of 15 FAQs even when queries contain typos or grammatical differences.
*   **Java Multithreading & Asynchronous Flow:** Requests are dispatched to a configured `ThreadPoolTaskExecutor` (backed by Java's `ExecutorService`) using Spring's `@Async` framework. This ensures web request threads remain unblocked, simulating cognitive AI processing delay while maintaining full interface responsiveness.
*   **Premium Glassmorphic Web GUI:** Built using CSS variables, dark layouts, blur backing, glowing status indicators, interactive reply chips, and responsive scaling.
*   **API-Driven Design:** Decouples the frontend interface from the backend engine using RESTful endpoints.

---

## 🛠️ Technology Stack

*   **Backend:** Java 17+, Spring Boot 3.2.5 (Spring Web, Spring DevTools)
*   **Build Tool:** Apache Maven 3.6+
*   **JSON Serialization:** Jackson Databind
*   **Frontend:** HTML5, Vanilla CSS3 (Glassmorphism & Flexbox), Vanilla JavaScript (ES6 Fetch APIs)

---

## 🏗️ Directory Layout

```
InfynixTech_AIChatbot/
│
├── pom.xml                                 # Maven project configurations & dependencies
├── README.md                               # Project documentation
│
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── infynixtech/
        │           └── aichatbot/
        │               ├── AiChatbotApplication.java          # Spring Boot main class
        │               ├── config/
        │               │   └── AsyncConfig.java              # Multithreading executor configurations
        │               ├── controller/
        │               │   └── ChatController.java           # API REST Endpoints
        │               ├── model/
        │               │   ├── ChatMessage.java              # Encapsulated request payload
        │               │   ├── ChatResponse.java             # Encapsulated response payload
        │               │   └── FaqItem.java                  # Encapsulated FAQ record
        │               ├── service/
        │               │   ├── ChatbotService.java           # Asynchronous query orchestrator
        │               │   ├── FaqService.java               # JSON FAQ parser & search algorithm
        │               │   └── nlp/
        │               │       ├── NlpEngine.java            # Regex Intent classifier
        │               │       ├── Intent.java               # Intent categories enum
        │               │       └── intent/
        │               │           ├── IntentProcessor.java  # Interface for polymorphic handlers
        │               │           ├── GreetingProcessor.java# Welcomes users
        │               │           ├── FaqProcessor.java     # Connects chatbot requests to FAQs
        │               │           ├── HelpProcessor.java    # Provides instruction manual menu
        │               │           └── FallbackProcessor.java# Generates smart fallback answers
        │               └── util/
        │                   └── TextSimilarity.java           # Levenshtein/Jaccard scoring utilities
        │
        └── resources/
            ├── application.properties              # Server port and logging properties
            ├── faqs.json                           # Preloaded training database (15 FAQs)
            └── static/
                ├── index.html                      # Layout for the Web GUI dashboard
                ├── css/
                │   └── style.css                   # Premium CSS design styles
                └── js/
                    └── app.js                      # AJAX client handler & DOM coordinator
```

---

## 🧱 Software Design & OOP Implementation

This project implements core Object-Oriented and Concurrent principles:

1.  **Encapsulation:**
    *   Data models like [ChatMessage](file:///d:/PROJECTS/aritficial_intelligence_chatbot/InfynixTech_AIChatbot/src/main/java/com/infynixtech/aichatbot/model/ChatMessage.java), [ChatResponse](file:///d:/PROJECTS/aritficial_intelligence_chatbot/InfynixTech_AIChatbot/src/main/java/com/infynixtech/aichatbot/model/ChatResponse.java), and [FaqItem](file:///d:/PROJECTS/aritficial_intelligence_chatbot/InfynixTech_AIChatbot/src/main/java/com/infynixtech/aichatbot/model/FaqItem.java) restrict direct field access. Fields are kept `private` and manipulated strictly through constructor overrides, getters, and setters.
2.  **Inheritance:**
    *   The intent processors like [GreetingProcessor](file:///d:/PROJECTS/aritficial_intelligence_chatbot/InfynixTech_AIChatbot/src/main/java/com/infynixtech/aichatbot/service/nlp/intent/GreetingProcessor.java), [FaqProcessor](file:///d:/PROJECTS/aritficial_intelligence_chatbot/InfynixTech_AIChatbot/src/main/java/com/infynixtech/aichatbot/service/nlp/intent/FaqProcessor.java), [HelpProcessor](file:///d:/PROJECTS/aritficial_intelligence_chatbot/InfynixTech_AIChatbot/src/main/java/com/infynixtech/aichatbot/service/nlp/intent/HelpProcessor.java), and [FallbackProcessor](file:///d:/PROJECTS/aritficial_intelligence_chatbot/InfynixTech_AIChatbot/src/main/java/com/infynixtech/aichatbot/service/nlp/intent/FallbackProcessor.java) implement the shared [IntentProcessor](file:///d:/PROJECTS/aritficial_intelligence_chatbot/InfynixTech_AIChatbot/src/main/java/com/infynixtech/aichatbot/service/nlp/intent/IntentProcessor.java) interface, inheriting its contract.
3.  **Polymorphism:**
    *   The `ChatbotService` holds a collection of `IntentProcessor` objects. At runtime, the application maps incoming user intents to the appropriate processor implementation using the `IntentProcessor` interface type.
    *   This implements the **Strategy Pattern**, allowing new intents and matching behaviors to be added without modifying the core orchestrator service class (complying with the Open/Closed Principle).
4.  **Concurrency & Multithreading:**
    *   [AsyncConfig](file:///d:/PROJECTS/aritficial_intelligence_chatbot/InfynixTech_AIChatbot/src/main/java/com/infynixtech/aichatbot/config/AsyncConfig.java) defines a thread pool managed by Spring.
    *   The `getResponseAsync` method in [ChatbotService](file:///d:/PROJECTS/aritficial_intelligence_chatbot/InfynixTech_AIChatbot/src/main/java/com/infynixtech/aichatbot/service/ChatbotService.java) is annotated with `@Async("chatbotTaskExecutor")` and returns a `CompletableFuture<ChatResponse>`. 
    *   The main web controller [ChatController](file:///d:/PROJECTS/aritficial_intelligence_chatbot/InfynixTech_AIChatbot/src/main/java/com/infynixtech/aichatbot/controller/ChatController.java) leverages this non-blocking future model. As a result, operations run entirely on a worker thread pool (`ChatBot-Thread-*`), keeping the main thread free.

---

## ⚡ Setup & Execution

### Prerequisites
Make sure you have the following tools installed:
*   Java Development Kit (JDK) 17 or higher
*   Apache Maven 3.x
*   A modern web browser (Chrome, Edge, Safari, Firefox)

### Steps to Run
1.  **Clone / Download the project** and open your terminal inside the root directory `InfynixTech_AIChatbot` (containing `pom.xml`).
2.  **Build the Project:**
    Execute the following command to download dependencies and compile the code:
    ```bash
    mvn clean compile
    ```
3.  **Start the Application:**
    Launch the Spring Boot embedded Tomcat server:
    ```bash
    mvn spring-boot:run
    ```
4.  **Access the User Interface:**
    Open your web browser and navigate to:
    ```
    http://localhost:8080
    ```

---

## 📡 REST API Specifications

### 1. Chat Processing Endpoint
*   **URL:** `/api/chat`
*   **Method:** `POST`
*   **Request Headers:** `Content-Type: application/json`
*   **Request Body Example:**
    ```json
    {
      "message": "What is the office location?",
      "sender": "User"
    }
    ```
*   **Response Body Example:**
    ```json
    {
      "message": "InfynixTech is headquartered in Tech City Center, Suite 500, Seattle, WA...",
      "sender": "InfynixBot",
      "intent": "FAQ",
      "confidence": 0.85,
      "responseTimeMs": 1024,
      "timestamp": 1782025200000
    }
    ```

### 2. FAQ Retrieve Endpoint
*   **URL:** `/api/faqs`
*   **Method:** `GET`
*   **Response Body Example:** Returns the entire array of 15 FAQs with metadata, which the frontend uses to build the suggesstion chips.
