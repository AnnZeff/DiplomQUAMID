# **1. Предустановка**

## 1.1 Скачать и установить AndroidStudio
```https://developer.android.com/studio?hl=ru```

## 1.2. Склонировать репозиторий
```https://github.com/AnnZeff/DiplomQAMID```

## 3. Установить приложение "В Хосписе" на мобильное устройство

# **2. Запуск тестов**

## * Открыть проект в AndroidStudio;
## * Открыть терминал и перейти в корневую директорию проекта;

## *2.1. Запуск всех тестовых классов*
### * В строке терминала ввести команду:
```./gradlew connectedDebugAndroidTest --info```

## *2.2 Запуск отдельных тестовых классов*
### * Запуск тестовых сценариев `AuthorizationTest`. В териминале ввести команду:
```./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=ru.iteco.fmhandroid.ui.test.AuthorizationTest --info```

###  * Запуск тестовых сценариев `AppHpmePageTest`. В терминале ввести команду:
```./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=ru.iteco.fmhandroid.ui.test.AppHpmePageTest --info```

###  * Запуск тестовых сценариев `AboutPageTest`. В терминале ввести команду:
```./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=ru.iteco.fmhandroid.ui.test.AboutPageTest --info```

### * Запуск тестовых сценариев `QoutespageTest`. В терминале ввести команду:
```./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=ru.iteco.fmhandroid.ui.test.QoutespageTest --info```

### Запуск тестовых сценариев `NewspageTest`. В терминале ввести команду:
```./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=ru.iteco.fmhandroid.ui.test.NewspageTest --info```

### Запуск тестовых сценаиев `FilterNewsTest`. В терминале ввести команду:
```./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=ru.iteco.fmhandroid.ui.test.FilterNewsTest --info```

### Запуск тестовых сценариев `AddNewsTest`. В терминале ввести команду:
```./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=ru.iteco.fmhandroid.ui.test.AddNewsTest --info```

### Запуск тестовых сценариев `EditNewsTest`. В терминале ввести команду:
```./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=ru.iteco.fmhandroid.ui.test.EditNewsTest --info```

### Запуск тестовых сценариев `FilterOnEditNewsTest`. В терминале ввести команду:
```./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=ru.iteco.fmhandroid.ui.test.FilterOnEditNewsTest --info```