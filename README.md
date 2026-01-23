## Notepad — лёгкое Android-приложение для создания и редактирования заметок с поддержкой текста и изображений.  

Реализовано с современным стеком: Jetpack Compose, Room, Hilt и Kotlin. Проект создан с чистой архитектурой, удобным UI и использованием KSP для генерации кода.

---

## Ключевые возможности
- Создание / редактирование заметок (title + произвольное содержимое).
- Поддержка текстовых блоков и групп изображений.
- Хранение заметок в локальной базе данных (Room).
- Инкапсулированная логика в `ViewModel` (UDF / Unidirectional Data Flow — события → ViewModel → state → UI).
- Обработка и удаление локальных изображений (с проверкой расположения в `imageDir`).
- UI на Jetpack Compose

---

## Технологический стек и зависимости (версии из `libs.versions.toml`)

- **Kotlin**: `2.2.20`  
- **AGP (Android Gradle Plugin)**: `8.13.0`  
- **KSP**: `2.0.21-1.0.27`  
- **Hilt (DI)**: `2.57.2`  
- **Hilt Navigation Compose**: `1.3.0`  
- **AndroidX core-ktx**: `1.17.0`  
- **AndroidX Lifecycle / ViewModel / Runtime**: `2.9.4`  
- **Activity Compose**: `1.11.0`  
- **Compose BOM**: `2025.09.01`  
- **Navigation Compose**: `2.9.5`  
- **Room runtime**: `2.8.1` (и компилятор через KSP)  
- **kotlinx.serialization.json**: `1.9.0`  

> Примечание: для корректной сборки важно, чтобы **версия Kotlin, KSP и плагинов** совпадали/были совместимы. Если будут проблемы с несовместимостью бинарной метаданной — проверьте, что версия Kotlin в `build.gradle` совпадает с `libs.versions.toml`.

---

## Архитектурные заметки (по коду)
- В приложении используется **Unidirectional Data Flow (UDF)**: UI порождает события/команды → `ViewModel` обрабатывает команды → обновляет `state` → UI подписан на `state` (Compose `collectAsState()` и т.д.).
- `Room` + `KSP` (аннотации Room компилируются через KSP, не KAPT).
- DI: **Hilt** для внедрения зависимостей (ViewModel, репозитории, DAO).
- UI: **Jetpack Compose** — использование `LazyColumn`, `AsyncImage` (Coil), `LaunchedEffect` / `SideEffect` при необходимости.
- Singleton-паттерны для DB: безопасная ленивая инициализация (двойная проверка + `@Volatile` / `synchronized`).

---

## Быстрый старт — как собрать проект

1. Клонировать репозиторий:
   ```bash
   git clone https://github.com/DmitrySlv/Notepad.git
   cd Notepad
