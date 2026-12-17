# Repflow

🇧🇷 Português · [🇺🇸 English](README.en.md)

> Sistema web para gestão de representação comercial: pedidos, comissões, trocas, financeiro, roteiros e relatórios.

---

## 📌 Sobre o projeto

Representantes comerciais costumam trabalhar com várias ferramentas ao mesmo tempo: um sistema de pedidos, planilhas para conferir comissões, anotações para trocas e roteiros de visita. O **Repflow** junta tudo isso num sistema web único, que funciona no computador e no celular.

O projeto nasceu para atender um escritório de representação e substituir o sistema de pedidos que ele usa hoje. A ideia é que ele sirva para **vários escritórios** (multiescritório) desde o início.

Este também é um projeto de estudo. Ele segue práticas de um time profissional: arquitetura documentada, tickets, branches, pull requests, testes e integração contínua.

## 🧩 Módulos planejados

| Módulo | O que faz |
| --- | --- |
| **Cadastros** | Representadas (fábricas), clientes, produtos e tabelas de preço |
| **Pedidos** | Criação de pedidos, itens, descontos e acompanhamento de status |
| **Comissões** | Comissão prevista por pedido, importação do relatório da fábrica e conciliação |
| **Trocas** | Registro e acompanhamento de trocas e devoluções |
| **Financeiro** | Contas a pagar e a receber, fluxo de caixa e DRE |
| **Roteiros** | Planejamento de visitas aos clientes |
| **Relatórios** | Vendas, comissões e desempenho por cliente, representada e período |

## 🛠️ Tecnologias

| Camada | Tecnologia |
| --- | --- |
| Frontend | React · Vite · Ant Design 6 |
| Backend | Java · Spring Boot · Spring Data JPA · Bean Validation |
| Banco de dados | PostgreSQL · Flyway (migrations) |
| Infraestrutura | Docker · Docker Compose |
| CI | GitHub Actions |

## 🗺️ Roadmap

### Versão 0: fundação

**Documentação e definições**
- [ ] README
- [ ] Glossário do domínio
- [ ] Regras de negócio
- [ ] Requisitos funcionais e não funcionais
- [ ] Personas
- [ ] Casos de uso
- [ ] Modelo do banco de dados

**Projeto e ambiente**
- [ ] Fluxo de branches e padrão de commits
- [ ] Docker Compose com PostgreSQL
- [ ] Backend Spring Boot inicial
- [ ] Frontend React com Ant Design inicial
- [ ] Frontend se comunicando com o backend
- [ ] CI com GitHub Actions (build do backend e do frontend a cada PR)

### Versão 1: primeiro fluxo completo
- [ ] Cadastro de representadas, clientes e produtos
- [ ] Pedidos de ponta a ponta
- [ ] Cálculo e conciliação de comissões

### Futuro
- Login, usuários e multiescritório
- Trocas, financeiro, roteiros e relatórios
- Recomendação de produtos por cliente (serviço em Python)
- Aplicativo móvel e uso offline

## 📁 Estrutura do repositório

```
repflow/
├── backend/          # API em Java + Spring Boot
├── frontend/         # Aplicação React + Ant Design
├── docs/             # Glossário, regras de negócio, requisitos, casos de uso, modelo do banco
├── .github/
│   └── workflows/    # Pipelines de CI
└── docker-compose.yml
```

> A estrutura acima é o alvo da versão 0 e vai sendo criada aos poucos.

## 🚀 Como rodar localmente

> 🚧 Em construção. Os comandos abaixo passam a funcionar ao final da versão 0.

**Pré-requisitos:** Docker, Java 21+, Node.js 20+

```bash
# 1. Clonar o repositório
git clone https://github.com/rafaeljulioklug/repflow.git
cd repflow

# 2. Subir o banco de dados
docker compose up -d

# 3. Rodar o backend (http://localhost:8080)
cd backend
./mvnw spring-boot:run

# 4. Rodar o frontend (http://localhost:5173), em outro terminal
cd frontend
npm install
npm run dev
```

## 🌿 Fluxo de trabalho

- `main`: versão estável.
- `develop`: integração do que está pronto para a próxima versão.
- `feature/<ticket>-<descricao>`: uma branch por tarefa, ex.: `feature/RF-04-backend-inicial`.

Cada tarefa vira um pull request para `develop`, que só entra com o CI passando.

**Commits** seguem o [Conventional Commits](https://www.conventionalcommits.org/pt-br/):

```
feat: cria cadastro de representadas
fix: corrige cálculo do total do pedido
docs: adiciona glossário do domínio
```

## 📚 Documentação

| Documento | Conteúdo |
| --- | --- |
| [`docs/glossario.md`](docs/glossario.md) | Termos do domínio de representação comercial |
| [`docs/regras-de-negocio.md`](docs/regras-de-negocio.md) | Regras de pedidos, comissões e trocas |
| [`docs/requisitos.md`](docs/requisitos.md) | Requisitos funcionais e não funcionais |
| [`docs/personas.md`](docs/personas.md) | Quem usa o sistema e para quê |
| [`docs/casos-de-uso.md`](docs/casos-de-uso.md) | Casos de uso principais |
| [`docs/banco-de-dados.md`](docs/banco-de-dados.md) | Modelo de dados |

## 👥 Autores

- **Rafael Julio Klug** — [@rafaeljulioklug](https://github.com/rafaeljulioklug)
