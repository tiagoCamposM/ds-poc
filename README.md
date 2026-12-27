# DS POC - Multi-Module Android Architecture & Design System

Este repositório é uma Prova de Conceito (POC) de uma arquitetura Android moderna, altamente modularizada, desenvolvida em **Jetpack Compose**, com **Design System** escalável, fluxo **MVI (Model-View-Intent)**, camada de lógica de negócios desacoplada e fluxos de trabalho agentivos de IA (`agentic/`).

---

## 🏛️ Arquitetura do Projeto

O projeto é dividido em módulos independentes seguindo os princípios de **Clean Architecture** e **Modularização por Funcionalidade**:

```
.
├── :app                       # Host principal da aplicação e navegação entre demos
├── :core                      # Utilitários globais (extensões de StateFlow, corrotinas, etc.)
├── :designsystem
│   ├── :core                  # Primitivas de UI, tokens de design (Cores, Tipografia) e componentes base
│   └── :components            # Componentes visuais reutilizáveis (CreditCard, Address, LineChart, Calendar, etc.)
└── :feature-*                 # Módulos de funcionalidades desacopladas
    ├── :feature-creditcard    # Gestão de Cartões de Crédito (Validações Luhn, CVV, Validade)
    ├── :feature-address       # Consulta e formulário de Endereço (Validação de CEP, WebView)
    ├── :feature-chart         # Gráficos de Linha (Filtros de séries temporais, drag selection)
    ├── :feature-upload        # Upload de arquivos (Resolução de URI, progresso e estados)
    ├── :feature-calendar      # Calendário (Seleção individual e de período)
    ├── :feature-bottomsheet   # Componente e telas de Bottom Sheet
    └── :feature-error         # Telas de erro e reconexão
```

---

## 💡 Princípios Arquiteturais

### 1. Camada de Negócio Desacoplada (`<Feature>BusinessLogic`)
- Toda regra de negócio, algoritmo de validação (ex: algoritmo de Luhn, validade de cartão, formato de CEP) e manipulação de modelo de domínio reside em uma classe dedicada `<Feature>BusinessLogic` localizada no pacote `com.example.feature.<feature>.business`.
- As **ViewModels** permanecem magras, focadas unicamente na coordenação do Estado de UI (`StateFlow`), despacho de intenções (`onIntent`) e transmissão de efeitos colaterais (`SideEffects`).

### 2. Extensões de Estado do Módulo `:core`
- Gerenciamento de estado de UI simplificado e imutável através das extensões em `com.example.core.extensions.*`:
  - **`updateState { currentState -> ... }`**: Para atualização direta e limpa de estados planos.
  - **`updateNested(getter, setter, transform)`**: Para atualizar estados aninhados (ex: `state.screenState.formState`) de forma imutável, eliminando aninhamento excessivo de chamadas `.copy()`.

### 3. Padrão MVI (Model-View-Intent)
- **State (`UiState`):** Estado único e imutável representando o estado visual da tela.
- **Intent:** Intenções do usuário ou eventos de UI enviados para a ViewModel via `onIntent(intent)`.
- **SideEffect:** Eventos pontuais e temporários (ex: Toasts, Navegação, Pickers) transmitidos via `Channel`/`Flow`.

---

## 🤖 Agentic AI Workflow (`.agents/` & `agentic/`)

O repositório possui uma estrutura configurada para agentes de IA que auxiliam no desenvolvimento:

- **BDD Refinement Agent (`agents/bdd_refinement_agent.md`):** Refina requisitos e critérios de aceitação sem escrever código de produção.
- **Feature Developer Agent (`agents/android_feature_developer_agent.md`):** Implementa requisitos aprovados seguindo estritamente as regras de arquitetura.
- **Skills (`.agents/skills/`):**
  - `bdd-refinement`: Análise de requisitos e eliminação de ambiguidades.
  - `android-ds-component`: Construção de componentes reutilizáveis do Design System.
  - `android-mvi-feature-implementation`: Implementação de features completas em MVI.
  - `git-push-and-update-rules`: Automação de commit e push mantendo as regras dos agentes sincronizadas.

---

## 🛠️ Tecnologias Utilizadas

- **Linguagem:** Kotlin 2.5.0
- **UI Toolkit:** Jetpack Compose (BOM 2026.11.01) + Material 3
- **Concorrência:** Kotlin Coroutines & Flow
- **Coleções Imutáveis:** `kotlinx.collections.immutable`
- **Build System:** Gradle (AGP 9.5.0, Version Catalog em `gradle/libs.versions.toml`)
- **Min SDK:** 24 | **Compile SDK:** 37
