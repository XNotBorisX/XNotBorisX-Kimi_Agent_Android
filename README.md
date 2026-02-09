# Interval Timer - Android App

Приложение-таймер с двумя интервалами для Android 14+ (minSdk 24, targetSdk 34).

## Функционал

- Зацикленный таймер с двумя настраиваемыми интервалами
- Настраиваемое количество циклов
- Сохранение настроек в DataStore
- Круговой прогресс с двумя секторами (зеленый и синий)
- Отсчет от позиции 12 часов (верх круга)

## Экраны

### Экран настроек (первый запуск)
- Градиентный фон в стиле Instagram (фиолетовый-оранжевый)
- Три поля ввода: "Интервал 1", "Интервал 2", "Количество циклов"
- Кнопка "Ввод" с градиентом Instagram

### Экран таймера
- Полноэкранный черный фон
- Центр: большой круг с двумя секторами
- Черная дуга закрашивает пройденное время по часовой стрелке от 12 часов
- Центр круга: крупный таймер (MM:SS)
- Под таймером: название текущего интервала (зеленый/синий)
- Кнопки паузы/продолжить и сброс
- Вверху: "Цикл X из Y" и стрелка назад

## Технологии

- Kotlin
- Jetpack Compose Material3
- DataStore для сохранения настроек
- Canvas для отрисовки кругового прогресса
- animateFloatAsState для анимации

## Сборка

### Требования
- Android Studio Hedgehog (2023.1.1) или новее
- JDK 17
- Android SDK 34

### Сборка APK

```bash
# Клонировать репозиторий
cd IntervalTimer

# Сделать gradlew исполняемым (Linux/Mac)
chmod +x gradlew

# Собрать debug APK
./gradlew assembleDebug

# Или собрать release APK
./gradlew assembleRelease
```

APK будет находиться в:
- Debug: `app/build/outputs/apk/debug/app-debug.apk`
- Release: `app/build/outputs/apk/release/app-release-unsigned.apk`

### Установка

```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

## Структура проекта

```
app/src/main/java/com/example/intervaltimer/
├── data/
│   ├── TimerSettings.kt          # Data class для настроек
│   └── SettingsDataStore.kt      # DataStore для сохранения
├── ui/
│   ├── components/
│   │   └── CircularProgress.kt   # Canvas компонент прогресса
│   ├── screens/
│   │   ├── SettingsScreen.kt     # Экран настроек
│   │   └── TimerScreen.kt        # Экран таймера
│   └── theme/
│       ├── Color.kt
│       ├── Theme.kt
│       └── Type.kt
├── viewmodel/
│   └── TimerViewModel.kt         # ViewModel таймера
├── MainActivity.kt
└── IntervalTimerApplication.kt
```

## Лицензия

MIT License
