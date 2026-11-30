# Calculadora de IMC

Aplicativo Android de Calculadora de IMC (Índice de Massa Corporal), feito em **Kotlin** com **Jetpack Compose** para a disciplina de Código de Alta Performance.

O usuário informa a **altura (cm)** e o **peso (kg)**, toca em **CALCULAR** e vê o IMC com a classificação. Se algum campo estiver vazio, o app mostra "Preencha todos os campos!".

> Projeto desenvolvido a partir do vídeo "Android Studio: Criando um App de Calculadora de IMC com Jetpack Compose" (canal StackMobile), proposto em aula.

## Como executar

### Opção 1: Android Studio

1. Clone o repositório: `git clone <link-do-repositorio>`
2. No Android Studio, use **File > Open** e selecione a pasta do projeto.
3. Aguarde o Gradle sincronizar (as dependências são baixadas automaticamente).
4. Escolha um emulador ou um celular conectado e clique em **Run** (▶).

### Opção 2: Sem Android Studio (GitHub Actions)

1. Na aba **Actions** do repositório, abra a execução **Build APK**.
2. Baixe `calculadora-imc-apk` em **Artifacts**, extraia o `.zip` e instale o `app-debug.apk` no celular (é preciso permitir a instalação de apps de fontes desconhecidas).

### Opção 3: Linha de comando

Com JDK 17, Android SDK e Gradle 8.9+ instalados:

```bash
gradle assembleDebug       # gera o APK em app/build/outputs/apk/debug/
gradle testDebugUnitTest   # roda os testes unitários
```

## Dependências

| Dependência | Versão |
|---|---|
| Android Gradle Plugin | 8.7.3 |
| Kotlin | 2.0.21 |
| Compose BOM (`ui`, `material3`, `ui-tooling-preview`) | 2024.12.01 |
| androidx.activity:activity-compose | 1.9.3 |
| androidx.core:core-ktx | 1.15.0 |
| JUnit (testes) | 4.13.2 |

Requisitos: JDK 17, `minSdk 24` (Android 7.0), `compileSdk 35`.

## Estrutura

```
app/src/main/java/com/example/calculadoraimc/
├── MainActivity.kt          # ponto de entrada
├── datasource/
│   └── Calculations.kt     # cálculo e classificação do IMC
├── view/
│   └── Home.kt             # tela principal em Compose
└── ui/theme/                # cores, tema e tipografia
app/src/test/                # testes unitários do cálculo
```

## Fórmula

`IMC = peso (kg) / altura (m)²`

| IMC | Classificação |
|---|---|
| menor que 18,5 | Abaixo do peso |
| 18,5 a 24,9 | Peso Normal |
| 25,0 a 29,9 | Sobrepeso |
| 30,0 a 34,9 | Obesidade (Grau 1) |
| 35,0 a 39,9 | Obesidade Severa (Grau 2) |
| 40,0 ou mais | Obesidade Mórbida (Grau 3) |

## Autor

Nome do aluno: Ana Karolina Brauna da Silva
