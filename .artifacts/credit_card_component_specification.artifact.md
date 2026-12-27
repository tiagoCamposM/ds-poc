# Especificação Técnica — Componente de Cadastro e Visualização de Cartões de Crédito (`CreditCardComponent`)

**Versão:** 1.1
**Status:** Aprovado pelo usuário (Pronto para implementação no Design System)
**Origem:** Refinamento colaborativo com o usuário
**Última atualização:** 2025-02-25
**Aprovação:** Aprovado pelo usuário

## 1. Propósito e resultado esperado

Fornecer um conjunto de componentes reutilizáveis no módulo `:designsystem` para o **cadastro** e a **visualização** de cartões de crédito. O escopo contempla estritamente:
1. **Tela de Visualização de Cartões (`CreditCardScreen`):** Tela dedicada que exibe os cartões cadastrados em formato de lista/carrossel com dados mascarados, indicador de cartão principal (*default*), botão para acessar o fluxo de cadastro e ação de exclusão.
2. **Bottom Sheet de Cadastro (`CreditCardBottomSheet`):** Componente modal inferior contendo o formulário validado para inserção de um novo cartão de crédito (número com detecção automática de bandeira, nome do titular, validade e CVV).
3. **Exclusão de Cartões:** Suporte à remoção de cartões existentes.
4. **Escopo Excluído:** Edição de cartões **não** faz parte do escopo atual.

## 2. Escopo e terminologia

| Termo | Definição |
|---|---|
| **Tela de Visualização (*CreditCardScreen*)** | Tela dedicada no Design System / Exemplo para listar os cartões cadastrados. |
| **Bottom Sheet de Cadastro (*CreditCardBottomSheet*)** | Componente inferior (*Bottom Sheet*) que abriga o formulário de cadastro de novo cartão. |
| **Detecção de Bandeira (*Brand Detection*)** | Identificação automática da bandeira do cartão (Visa, Mastercard, Amex, Elo) com base nos primeiros dígitos (*BIN*). |
| **Validação Luhn** | Algoritmo checksum padrão para verificar a validade matemática do número do cartão de crédito. |

## 3. Premissas e restrições

| ID | Premissa / Restrição | Origem | Status |
|---|---|---|---|
| ASM-001 | Os componentes devem residir inteiramente no módulo `:designsystem`, focando em UI, estados e callbacks, sem lógica de backend ou gateway de pagamento. | Confirmado — Usuário | Confirmado |
| ASM-002 | Dados sensíveis (número completo e CVV) não devem ser persistidos em texto plano além da validação de UI e repasse via callback. | Boas práticas de segurança | Confirmado |
| ASM-003 | Utilização de Jetpack Compose e Material 3 em conformidade com o tema do projeto (`FileUploaderTheme`). | Convenção do projeto | Confirmado |

## 4. Requisitos funcionais

### FR-001 — Tela Dedicada de Visualização de Cartões
- **Prioridade:** OBRIGATÓRIO (*MUST*)
- **Status:** Confirmado — Usuário
- **Requisito:** O componente DEVE prover uma tela dedicada (`CreditCardScreen`) que exibe a lista de cartões cadastrados. Cada item deve mostrar o visual do cartão com os últimos 4 dígitos mascarados, nome do titular, validade, bandeira e indicação de cartão principal. Deve conter um botão de ação para abrir o Bottom Sheet de cadastro e opção para excluir cartões. Caso a lista esteja vazia, deve exibir um estado vazio (*empty state*).

### FR-002 — Bottom Sheet de Cadastro de Cartão
- **Prioridade:** OBRIGATÓRIO (*MUST*)
- **Status:** Confirmado — Usuário
- **Requisito:** O componente DEVE prover um `CreditCardBottomSheet` contendo campos de entrada para:
  1. Número do cartão (com formatação automática em blocos de 4 dígitos e detecção visual da bandeira).
  2. Nome do titular (convertido automaticamente para letras maiúsculas).
  3. Data de validade (formato `MM/YY` com validação de mês `01`-`12` e ano futuro).
  4. CVV / Código de segurança (mascarado, 3 ou 4 dígitos dependendo da bandeira).

### FR-003 — Validação em Tempo Real e Algoritmo de Luhn
- **Prioridade:** OBRIGATÓRIO (*MUST*)
- **Status:** Confirmado — Usuário
- **Requisito:** O formulário de cadastro DEVE validar o número do cartão utilizando o algoritmo de Luhn e verificar se a validade não expirou antes de habilitar o botão de confirmação.

### FR-004 — Exclusão e Gerenciamento de Cartão Principal
- **Prioridade:** OBRIGATÓRIO (*MUST*)
- **Status:** Confirmado — Usuário
- **Requisito:** O componente DEVE permitir excluir um cartão da lista via callback (`onCardDeleted`) e definir um cartão como principal (`onSetDefaultCard`), além de disparar `onCardAdded` ao concluir o cadastro com sucesso.

## 5. Dados e restrições de formato

- **Número do Cartão:** String de 13 a 19 dígitos. Exibição mascarada na listagem (`•••• •••• •••• 1234`).
- **Nome do Titular:** String alfanumérica, maiúsculas, máximo de 40 caracteres.
- **Validade:** Formato `MM/YY`.
- **CVV:** Numérico de 3 ou 4 dígitos.
- **Bandeiras:** Visa, Mastercard, American Express, Elo.

## 6. Interação e transições de estado

1. **Visualização:** O usuário acessa a tela dedicada de cartões. Vê a lista de cartões ou o estado vazio.
2. **Cadastro (Bottom Sheet):** Ao clicar em "Adicionar Cartão", o `CreditCardBottomSheet` é aberto. O usuário preenche os campos. O botão "Salvar" só é habilitado quando todos os campos forem válidos (incluindo validação de Luhn e validade).
3. **Confirmação:** Ao salvar, o bottom sheet é fechado, o novo cartão é passado via callback `onCardAdded` e inserido na lista da tela de visualização.
4. **Exclusão:** Ao solicitar a exclusão de um cartão, o callback `onCardDeleted` é disparado e o cartão é removido da lista.

## 7. Contrato de configuração e eventos

| ID | Callback / Evento | Descrição | Payload |
|---|---|---|---|
| EVT-001 | `onCardAdded` | Acionado ao cadastrar com sucesso um cartão no Bottom Sheet. | `CreditCard(id, last4, cardholderName, expiryDate, brand)` |
| EVT-002 | `onCardDeleted` | Acionado ao excluir um cartão. | `cardId: String` |
| EVT-003 | `onSetDefault` | Acionado ao definir um cartão como principal. | `cardId: String` |

## 8. Algoritmos e comportamento determinístico

- **Algoritmo de Luhn:** Validação checksum dos dígitos do cartão.
- **Detecção de Bandeira por BIN:** Identificação automática de Visa (`4`), Mastercard (`51-55`, `2221-2720`), Amex (`34`, `37`) e Elo.

## 9. Erros e casos de borda

| ID | Condição | Comportamento esperado |
|---|---|---|
| EDGE-001 | Número de cartão inválido (Luhn falhou) | Exibir erro inline e desabilitar botão de salvar. |
| EDGE-002 | Validade expirada | Exibir erro inline e desabilitar botão de salvar. |
| EDGE-003 | Lista vazia | Exibir *empty state* amigável com botão de adicionar. |

## 10. Requisitos não funcionais

- **Acessibilidade (a11y):** Descrições de conteúdo em cartões mascarados e mensagens de erro de formulário acessíveis.
- **Segurança visual:** Campo CVV com transformação de senha (*password visual transformation*).

## 11. Cenários de aceitação (BDD)

### Recurso: Cadastro e Visualização de Cartões de Crédito no Design System

#### SC-001 — Abertura do Bottom Sheet e Cadastro bem-sucedido
**Cobre:** FR-001, FR-002, FR-003, FR-004
**Prioridade:** OBRIGATÓRIO (*MUST*)

* **Dado** que o usuário está na tela dedicada de visualização de cartões (`CreditCardScreen`)
* **Quando** o usuário clica no botão de adicionar cartão
* **Então** o `CreditCardBottomSheet` é exibido com o formulário de cadastro vazio
* **Quando** o usuário preenche dados válidos de cartão, nome, validade e CVV
* **E** clica em salvar
* **Então** o bottom sheet é fechado
* **E** o novo cartão aparece listado na tela de visualização

#### SC-002 — Validação de número de cartão inválido
**Cobre:** FR-003
* **Dado** que o usuário abriu o `CreditCardBottomSheet`
* **Quando** insere um número de cartão inválido (que falha no algoritmo de Luhn)
* **Então** uma mensagem de erro é exibida e o botão de salvar permanece desabilitado

#### SC-003 — Exclusão de cartão da lista
**Cobre:** FR-001, FR-004
* **Dado** que o usuário possui cartões na tela de visualização
* **Quando** aciona a exclusão de um cartão específico
* **Então** o cartão é removido da listagem

## 12. Matriz de rastreabilidade bidirecional

| Requisito | Cenário(s) | Método de verificação | Status |
|---|---|---|---|
| FR-001 | SC-001, SC-003 | Teste de UI / Manual | Coberto |
| FR-002 | SC-001 | Teste de UI / Manual | Coberto |
| FR-003 | SC-001, SC-002 | Teste Unitário / UI | Coberto |
| FR-004 | SC-001, SC-003 | Teste de UI / Manual | Coberto |

## 13. Registro de decisões

| ID | Decisão | Status | Origem | Racional e impacto |
|---|---|---|---|---|
| DEC-001 | Cadastro via Bottom Sheet e Visualização em Tela Dedicada. | Confirmado — Usuário | Escolha do usuário | Excelente UX para mobile. |
| DEC-002 | Sem funcionalidade de edição (apenas cadastro, visualização e exclusão). | Confirmado — Usuário | Escopo enxuto | Reduz complexidade mantendo o essencial. |
| DEC-003 | Foco exclusivo no Design System (`:designsystem`) por ora. | Confirmado — Usuário | Arquitetura | Mantém componentes reutilizáveis e desacoplados. |

## 14. Questões em aberto e itens adiados

- Nenhuma questão em aberto pendente. Escopo totalmente esclarecido e aprovado.

## 15. Log de alterações e impacto

| Revisão | Alteração | Requisitos/cenários afetados | Motivo |
|---|---|---|---|
| 1.0 | Esboço inicial | Todos | Refinamento inicial |
| 1.1 | Atualização com decisões do usuário (Bottom Sheet para cadastro, Tela Dedicada para visualização, sem edição, foco em DS). | FR-001, FR-002, DEC-001, DEC-002, DEC-003 | Feedback do usuário |

## 16. Handoff de implementação

- Os componentes `CreditCardScreen`, `CreditCardBottomSheet`, `CreditCardCard` (visual) e as lógicas de validação (Luhn e máscara) devem ser implementados no módulo `:designsystem`.

## 17. Lista de verificação de aceitação

- [x] Intenção e escopo do usuário preservados.
- [x] Requisitos obrigatórios (*MUST*) observáveis e testáveis.
- [x] Regras de dados, formatação e validação definidas.
- [x] Cenários BDD estruturados.
- [x] Decisões do usuário incorporadas.
- [x] Aprovado para implementação no Design System.
