# vidsonet-backend
# AI RAG Chatbot Integration

This project connects a YouTube Clone app with an AI chatbot powered by OpenAI and Pinecone.

Architecture:
- Frontend (Next.js): Chatbot UI component (ChatbotWidget)
- Backend (Spring Boot): REST API `/api/chat`
- Pinecone: stores embeddings of video descriptions
- OpenAI: generates context-aware responses based on Pinecone results

Goal:
When a user types a question in the chat, the backend retrieves related video descriptions from Pinecone and sends them to OpenAI to generate a natural-language answer. The frontend displays the conversation in real time.
