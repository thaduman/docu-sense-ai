# DocuSense AI 🧠📄
**AI-Powered Semantic Document Analyzer & Summarizer**

DocuSense AI is a full-stack application designed to analyze legal and technical documents using Natural Language Processing (NLP). It leverages a microservice-like architecture where a Java Spring Boot orchestrator communicates with a Python-based AI engine to provide deep insights and summaries.

## 🏗️ System Architecture
The project follows a decoupled architecture to separate business logic from heavy AI computations:
- **Core Orchestrator (Java):** Manages document metadata, historical tracking, and persistence using PostgreSQL.
- **AI Engine (Python):** Handles PDF parsing, semantic search (MiniLM), and document summarization (mT5).
- **Communication:** Synchronous RESTful API calls via OpenFeign.

## 🛠️ Tech Stack
| Component | Technologies |
| :--- | :--- |
| **Backend** | Java 17, Spring Boot 3.4.2, Spring Data JPA |
| **AI/NLP** | Python 3.10, FastAPI, Hugging Face Transformers, PyMuPDF |
| **Database** | PostgreSQL |
| **Frontend** | HTML5, Tailwind CSS, JavaScript (Fetch API) |

## 🚀 Key Features
- **Semantic Analysis:** Extracts the most relevant sections of a document based on specific queries.
- **AI Summarization:** Generates concise summaries of complex technical texts.
- **Historical Tracking:** Persists previous analysis results for quick retrieval.
- **Scalable Design:** Designed with an iteration-based roadmap to transition from synchronous to asynchronous processing.

## 📈 Roadmap (Iteration 4 - 8)
We are currently in **Iteration 4**, focusing on efficiency and scalability:
- [ ] **Model Optimization:** Transitioning to quantized models to reduce RAM usage and latency.
- [ ] **Asynchronous Flow:** Implementing a job queue (Celery/RabbitMQ) to prevent API timeouts.
- [ ] **Vector Caching:** Implementing local vector storage to avoid redundant computations.
- [ ] **Performance:** Targeting <5s analysis time for documents up to 20MB.

## 🔧 Setup & Installation
1. **Database:** Create a PostgreSQL database named `docusense_db`.
2. **AI Engine:**
   ```bash
   cd urun-nlp
   pip install -r requirements.txt
   python api.py

Backend:

Bash
cd docu-sense-backend
mvn spring-boot:run
Frontend: Open index.html in your browser (Live Server recommended).

Developed by Muhammet Taha Duman - Senior Computer Engineering Student.


