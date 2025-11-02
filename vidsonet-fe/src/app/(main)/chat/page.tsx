// ...existing code...
'use client';
import React, { useState, useRef, useEffect } from "react";
import { chatWithAI } from "../../../services/ai-service";
import ReactMarkdown from "react-markdown";
import remarkGfm from "remark-gfm";
import rehypeSanitize from "rehype-sanitize";

export default function ChatPage() {
  const [messages, setMessages] = useState<
    { role: "user" | "assistant"; text: string }[]
  >([{ role: "assistant", text: "Xin chào, bạn muốn hỏi gì?" }]);
  const [input, setInput] = useState("");
  const [loading, setLoading] = useState(false);
  const listRef = useRef<HTMLDivElement | null>(null);

  useEffect(() => {
    listRef.current?.scrollTo({
      top: listRef.current.scrollHeight,
      behavior: "smooth",
    });
  }, [messages]);

  const send = async () => {
    const trimmed = input.trim();
    if (!trimmed) return;
    const userMsg = { role: "user" as const, text: trimmed };
    setMessages((m) => [...m, userMsg]);
    setInput("");
    setLoading(true);
    try {
      const reply = await chatWithAI(trimmed);
      setMessages((m) => [...m, { role: "assistant", text: reply }]);
    } catch (err) {
      setMessages((m) => [
        ...m,
        { role: "assistant", text: "Lỗi: " + String(err) },
      ]);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div style={{ maxWidth: 1000, margin: "24px auto", padding: 16 }}>
      <h2>Funny Chat Bot</h2>

      <div
        ref={listRef}
        style={{
          border: "1px solid #e5e7eb",
          borderRadius: 6,
          padding: 12,
           height: 600,
           minHeight: 480,
          overflowY: "auto",
          background: "#fff",
        }}
      >
        {messages.map((m, i) => (
          <div key={i} style={{ margin: "8px 0" }}>
            <div style={{ fontSize: 12, color: "#6b7280" }}>
              {m.role === "user" ? "Bạn" : "Bot"}
            </div>
            <div
              style={{
                padding: "6px 8px",
                background: m.role === "user" ? "#eef2ff" : "#f3f4f6",
                borderRadius: 6,
              }}
            >
              {m.role === "user" ? (
                // Render user text as plain text
                <div>{m.text}</div>
              ) : (
                // Render assistant text as sanitized Markdown
                <ReactMarkdown
                  remarkPlugins={[remarkGfm]}
                  rehypePlugins={[rehypeSanitize]}
                >
                  {m.text}
                </ReactMarkdown>
              )}
            </div>
          </div>
        ))}
      </div>

      <div style={{ display: "flex", gap: 8, marginTop: 12 }}>
        <input
          value={input}
          onChange={(e) => setInput(e.target.value)}
          onKeyDown={(e) => e.key === "Enter" && !loading && send()}
          placeholder="Tying message..."
          style={{ flex: 1, padding: 8 }}
          disabled={loading}
        />
        <button onClick={send}
          disabled={loading}
          style={{ padding: "8px 12px" }}
        >
          {loading ? "Sending..." : "Send"}
        </button>
      </div>
    </div>
  );
}
// ...existing code...