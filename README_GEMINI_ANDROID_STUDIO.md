# Pacote Gemini — Android Studio

Este pacote adiciona instruções permanentes e Skills ao Agent Mode do Android Studio. Ele foi preparado para projetos Android que utilizam Gemini no Android Studio, inclusive quando o modelo selecionado é Gemini Flash.

## Instalação

1. Faça backup de um `AGENTS.md` existente, se houver. Não sobrescreva instruções já mantidas pelo seu time sem mesclá-las.
2. Extraia **o conteúdo deste ZIP** diretamente na raiz do projeto Android, no mesmo nível de `settings.gradle` ou `settings.gradle.kts`.
3. Confirme que a raiz contém `AGENTS.md`, `.agents/skills/` e `agentic/`.
4. Abra ou reabra o painel Agent do Android Studio. Se as Skills não aparecerem imediatamente, reinicie o Android Studio.
5. No painel Agent, abra o seletor/gerenciador de Skills e confirme que as três Skills aparecem. Também é possível invocá-las com `@` quando a versão do Android Studio oferecer esse recurso.

Estrutura principal após extrair:

```text
project-root/
├── AGENTS.md
├── .agents/
│   └── skills/
│       ├── bdd-refinement/SKILL.md
│       ├── android-ds-component/SKILL.md
│       └── android-mvi-feature-implementation/SKILL.md
└── agentic/
    ├── README.md
    ├── agents/
    ├── rules/
    ├── skills/
    ├── templates/
    ├── prompts/
    └── project/
```

## Como funciona

- `AGENTS.md` é a instrução geral. O Android Studio procura arquivos `AGENTS.md` no diretório atual e nos diretórios pais e adiciona seu conteúdo ao contexto das solicitações.
- `SKILL.md` contém especialização sob demanda. O agente decide quando usar uma Skill com base na descrição; ela também pode ser chamada manualmente com `@nome-da-skill` quando suportado.
- `agentic/` mantém os documentos completos e canônicos: papéis, regras, workflows, templates e prompts. As Skills apontam para esses arquivos, evitando manter cópias divergentes.

## Skills incluídas

| Skill | Quando usar |
|---|---|
| `bdd-refinement` | Criar, revisar ou refinar BDD, histórias, requisitos e especificações. Não implementa código. |
| `android-ds-component` | Implementar ou alterar um componente reutilizável de Design System Android. |
| `android-mvi-feature-implementation` | Implementar uma feature Android em projeto que utiliza MVI. |

As duas etapas principais continuam separadas: refinamento de requisitos e implementação. As duas Skills Android são especializações do papel de desenvolvimento, não agentes autônomos separados.

## Perfil do projeto

O pacote contém `agentic/project/project_profile.template.md`. Ele não presume detalhes do seu aplicativo.

Opcionalmente, peça ao Gemini uma única vez:

> Analise este repositório e preencha `agentic/project/project_profile.md` usando somente fatos verificados no código, configuração Gradle, módulos e testes. Marque informações não confirmadas como `Unknown`. Não altere código de produção. Ao final, mostre as fontes usadas para cada informação.

Revise o resultado antes de usar o perfil como referência. Depois, mantenha-o atualizado quando arquitetura, ferramentas ou convenções mudarem.

## Compatibilidade

- A documentação atual do Android Studio indica suporte a `AGENTS.md` a partir do Android Studio Narwhal 4 Feature Drop Canary 4. Para Android Studio Narwhal 3 Feature Drop, o nome de arquivo indicado é `AGENT.md`.
- A documentação atual recomenda Skills em `.agents/skills` ou `.android-studio/skills` na raiz do projeto (ou no diretório home suportado pela IDE). Android Studio anterior ao Quail 1 utilizava diretórios de Skills não padronizados, como `.skills` e `agent/skills`.
- Se sua versão não reconhecer `AGENTS.md` ou não listar as Skills, verifique a versão da IDE e a documentação correspondente antes de mover ou duplicar pastas. Não mantenha cópias das mesmas Skills em vários diretórios sem necessidade.
- Se já existir um `GEMINI.md` na mesma raiz, a documentação informa que ele tem precedência sobre `AGENTS.md`. Nesse caso, mescle as instruções em vez de manter duas fontes conflitantes.

## Verificação rápida

Depois de instalar, faça três testes no Agent:

1. **Refinamento:** `Quero criar um componente de tabela com ordenação e paginação.` O agente deve identificar lacunas e iniciar perguntas de refinamento, sem escrever código.
2. **Design System:** `Implemente o componente descrito na especificação aprovada <caminho>.` A Skill Android DS deve ser selecionada quando o pedido corresponder.
3. **MVI:** `Implemente a feature descrita na especificação aprovada <caminho>.` A Skill MVI deve ser selecionada quando o projeto realmente usar MVI.

Pergunte ao agente quais instruções e Skills relevantes foram carregadas. A seleção automática é orientada pela descrição da Skill; valide o comportamento na versão instalada.

## Importante

- Não é necessário mencionar os caminhos dos arquivos em todas as tarefas.
- Não é necessário pedir ao Gemini para ler todas as regras em toda solicitação. O `AGENTS.md` orienta o comportamento geral e as Skills carregam o workflow especializado sob demanda.
- Não sobrescreva um `AGENTS.md` já existente sem mesclar as instruções.
- Não inclua segredos, tokens, dados pessoais ou credenciais nos arquivos de instrução.
