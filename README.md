# Lista de Tarefas (DataStore)

Aplicativo Android de gerenciador de tarefas desenvolvido em **Kotlin** no **Android Studio**, com interface em **Jetpack Compose** e persistência local via **DataStore Preferences**.

## Contexto acadêmico

Projeto da disciplina de **Programação Mobile**, no **6º período** do curso de **Engenharia de Software** da **Universidade do Estado do Pará (UEPA)**.

- **Instituição:** Universidade do Estado do Pará (UEPA)
- **Curso:** Engenharia de Software
- **Disciplina:** Programação Mobile
- **Período:** 6º
- **Professor:** Prof. Me. Jairo Fadul

## Funcionalidades

- Cadastro de tarefas com descrição, data e prioridade
- Listagem das tarefas salvas
- Exclusão de tarefas
- Persistência local com DataStore (as tarefas permanecem após fechar o app)
- Validação de data no formulário

## Tecnologias

| Tecnologia | Uso |
|---|---|
| Kotlin | Linguagem principal |
| Android Studio | Ambiente de desenvolvimento |
| Jetpack Compose / Material 3 | Interface |
| DataStore Preferences | Persistência local |
| Coroutines / Flow | Operações assíncronas e observação dos dados |

## Estrutura do projeto

```
app/src/main/java/com/example/listatarefas/
├── MainActivity.kt
├── interfaces/       # Telas Compose
├── model/            # Task e prioridades
├── repository/       # Acesso ao DataStore
└── util/             # Validação de data
```

## Como executar

1. Abra o projeto no Android Studio
2. Aguarde a sincronização do Gradle
3. Conecte um emulador ou dispositivo físico
4. Execute o módulo `app` (Run)

Requisitos: Android Studio com SDK compatível e JDK configurado para o Gradle do projeto.
