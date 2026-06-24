/* ==========================================================================
   InfynixTech AI Chatbot Frontend Controller (app.js)
   Handles UI events, AJAX fetching, dynamic DOM construction, and typing delays
   ========================================================================== */

document.addEventListener("DOMContentLoaded", () => {
    const chatForm = document.getElementById("chat-form");
    const userInput = document.getElementById("user-input");
    const chatHistory = document.getElementById("chat-history");
    const typingIndicator = document.getElementById("typing-indicator");
    const clearChatBtn = document.getElementById("clear-chat");
    const suggestedChipsContainer = document.getElementById("suggested-chips");
    const sendBtn = document.getElementById("send-btn");
    const themeToggleBtn = document.getElementById("theme-toggle");
    const sunIcon = document.getElementById("sun-icon");
    const moonIcon = document.getElementById("moon-icon");

    // Host configurations - handles blank URL bases locally
    const API_BASE = window.location.origin;

    // Initialize theme preference from localStorage
    const savedTheme = localStorage.getItem("theme") || "dark";
    if (savedTheme === "light") {
        document.body.classList.add("light-mode");
        sunIcon.classList.add("hidden");
        moonIcon.classList.remove("hidden");
    }

    // Event listener: Theme Toggle
    themeToggleBtn.addEventListener("click", () => {
        const isLight = document.body.classList.toggle("light-mode");
        if (isLight) {
            sunIcon.classList.add("hidden");
            moonIcon.classList.remove("hidden");
            localStorage.setItem("theme", "light");
        } else {
            sunIcon.classList.remove("hidden");
            moonIcon.classList.add("hidden");
            localStorage.setItem("theme", "dark");
        }
    });

    // Load suggested FAQs from backend on load
    loadSuggestedFaqs();

    // Event listener: Form Submit (Send Message)
    chatForm.addEventListener("submit", (e) => {
        e.preventDefault();
        const text = userInput.value.trim();
        if (!text) return;

        sendMessage(text);
    });

    // Event listener: Clear Chat History
    clearChatBtn.addEventListener("click", () => {
        // Keep only the first welcome message
        const welcomeMessage = chatHistory.firstElementChild;
        chatHistory.innerHTML = "";
        if (welcomeMessage) {
            chatHistory.appendChild(welcomeMessage);
        }
    });

    /**
     * Fetches the complete list of FAQs from the Spring Boot backend
     * and populates the sidebar with suggestion chips.
     */
    async function loadSuggestedFaqs() {
        try {
            const response = await fetch(`${API_BASE}/api/faqs`);
            if (!response.ok) throw new Error("Failed to load FAQs");
            
            const faqs = await response.json();
            
            // Clear skeleton loaders
            suggestedChipsContainer.innerHTML = "";
            
            if (faqs.length === 0) {
                suggestedChipsContainer.innerHTML = `<p class="no-data">No suggested FAQs found.</p>`;
                return;
            }

            // Shuffle and slice to show 5 random suggestions at a time
            const shuffledFaqs = faqs.sort(() => 0.5 - Math.random()).slice(0, 6);
            
            shuffledFaqs.forEach(faq => {
                const chip = document.createElement("button");
                chip.className = "faq-chip";
                chip.textContent = faq.question;
                chip.title = faq.question;
                
                chip.addEventListener("click", () => {
                    sendMessage(faq.question);
                });
                
                suggestedChipsContainer.appendChild(chip);
            });
        } catch (error) {
            console.error("Error fetching FAQs:", error);
            suggestedChipsContainer.innerHTML = `<p class="no-data">Failed to load suggestions.</p>`;
        }
    }

    /**
     * Appends a message to the chat history container.
     */
    function appendMessage(text, sender, meta = null) {
        const messageDiv = document.createElement("div");
        messageDiv.className = `message ${sender === "User" ? "user-message" : "bot-message"} fade-in`;

        const bubbleDiv = document.createElement("div");
        bubbleDiv.className = "message-bubble";

        // Handle HTML formatting inside bot messages (for line breaks/bold text)
        if (sender === "User") {
            const textNode = document.createElement("p");
            textNode.textContent = text;
            bubbleDiv.appendChild(textNode);
        } else {
            const contentPara = document.createElement("p");
            contentPara.innerHTML = text; // Safe rendering of our pre-built HTML from backend
            bubbleDiv.appendChild(contentPara);
        }

        // Setup Metadata details
        const metaSpan = document.createElement("span");
        metaSpan.className = "message-meta";
        
        const timeString = new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' });
        
        if (sender === "User") {
            metaSpan.textContent = `You • ${timeString}`;
        } else if (meta) {
            const confPct = Math.round(meta.confidence * 100);
            metaSpan.textContent = `Bot • ${timeString} | Response: ${meta.responseTimeMs}ms | Intent: ${meta.intent} (${confPct}%)`;
        } else {
            metaSpan.textContent = `Bot • ${timeString}`;
        }
        
        bubbleDiv.appendChild(metaSpan);
        messageDiv.appendChild(bubbleDiv);
        chatHistory.appendChild(messageDiv);
        
        // Auto scroll to bottom
        scrollToBottom();
    }

    /**
     * Controls the sending sequence, backend fetch, and state changes.
     */
    async function sendMessage(text) {
        // 1. Add user bubble to GUI
        appendMessage(text, "User");
        
        // 2. Reset input field
        userInput.value = "";
        userInput.focus();

        // 3. Show typing animation
        showTyping(true);
        setControlsEnabled(false);

        // 4. Send request to Java API
        try {
            const payload = {
                message: text,
                sender: "User"
            };

            const response = await fetch(`${API_BASE}/api/chat`, {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(payload)
            });

            if (!response.ok) throw new Error("Server error response");

            const data = await response.json();

            // 5. Render bot response with details
            showTyping(false);
            appendMessage(data.message, "Bot", {
                intent: data.intent,
                confidence: data.confidence,
                responseTimeMs: data.responseTimeMs
            });

        } catch (error) {
            console.error("AJAX Error sending message:", error);
            showTyping(false);
            appendMessage("Oops, I encountered a communication error with the server. Please check your backend connection.", "Bot");
        } finally {
            setControlsEnabled(true);
        }
    }

    function showTyping(show) {
        if (show) {
            typingIndicator.classList.remove("hidden");
            scrollToBottom();
        } else {
            typingIndicator.classList.add("hidden");
        }
    }

    function setControlsEnabled(enabled) {
        if (enabled) {
            userInput.disabled = false;
            sendBtn.disabled = false;
            userInput.focus();
        } else {
            userInput.disabled = true;
            sendBtn.disabled = true;
        }
    }

    function scrollToBottom() {
        chatHistory.scrollTop = chatHistory.scrollHeight;
    }
});
