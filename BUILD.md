# Сборка Interval Timer APK

## Способ 1: Android Studio (Рекомендуется)

### Требования
- Android Studio Hedgehog (2023.1.1) или новее
- JDK 17

### Шаги
1. Распакуйте архив с проектом
2. Откройте Android Studio
3. Выберите "Open" и укажите папку `IntervalTimer`
4. Дождитесь синхронизации Gradle (может занять несколько минут)
5. Выберите `Build > Build Bundle(s) / APK(s) > Build APK(s)`
6. APK будет создан в `app/build/outputs/apk/debug/app-debug.apk`

## Способ 2: Командная строка (Gradle)

### Требования
- JDK 17
- Android SDK (установлен через Android Studio или sdkmanager)

### Шаги
```bash
cd IntervalTimer
chmod +x gradlew
./gradlew assembleDebug
```

APK будет создан в `app/build/outputs/apk/debug/app-debug.apk`

## Способ 3: Docker

### Требования
- Docker

### Шаги
```bash
cd IntervalTimer
chmod +x docker-build.sh
./docker-build.sh
```

Или вручную:
```bash
docker build -t interval-timer-builder .
docker run --rm -v $(pwd)/app/build/outputs:/app/app/build/outputs interval-timer-builder
```

## Способ 4: GitHub Actions (Автоматическая сборка)

1. Загрузите проект на GitHub
2. Перейдите в раздел `Actions` репозитория
3. Запустите workflow `Build APK` вручную или при push в main
4. Скачайте собранный APK из артефактов

## Установка APK на устройство

```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

Или скопируйте APK на устройство и установите через файловый менеджер.

## Требования к устройству
- Android 7.0+ (API 24+)
- Android 14 (API 34) для полной совместимости
