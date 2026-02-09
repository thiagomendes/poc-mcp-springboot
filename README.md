# Spring Boot 4 + MCP Server POC

This Proof of Concept (POC) demonstrates how to build a **Model Context Protocol (MCP)** server using **Spring Boot 4** and **Spring AI**.

It exposes tools to interact with the [Rick and Morty API](https://rickandmortyapi.com/), allowing AI agents to query characters, episodes, and locations using natural language.

## Features

- **Spring Boot 4**: Uses the new Spring Boot 4.
- **Spring AI MCP**: Implements the MCP server using `spring-ai-starter-mcp-server-webmvc`.
- **Streamable HTTP**: Uses Streamable HTTP for MCP communication.
- **Natural Language Tools**: Tools are designed to be used with conversational queries.

## Exposed Tools

The server exposes the following MCP tools:

1.  **`searchCharacters`**:
    - Search for characters by `name`, `status`, `species`, `type`, or `gender`.
2.  **`searchEpisodes`**:
    - Search for episodes by `name` or `episode` code (e.g., "S01E01").
3.  **`searchLocations`**:
    - Search for locations by `name`, `type`, or `dimension`.

## How to Build and Run

### Build
```bash
./gradlew clean build
```

### Run
```bash
./gradlew bootRun
```
The server will start on port **8080**. The MCP endpoint is available at:
`http://localhost:8080/mcp`

## How to Test (Example Prompts)

Connect your MCP client (e.g., Claude Desktop, MCP Inspector) to the server URL above. Try these prompts:

### Characters
- "In **Rick and Morty**, is **Birdperson** still alive?"
- "Find all **Ricks** who have died in the series."
- "Who is **Summer Smith** in the **Rick and Morty** universe?"

### Episodes
- "What happens in the **Rick and Morty** episode '**The Ricklantis Mixup**'?"
- "When did the first episode, '**Pilot**', air?"

### Locations
- "Where is the **Citadel of Ricks** located in **Rick and Morty**?"
- "Tell me about **Earth (C-137)** from the show."

---