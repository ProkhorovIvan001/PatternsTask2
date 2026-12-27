# PatternsTask2 — Тестовый режим (вход в интернет-банк)

[![Java CI with Gradle](https://github.com/ProkhorovIvan001/PatternsTask2/actions/workflows/gradle.yml/badge.svg)](https://github.com/ProkhorovIvan001/PatternsTask2/actions/workflows/gradle.yml)

Автотесты на Selenide + REST-assured + Gson.

## Что проверяется

- Вход с валидным активным пользователем.
- Вход с неверным паролем.
- Вход с неверным логином.
- Вход заблокированного пользователя.
- Вход несуществующего пользователя.

Пользователи создаются через API (`POST /api/system/users`).
SUT запускается с флагом `-P:profile=test`.

## Время тестирования

- Время, затраченное на ручное тестирование (минут): **25**
- Время, затраченное на автоматизацию (минут): **150**