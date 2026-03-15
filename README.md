# Email Validation Server

A robust, multi-threaded TCP server implemented in Java, designed for high-concurrency email format validation.

## 🚀 Technical Architecture

The server employs a **Thread-Per-Connection** model, utilizing Java's `java.net.ServerSocket` for low-level socket orchestration and `java.lang.Thread` for concurrent request handling.

### Core Components

1.  **`EmailValidationServer`**: The entry point and orchestration layer. It initializes a `ServerSocket` bound to TCP port `9000` and enters an infinite event loop, delegating inbound `Socket` connections to worker threads.
2.  **`ClientHandler`**: A stateless worker implementing `java.lang.Runnable`. It encapsulates the I/O lifecycle for a single client session, ensuring resource isolation and proper socket closure (graceful shutdown).

## 📡 Network Protocol & I/O

The server communicates over a raw TCP socket using a line-oriented protocol.

-   **Transport**: TCP/IP
-   **Port**: 9000 (Default)
-   **Character Encoding**: System Default (handled via `OutputStreamWriter`)
-   **Workflow**:
    1.  Client initiates a TCP handshake.
    2.  Client sends a single-line string terminated by a newline (`\n` or `\r\n`).
    3.  Server processes the input using a compiled Regex pattern.
    4.  Server responds with either `VALID` or `INVALID` followed by a newline.
    5.  Server terminates the connection (stateless).

## 🛡️ Email Validation Logic

The validation is performed using a sophisticated Regular Expression (Regex) to ensure compliance with common email formats while maintaining performance.

**Pattern**: `^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$`

-   **Local-part**: Supports alphanumeric characters, plus, underscore, dot, and hyphen.
-   **Domain**: Supports alphanumeric characters, dots, and hyphens.
-   **TLD**: Enforces a minimum of two characters (e.g., .com, .io).

## 🛠️ Security & Best Practices

-   **Resource management**: Implements `try-with-resources` (AutoCloseable) to prevent socket/stream leakage.
-   **Isolation**: Each client is handled in a separate thread, preventing blocking of the main acceptance loop.
-   **Sensitive Data**: No hardcoded API keys or credentials. The server operates as a pure logic utility.
-   **Git Hygiene**: `.gitignore` configured to exclude `.class` files and IDE metadata, maintaining a clean source-only repository.

## 💻 How to Run

### Compilation
```bash
javac EmailValidationServer.java ClientHandler.java
```

### Execution
```bash
java EmailValidationServer
```

### Testing (using Telnet/Netcat)
```bash
echo "test@example.com" | nc localhost 9000
# Output: VALID
```

---
*Created by Antigravity (Advanced Agentic Coding) for tiroleza.*
