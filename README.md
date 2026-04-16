# Heroes Tournament

Консольная пошаговая игра на Java: создай отряд героев и проведи турнир на выбывание.

## Быстрый старт

### Docker (рекомендуется)

```bash
docker compose run --rm heroes
```

### Локально

**Требования:** JDK 21+

```bash
./gradlew run --console=plain
```

> На Windows: `gradlew.bat run --console=plain`

---

## Герои

| Класс   | HP  | ATK | DEF | SPD | Особая способность                         |
|---------|-----|-----|-----|-----|--------------------------------------------|
| Воин    | 120 | 25  | 10  | 50  | Критический удар (25%) — урон ×1.5         |
| Маг     | 80  | 35  | 5   | 40  | Исцеление (30%) — +20 HP, атака не проходит |
| Лучник  | 100 | 20  | 8   | 60  | Точный выстрел (20%) — игнорирует защиту   |

---

## Механика боя

- **Порядок ходов** — определяется скоростью (SPD). При равенстве — случайно.
- **Базовый урон** — `max(5, ATK − DEF)`. Минимум 5 урона за ход.
- **Особые способности** — проверяются каждый ход с заданной вероятностью.
- **Лимит** — максимум 500 ходов на бой (защита от бесконечного цикла).

### Пример вывода боя

```
Turn 1 (Aragorn): CRITICAL HIT!. Damage 37. Legolas HP: 100 -> 63
Turn 2 (Gandalf): HEALING!. +15 HP. Gandalf HP: 60 -> 75
Turn 3 (Legolas): Normal attack. Damage 12. Aragorn HP: 100 -> 88
```

---

## Формат турнира

- **Участники:** 2, 4, 6 или 8 героев.
- **Формат:** одиночное выбывание.
- **Жеребьёвка:** первый против последнего, второй против предпоследнего и т.д.
- **Bye:** если в раунде нечётное число победителей — последний проходит без боя.

### Пример сетки (4 героя)

```
ROUND 1
  Aragorn  vs  Legolas
  Gandalf  vs  Boromir

FINAL
  Aragorn  vs  Gandalf
```

---

## Управление игрой

```
How many heroes? (2, 4, 6, 8): 4

--- Hero 1 ---
Name: Aragorn
Type (1-Warrior, 2-Mage, 3-Archer): 1
Created: Warrior Aragorn (HP:120, ATK:25, DEF:10, SPD:50)
```

---

## Статистика

После турнира выводится сводка по каждому герою:

```
Tournament statistics:
Aragorn : crits 5, heals 0, precise shots 0
Gandalf : crits 0, heals 3, precise shots 0
Legolas : crits 0, heals 0, precise shots 2
```

---

## Сборка и тесты

```bash
# Запустить тесты
./gradlew test

# Собрать дистрибутив
./gradlew installDist

# Запустить собранный дистрибутив
./build/install/Heroes/bin/Heroes
```

---

## Структура проекта

```
src/main/java/com/tournament/
├── Main.java                  # Точка входа
├── model/                     # Герои, статы, способности
├── battle/                    # Логика боя и порядок ходов
├── tournament/                # Турнирная сетка
├── ui/                        # Ввод/вывод в консоль
└── util/                      # Сбор статистики
```
