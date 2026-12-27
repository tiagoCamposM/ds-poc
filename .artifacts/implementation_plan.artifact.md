# Plano de Implementação — Componente de Cadastro e Visualização de Cartões de Crédito

Implementação do componente de cartões de crédito no módulo `:designsystem:components`, incluindo visualização de cartões em tela dedicada (`CreditCardScreen`), cadastro via Bottom Sheet (`CreditCardBottomSheet`), validação (Luhn e validade), e gerenciamento de estado.

## Usuário Requer Revisão

- Confirmação de que os componentes residirão no pacote `com.example.designsystem.components.creditcard` dentro do subprojeto `:designsystem:components`.

## Proposta de Mudanças

### Módulo `:designsystem:components` (`com.example.designsystem.components.creditcard`)

#### [NEW] [CreditCardModels.kt](file:///C:/Users/tiago/OneDrive/Documentos/Android/file-uploader-poc/designsystem/components/src/main/java/com/example/designsystem/components/creditcard/models/CreditCardModels.kt)
- Definição da data class `CreditCard` (`id`, `last4`, `cardholderName`, `expiryDate`, `brand`, `isDefault`).
- Enum `CreditCardBrand` (Visa, Mastercard, Amex, Elo, Unknown) com ícones/cores associados.

#### [NEW] [CreditCardValidation.kt](file:///C:/Users/tiago/OneDrive/Documentos/Android/file-uploader-poc/designsystem/components/src/main/java/com/example/designsystem/components/creditcard/util/CreditCardValidation.kt)
- Implementação do algoritmo de Luhn para validação de números de cartão.
- Funções de formatação de número (espaçamento a cada 4 dígitos) e validade (`MM/YY`).
- Detecção automática de bandeira por BIN.

#### [NEW] [CreditCardState.kt](file:///C:/Users/tiago/OneDrive/Documentos/Android/file-uploader-poc/designsystem/components/src/main/java/com/example/designsystem/components/creditcard/state/CreditCardState.kt)
- Estado de visualização (`CreditCardScreenState`) contendo lista de cartões e estado do Bottom Sheet de cadastro.

#### [NEW] [CreditCardCardView.kt](file:///C:/Users/tiago/OneDrive/Documentos/Android/file-uploader-poc/designsystem/components/src/main/java/com/example/designsystem/components/creditcard/ui/CreditCardCardView.kt)
- Componente visual estilizado representando um cartão de crédito físico/virtual (com gradiente, bandeira, últimos 4 dígitos, nome e validade).

#### [NEW] [CreditCardBottomSheet.kt](file:///C:/Users/tiago/OneDrive/Documentos/Android/file-uploader-poc/designsystem/components/src/main/java/com/example/designsystem/components/creditcard/ui/CreditCardBottomSheet.kt)
- Bottom Sheet contendo o formulário de cadastro validado (número, titular, validade, CVV).

#### [NEW] [CreditCardScreen.kt](file:///C:/Users/tiago/OneDrive/Documentos/Android/file-uploader-poc/designsystem/components/src/main/java/com/example/designsystem/components/creditcard/ui/CreditCardScreen.kt)
- Tela dedicada de visualização de cartões cadastrados, lista/carrossel, botão de adicionar cartão (abre o bottom sheet) e ações de exclusão / cartão principal.

#### [NEW] [CreditCardPreviews.kt](file:///C:/Users/tiago/OneDrive/Documentos/Android/file-uploader-poc/designsystem/components/src/main/java/com/example/designsystem/components/creditcard/preview/CreditCardPreviews.kt)
- Compose Previews para o cartão visual, Bottom Sheet de cadastro e Tela de Visualização.

## Plano de Verificação

### Testes Automatizados
- Testes unitários para o algoritmo de Luhn, formatação e detecção de bandeira.
- Compilação do projeto e verificação de Compose Previews (`render_compose_preview`).

### Verificação Manual
- Execução do app / visualização de previews no Android Studio.
