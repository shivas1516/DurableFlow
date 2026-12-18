# DurableFlow

**Sequential Workflow & AI Agent Orchestration**

DurableFlow is a learning project focused on building a reliable and scalable system for sequential workflows and AI agent orchestration with fault-tolerant mechanisms.

## High-Level Design

![DurableFlow High-Level Design](https://raw.githubusercontent.com/shivas1516/DurableFlow/main/durableflow-hld.svg)

[View HLD](https://github.com/shivas1516/DurableFlow/blob/main/durableflow-hld.svg)

## Running the Project

The project uses Docker Compose to manage its containerized infrastructure.

**Prerequisites:** Docker Desktop and a configured `.env` file.

Clone the repository and start the services:

```bash
git clone https://github.com/shivas1516/DurableFlow.git
cd DurableFlow
docker compose up -d
```

## Learning & Technology Checklist

<table>
<tr>
<th align="left" width="50%">Topics Learned</th>
<th align="left" width="50%">Tech Stack Used</th>
</tr>
<tr>
<td valign="top">

- [ ] Sequential workflow execution
- [ ] Agent orchestration
- [ ] LLM gateway
- [ ] JWT authentication
- [ ] Refresh tokens
- [ ] Session management
- [ ] Role-based access control (RBAC)
- [ ] Concurrency
- [ ] Thread pooling
- [ ] Connection pooling
- [ ] Distributed leasing mechanism
- [ ] Heartbeat mechanism
- [ ] Fencing tokens
- [ ] Checkpointing and execution recovery
- [ ] Pause and resume
- [ ] Response caching
- [ ] Rate limiting
- [ ] Fault tolerance and retries

</td>
<td valign="top">

- [ ] Java
- [ ] Spring Boot
- [ ] Spring MVC
- [ ] Spring Security
- [ ] Spring Data JPA
- [ ] Apache Kafka
- [ ] PostgreSQL
- [ ] Redis
- [ ] Python
- [ ] FastAPI
- [ ] Ollama
- [ ] Model Context Protocol (MCP)
- [ ] Docker
- [ ] Docker Compose
- [ ] JUnit 5
- [ ] Mockito
- [ ] Pytest

</td>
</tr>
</table>


### 3. Issues & Feedback

```markdown

Found a bug, something not working, or have an improvement in mind?

Feel free to [open an issue](https://github.com/shivas1516/DurableFlow/issues).

Works on my machine — if it doesn't work on yours, let's figure out why! 😄
```
