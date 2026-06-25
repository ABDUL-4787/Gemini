# Gemini AI Assistant for Android

An intelligent Android AI Assistant powered by the Gemini API that goes beyond traditional chatbots. The application combines conversational AI with action execution, allowing users to interact naturally while also performing real-world tasks such as opening applications and searching the web.

## ✨ Features

* 🤖 AI-powered conversations using the Gemini API
* 💬 Clean and responsive chat interface
* 🎯 Natural language command understanding
* ▶️ Open YouTube directly from chat
* 🔍 Search YouTube with custom queries
* 🌐 Search Google instantly
* 📱 Launch supported Android applications using text commands
* ⚡ Fast Android Intent-based action execution
* 🧠 Falls back to Gemini chat for general conversations
* 🎨 Modern Material Design UI

## 📱 Supported Commands

### YouTube

* `open youtube`
* `search youtube for AI agents`
* `open youtube and search for machine learning`

### Google

* `google latest AI news`
* `search google for tensorflow roadmap`

### Chat

Any message that is not recognized as an action command is automatically handled by Gemini AI.

Example:

```
Explain transformers in deep learning.
```

## 🏗️ Architecture

```
User Input
      │
      ▼
Command Processor
      │
 ┌────┴────┐
 │         │
Action     Chat
Detected   Request
 │         │
 ▼         ▼
Android   Gemini API
Intent       │
 │           ▼
 ▼      AI Response
Target App
```

## 🛠️ Tech Stack

* Kotlin
* Android Studio
* Gemini API
* Android Intents
* Material Design 3
* MVVM Architecture
* Coroutines
* ViewModel

## 🚀 Future Enhancements

* Voice commands
* Accessibility Service for advanced app automation
* Multi-step AI agents
* WhatsApp and Instagram automation
* File and document interaction
* Calendar and reminder integration
* Agent memory and context awareness
* AI-powered task planning



## ⚙️ Setup

1. Clone the repository.
2. Open the project in Android Studio.
3. Add your Gemini API key.
4. Sync Gradle.
5. Build and run the application.

## 🎯 Motivation

This project explores the evolution of mobile AI assistants by combining conversational AI with practical Android automation. Instead of acting only as a chatbot, the assistant can understand user intent and immediately perform useful actions, creating a more interactive and intelligent mobile experience.

## 📄 License

This project is open-source and available under the MIT License.
