<div align="center">
  <img src="app/src/main/res/drawable-nodpi/ic_aiweb_launcher.webp" alt="AI Web app icon" width="112" />
  <h1>AI Web</h1>
  <p><strong>Ваши любимые ИИ-сервисы — в одном Android-приложении.</strong></p>
  <p>Единый интерфейс. Встроенный браузер. Контроль над темой и собственными AI-сервисами.</p>

  <p>
    <a href="https://github.com/Sargarus666/AI-Web/releases/tag/Aii">
      <img src="https://img.shields.io/badge/Latest_release-1.2-8B5CF6?style=for-the-badge&logo=android&logoColor=white" alt="Latest published release 1.2" />
    </a>
    <a href="https://github.com/Sargarus666/AI-Web/actions/workflows/android.yml">
      <img src="https://img.shields.io/github/actions/workflow/status/Sargarus666/AI-Web/android.yml?branch=main&style=for-the-badge&label=Build" alt="Build status" />
    </a>
    <img src="https://img.shields.io/badge/Android-6.0%2B-3DDC84?style=for-the-badge&logo=android&logoColor=white" alt="Android 6.0 and newer" />
  </p>

  <p>
    <a href="https://github.com/Sargarus666/AI-Web/releases/tag/Aii"><strong>Скачать последнюю опубликованную версию</strong></a>
    &nbsp;·&nbsp;
    <a href="https://github.com/Sargarus666/AI-Web/tree/main">Исходный код</a>
    &nbsp;·&nbsp;
    <a href="https://github.com/Sargarus666/AI-Web/issues">Сообщить о проблеме</a>
  </p>
</div>

---

## Обзор

**AI Web** объединяет веб-версии популярных ИИ-сервисов в одном лёгком Android-приложении. Переключайтесь между сервисами, открывайте сайты во встроенном браузере и настраивайте рабочее пространство под себя.

Приложение использует системный **Android WebView**. Собственная языковая модель не встроена: авторизация, функции и доступность каждого сервиса определяются его владельцем.

## Поддерживаемые сервисы

| Сервис | Доступ |
|:--|:--|
| ChatGPT | Встроенный |
| Google AI | Встроенный |
| DeepSeek | Встроенный |
| Grok | Встроенный |
| Другие AI-сайты | Можно добавить самостоятельно |

## Возможности

### Персональное пространство
- AMOLED Black с настоящим чёрным фоном, светлая тема и Monet.
- Настраиваемый цвет акцента и монохромные иконки сервисов.
- Добавление собственных AI-сайтов: название, адрес и иконка.
- Избранное для быстрого доступа к нужным страницам.

### Встроенный браузер
- Открытие AI-сервисов внутри приложения.
- Сохранение авторизации и веб-хранилищ средствами WebView.
- Обновление страницы жестом.
- Контекстные действия для ссылок и изображений.
- Выделение и копирование текста.
- Загрузки файлов и открытие APK через системный установщик Android.

### Контроль и настройки
- Ручное переключение аппаратного GPU-слоя WebView.
- Предварительная DNS-подготовка.
- Очистка кэша и cookies.
- Резервное копирование и восстановление пользовательских данных.

## Последний опубликованный релиз

<div align="center">

### AI Web 1.2

<a href="https://github.com/Sargarus666/AI-Web/releases/download/Aii/AI-Web-1.2-signed.zip">
  <img src="https://img.shields.io/badge/Download-Signed%20release%20package-8B5CF6?style=for-the-badge&logo=android&logoColor=white" alt="Download signed release package" />
</a>

<br />

<a href="https://github.com/Sargarus666/AI-Web/releases/tag/Aii">Открыть страницу релиза</a>
&nbsp;·&nbsp;
<a href="https://github.com/Sargarus666/AI-Web/releases">Все релизы</a>

</div>

В релизе опубликован подписанный архив **AI-Web-1.2-signed.zip**. Внутри находится APK:

1. Скачайте ZIP-архив по кнопке выше.
2. Распакуйте архив и найдите APK-файл.
3. Откройте APK на Android и подтвердите установку.
4. Если Android запросит разрешение на установку из этого источника, разрешите его для приложения, которым открываете файл.

## Совместимость

- **Android 6.0 (API 23) или новее.**
- Требуется подключение к интернету.
- Для отображения сайтов используется Android System WebView или совместимый системный компонент.
- Доступность AI-сервисов зависит от их собственных правил, региона и состояния сервисов.

## Технологии

- Kotlin
- Android SDK
- Android System WebView
- AndroidX WebKit
- Gradle

## Проект

- **Автор:** [Sargarus666](https://github.com/Sargarus666)
- **Репозиторий:** [Sargarus666/AI-Web](https://github.com/Sargarus666/AI-Web)
- **Релизы:** [Страница всех релизов](https://github.com/Sargarus666/AI-Web/releases)
- **Обратная связь:** [Issues](https://github.com/Sargarus666/AI-Web/issues)

---

## Changelog

<details>
<summary><strong>1.2</strong> — Custom AI & browser improvements (latest)</summary>

- Добавлено управление собственными AI-сервисами: название, адрес и иконка; пользовательские сервисы доступны в отдельном разделе и настройках.
- Переработана боковая навигация: разделы «AI-сервисы» и «Мои AI», адаптивная ширина панели.
- Доработано контекстное меню WebView: действия для ссылок и изображений, выделение и копирование текста.
- Улучшен менеджер загрузок: контекстные действия и передача APK системному установщику Android.
- Добавлен ручной переключатель аппаратного GPU-слоя WebView; аппаратное ускорение остаётся режимом по умолчанию.
- Исправлены отображение иконок, оформление пользовательских AI, системные отступы клавиатуры и прокрутка главного экрана.
- Иконки пользовательских AI включены в резервную копию.
- Добавлены автоматизированные проверки, UI-тесты адаптивной навигации и профиль Baseline для ускорения запуска.

</details>

<details>
<summary><strong>1.1</strong> — Navigation, downloads & usability</summary>

- Переработана боковая навигация: сервисы сгруппированы отдельно от пользовательских AI.
- Добавлено управление собственными AI-сервисами непосредственно в настройках.
- Улучшено контекстное меню WebView: восстановлено штатное выделение текста, добавлены действия для ссылок и изображений.
- Исправлены долгие нажатия и получение выделенного текста перед выполнением действий.
- Улучшены оформление иконок и их контраст в AMOLED-теме.
- Исправлены системные отступы edge-to-edge и отображение клавиатуры.
- Обновлены документация проекта и CI-артефакты подписанной сборки.

</details>

<details>
<summary><strong>1.0</strong> — First public release</summary>

- Первый публичный выпуск AI Web — лёгкой Android-оболочки для веб-версий AI-сервисов.
- Добавлен стартовый экран с быстрым доступом к ChatGPT, Google AI, DeepSeek и Grok.
- Реализован встроенный браузер на базе системного Android WebView.
- Добавлены AMOLED-тема с true black, светлая тема и настройка акцентного цвета.
- Добавлены избранное, загрузки и основные настройки приложения.
- Подготовлены оригинальная иконка приложения, подписанный APK и исходный архив релиза.

</details>
