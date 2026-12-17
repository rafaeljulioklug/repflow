# Repflow

[🇧🇷 Português](README.md) · 🇺🇸 English

> A web system for sales representative agencies: orders, commissions, returns, finance, visit routes and reports.

---

## 📌 About

Sales representatives usually work with several tools at once: an ordering system, spreadsheets to check commissions, notes to track returns and visit plans. **Repflow** brings all of this into a single web system that works on desktop and mobile.

The project started to serve a sales representative agency and replace the ordering system it uses today. It is designed to serve **multiple agencies** (multi-tenant) from the start.

It is also a learning project. It follows the practices of a professional team: documented architecture, tickets, branches, pull requests, tests and continuous integration.

## 🧩 Planned modules

| Module | What it does |
| --- | --- |
| **Registry** | Represented manufacturers, customers, products and price lists |
| **Orders** | Order creation, line items, discounts and status tracking |
| **Commissions** | Expected commission per order, import of the manufacturer's statement and reconciliation |
| **Returns** | Recording and tracking product exchanges and returns |
| **Finance** | Accounts payable and receivable, cash flow and income statement |
| **Routes** | Planning customer visits |
| **Reports** | Sales, commissions and performance by customer, manufacturer and period |

## 🛠️ Tech stack

| Layer | Technology |
| --- | --- |
| Frontend | React · Vite · Ant Design 6 |
| Backend | Java · Spring Boot · Spring Data JPA · Bean Validation |
| Database | PostgreSQL · Flyway (migrations) |
| Infrastructure | Docker · Docker Compose |
| CI | GitHub Actions |

## 🗺️ Roadmap

### Version 0: foundation

**Documentation and definitions**
- [ ] README
- [ ] Domain glossary
- [ ] Business rules
- [ ] Functional and non-functional requirements
- [ ] Personas
- [ ] Use cases
- [ ] Database model

**Project and environment**
- [ ] Branching strategy and commit conventions
- [ ] Docker Compose with PostgreSQL
- [ ] Initial Spring Boot backend
- [ ] Initial React + Ant Design frontend
- [ ] Frontend talking to the backend
- [ ] CI with GitHub Actions (backend and frontend build on every PR)

### Version 1: first complete flow
- [ ] Manufacturers, customers and products registry
- [ ] End-to-end orders
- [ ] Commission calculation and reconciliation

### Future
- Login, users and multi-tenancy
- Returns, finance, routes and reports
- Product recommendations per customer (Python service)
- Mobile app and offline support

## 📁 Repository structure

```
repflow/
├── backend/          # Java + Spring Boot API
├── frontend/         # React + Ant Design app
├── docs/             # Glossary, business rules, requirements, use cases, database model
├── .github/
│   └── workflows/    # CI pipelines
└── docker-compose.yml
```

> This is the target structure for version 0 and is being built step by step.

## 🚀 Running locally

> 🚧 Work in progress. The commands below will work once version 0 is done.

**Requirements:** Docker, Java 21+, Node.js 20+

```bash
# 1. Clone the repository
git clone https://github.com/rafaeljulioklug/repflow.git
cd repflow

# 2. Start the database
docker compose up -d

# 3. Run the backend (http://localhost:8080)
cd backend
./mvnw spring-boot:run

# 4. Run the frontend (http://localhost:5173), in another terminal
cd frontend
npm install
npm run dev
```

## 🌿 Workflow

- `main`: stable version.
- `develop`: integration of work ready for the next version.
- `feature/<ticket>-<description>`: one branch per task, e.g. `feature/RF-04-initial-backend`.

Each task becomes a pull request to `develop`, merged only when CI passes.

**Commits** follow [Conventional Commits](https://www.conventionalcommits.org/):

```
feat: add manufacturer registry
fix: correct order total calculation
docs: add domain glossary
```

## 📚 Documentation

> Project documentation is written in Portuguese.

| Document | Content |
| --- | --- |
| [`docs/glossario.md`](docs/glossario.md) | Sales representation domain terms |
| [`docs/regras-de-negocio.md`](docs/regras-de-negocio.md) | Rules for orders, commissions and returns |
| [`docs/requisitos.md`](docs/requisitos.md) | Functional and non-functional requirements |
| [`docs/personas.md`](docs/personas.md) | Who uses the system and why |
| [`docs/casos-de-uso.md`](docs/casos-de-uso.md) | Main use cases |
| [`docs/banco-de-dados.md`](docs/banco-de-dados.md) | Data model |

## 👥 Authors

- **Rafael Julio Klug** — [@rafaeljulioklug](https://github.com/rafaeljulioklug)
