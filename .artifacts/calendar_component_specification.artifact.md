# Especificação Técnica — Componente de Calendário do Design System (`CalendarComponent`)

**Versão:** 1.0
**Status:** Aprovado para implementação
**Origem:** Solicitação do usuário e sessão de refinamento
**Última atualização:** 2025-02-25
**Aprovação:** Aprovado pelo usuário

## 1. Propósito e resultado esperado

Fornecer um componente de calendário reutilizável, acessível e de alta performance (`CalendarComponent`) no módulo `:designsystem`. Este componente suporta dois modos principais de operação:
1. **Seleção de Data Única (*Single Date*):** Ideal para selecionar datas específicas, como aniversários, datas de vencimento de faturas ou compromissos.
2. **Seleção de Intervalo de Datas (*Date Range*):** Ideal para selecionar intervalos de datas (Data Inicial e Data Final), como períodos de disponibilidade ou férias.

O componente inclui visualização em grade mensal, navegação entre meses (botões Próximo/Anterior e gestos de deslizar/*swipe*), seletor de mês/ano e suporte robusto tanto a abordagens puras de elevação de estado (*state hoisting*) quanto ao padrão de estado encapsulado (`CalendarState` / `CalendarIntent`), mantendo consistência com os demais componentes do Design System.

## 2. Escopo e terminologia

| Termo | Definição |
|---|---|
| **Modo Data Única** | Modo onde o usuário seleciona exatamente um dia do calendário. |
| **Modo Intervalo de Datas** | Modo onde o usuário seleciona uma data de início e uma data de término (opcional/obrigatória). |
| **CalendarState** | Objeto de estado imutável encapsulado que representa o mês visível atual, a(s) data(s) selecionada(s) e a configuração de visualização. |
| **CalendarIntent** | Ações do usuário (ex: selecionar data, próximo mês, mês anterior, alternar modo) enviadas para atualizar o estado. |

## 3. Premissas e restrições

| ID | Premissa / Restrição | Origem | Status |
|---|---|---|---|
| ASM-001 | O componente reside inteiramente no módulo `:designsystem`, sem dependências de módulos de feature ou regras de negócio específicas. | Convenção do projeto DS | Confirmado |
| ASM-002 | Utiliza tokens de design do Material 3 e tipografia consistentes com o `FileUploaderTheme`. | Convenção do projeto DS | Confirmado |
| ASM-003 | A lógica de datas utiliza as APIs padrão do Kotlin/Java (`java.time` como `LocalDate`, `YearMonth`). | Padrão Android | Confirmado |

## 4. Requisitos funcionais

### FR-001 — Modos de Seleção Duplos (Data Única e Intervalo)
- **Prioridade:** OBRIGATÓRIO (*MUST*)
- **Status:** Confirmado — Usuário
- **Requisito:** O componente DEVE suportar o modo de seleção `Single` (selecionando um único `LocalDate`) e o modo `Range` (selecionando um `LocalDate` inicial e um `LocalDate` final).
- **Padrão:** Modo `Single`.

### FR-002 — Visualização em Grade Mensal e Navegação
- **Prioridade:** OBRIGATÓRIO (*MUST*)
- **Status:** Confirmado — Usuário
- **Requisito:** O componente DEVE exibir uma grade padrão de mês de calendário (com semanas iniciando no Domingo ou Segunda-feira com base no Locale). DEVE fornecer controles (botões de Próximo/Anterior e gestos de swipe horizontal) para navegar entre os meses, além de um cabeçalho exibindo o Mês e Ano atuais.

### FR-003 — Padrão de Gerenciamento de Estado
- **Prioridade:** OBRIGATÓRIO (*MUST*)
- **Status:** Confirmado — Usuário
- **Requisito:** O componente DEVE suportar tanto a elevação de estado pura (*state hoisting* com parâmetros e lambdas) quanto o tratamento de estado encapsulado (`CalendarState` e `CalendarIntent`), em conformidade com outros componentes do Design System (`LineChartComponent`, `AddressFormComponent`).

### FR-004 — Localização
- **Prioridade:** OBRIGATÓRIO (*MUST*)
- **Status:** Confirmado — Usuário
- **Requisito:** Os rótulos dos dias da semana e os nomes dos meses DEVEM respeitar automaticamente a localização do dispositivo (`java.time.format.TextStyle` e `Locale.getDefault()`).

## 5. Conceitos de dados e restrições

- **Entradas:** `CalendarState` (ou parâmetros: `selectedDate`, `dateRange`, `visibleMonth`, `mode`, `onDateSelected`, `onRangeSelected`, `onMonthChanged`).
- **Saídas / Eventos:** `CalendarIntent` ou lambdas de callback retornando a `LocalDate` selecionada (no modo único) ou `Pair<LocalDate, LocalDate?>` (no modo intervalo).
- **Imutabilidade:** Todos os modelos de estado (`CalendarState`) devem ser classes de dados imutáveis (*data classes*).

## 6. Interação e transições de estado

1. **Estado Inicial:** Exibe o mês atual (ou o mês contendo a data/intervalo pré-selecionada).
2. **Toque na Data (Modo Único):** Tocar em uma data atualiza `selectedDate` e dispara o callback de seleção.
3. **Toque na Data (Modo Intervalo):**
   - 1º Toque: Define a data inicial (limpa a data final).
   - 2º Toque: Define a data final (se for posterior à data inicial; se for anterior, redefine a data inicial para a data tocada).
4. **Navegação de Mês:** Tocar em Próximo/Anterior ou deslizar atualiza o `visibleMonth` (`YearMonth`).

## 7. Configuração e contrato do consumidor

| ID | Configuração / Evento | Significado | Padrão / Payload | Prioridade / Status |
|---|---|---|---|---|
| CFG-001 | `mode` | Modo de seleção (`Single` vs `Range`) | `CalendarMode.Single` | OBRIGATÓRIO; Confirmado |
| CFG-002 | `selectedDate` | Data selecionada atualmente no modo único | `null` | OBRIGATÓRIO; Confirmado |
| CFG-003 | `dateRange` | Intervalo selecionado atualmente (início, fim) | `Pair(null, null)` | OBRIGATÓRIO; Confirmado |
| CFG-004 | `onDateSelected` | Callback quando uma data única é escolhida | `(LocalDate) -> Unit` | OBRIGATÓRIO; Confirmado |
| CFG-005 | `onRangeSelected` | Callback quando um intervalo de datas é escolhido | `(LocalDate?, LocalDate?) -> Unit` | OBRIGATÓRIO; Confirmado |

## 8. Algoritmos e comportamento determinístico

- **Geração da Grade Mensal:** Dado um `YearMonth`, computar os dias de preenchimento do mês anterior/seguinte para garantir uma grade completa de 6 linhas ou linhas dinâmicas alinhadas com o dia inicial da semana.
- **Destaque de Intervalo:** No modo `Range`, qualquer data estritamente entre `startDate` e `endDate` é renderizada com um destaque de fundo de intervalo; `startDate` e `endDate` são renderizadas com selos de seleção nas pontas.

## 9. Erros, casos de borda e recuperação

| ID | Condição | Comportamento esperado | Configurável? | Verificação |
|---|---|---|---|---|
| EDGE-001 | Data final selecionada antes da data inicial no modo Intervalo | Redefine a data inicial para a data recém-tocada e limpa a data final | Não | Teste unitário / UI |
| EDGE-002 | Alternar entre modos (`Single` <-> `Range`) | Limpa ou adapta o estado de seleção de forma limpa sem falhas | Não | Teste unitário |

## 10. Requisitos não funcionais

- **Acessibilidade:** Cada célula de dia deve possuir descrições de conteúdo claras (ex: "10 de maio de 2025, selecionado") e suportar foco do TalkBack.
- **Desempenho:** A renderização da grade mensal deve ser leve e evitar recomposições desnecessárias durante a navegação por gestos ou botões.

## 11. Cenários de aceitação BDD

### Funcionalidade: Seleção e Navegação do Componente de Calendário

#### SC-001 — Seleção de Data Única
**Cobre:** FR-001, FR-003
**Prioridade:** OBRIGATÓRIO

Dado que o calendário está no modo de seleção `Single`
Quando o usuário toca em uma data específica (ex: 10/05/2025)
Então essa data é destacada como selecionada
E o callback `onDateSelected` é invocado com 10/05/2025

#### SC-002 — Seleção de Intervalo de Datas
**Cobre:** FR-001, FR-003
**Prioridade:** OBRIGATÓRIO

Dado que o calendário está no modo de seleção `Range`
Quando o usuário toca em uma data inicial (01/06/2025) e em seguida em uma data final (10/06/2025)
Então todas as datas entre 1 de junho e 10 de junho são destacadas como intervalo
E o callback `onRangeSelected` é invocado com as datas inicial e final

#### SC-003 — Navegação de Mês
**Cobre:** FR-002
**Prioridade:** OBRIGATÓRIO

Dado que o calendário está exibindo maio de 2025
Quando o usuário toca no botão "Próximo Mês"
Então o calendário exibe junho de 2025 e atualiza o texto do cabeçalho

## 12. Rastreabilidade bidirecional e cobertura de testes

| Requisito | Cenário(s) | Método de verificação | Status |
|---|---|---|---|
| FR-001 | SC-001, SC-002 | Teste unitário / UI | Coberto |
| FR-002 | SC-003 | Teste unitário / UI | Coberto |
| FR-003 | SC-001, SC-002 | Teste unitário | Coberto |
| FR-004 | SC-003 | Teste unitário | Coberto |

## 13. Registro de decisões

| ID | Decisão | Status | Origem/Proprietário | Racional e impacto |
|---|---|---|---|---|
| DEC-001 | Suportar seleção Única e Intervalo em um componente flexível | Confirmado — Usuário | Usuário | Elimina duplicação enquanto atende diversos casos de uso (aniversários vs férias/disponibilidade) |
| DEC-002 | Utilizar APIs do `java.time` | Confirmado — Projeto | Agente / SDK Android | Manipulação de datas moderna e robusta nativa do SDK Android |
