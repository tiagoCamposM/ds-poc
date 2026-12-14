# Plano de Implementação — Componente de Calendário (`CalendarComponent`)

Este plano detalha a criação do novo componente de calendário (`CalendarComponent`) no módulo `:designsystem`, suportando seleção de data única (*Single*) e intervalo de datas (*Range*), navegação por mês, localização e suporte a MVI/State hoisting.

## Usuário Requer Revisão

> [!IMPORTANT]
> - O componente será adicionado ao módulo `:designsystem` em `com.example.designsystem.components.calendar`.
> - Utilizará `java.time.LocalDate` e `YearMonth` para manipulação robusta de datas e meses.

## Questões em Aberto

Nenhuma. Todos os requisitos foram esclarecidos e aprovados.

## Mudanças Propostas

### Módulo `:designsystem`

#### [NEW] [CalendarMode.kt](file:///C:/Users/tiago/OneDrive/Documentos/Android/file-uploader-poc/designsystem/src/main/java/com/example/designsystem/components/calendar/model/CalendarMode.kt)
- Define os modos de seleção (`Single` e `Range`).

#### [NEW] [CalendarState.kt](file:///C:/Users/tiago/OneDrive/Documentos/Android/file-uploader-poc/designsystem/src/main/java/com/example/designsystem/components/calendar/state/CalendarState.kt)
- Estado imutável contendo `visibleMonth`, `selectedDate`, `startDate`, `endDate`, `mode`.

#### [NEW] [CalendarIntent.kt](file:///C:/Users/tiago/OneDrive/Documentos/Android/file-uploader-poc/designsystem/src/main/java/com/example/designsystem/components/calendar/intent/CalendarIntent.kt)
- Intenções do usuário (`SelectDate`, `NextMonth`, `PreviousMonth`, `ChangeMode`).

#### [NEW] [CalendarComponent.kt](file:///C:/Users/tiago/OneDrive/Documentos/Android/file-uploader-poc/designsystem/src/main/java/com/example/designsystem/components/calendar/ui/CalendarComponent.kt)
- Comprovável, acessível e responsivo `Calendar` Composable com grade de dias, cabeçalho de mês/ano, botões de navegação e suporte a seleções únicas e de intervalo.

#### [NEW] [CalendarPreviews.kt](file:///C:/Users/tiago/OneDrive/Documentos/Android/file-uploader-poc/designsystem/src/main/java/com/example/designsystem/components/calendar/preview/CalendarPreviews.kt)
- Compose Previews para o modo Single, modo Range e estados variados.

## Plano de Verificação

### Testes Automatizados
- Compilação e build do módulo `:designsystem` via Gradle (`gradle_build(":designsystem:assembleDebug")`).

### Verificação Manual
- Renderização via Compose Previews e inspeção visual.
