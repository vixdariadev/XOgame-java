# Хрестики-нулики (консольна гра)

## 1. Вимоги до гри

### 1.1. Загальні правила

- **Мета:** поставити три свої символи підряд по горизонталі, вертикалі або діагоналі.
- **Гравці:** 1 Гравець (Людина) проти 1 Комп'ютера.
- **Вибір символу:** на початку гри Людина обирає, за кого грати: за хрестик (X) або за нулик (O). Комп'ютер грає за інший символ.
- **Перемога:** Гравець виграє, якщо він першим склав лінію з трьох своїх символів.
- **Поразка:** Гравець програє, якщо лінію з трьох своїх символів першим склав Комп'ютер.
- **Нічия (Draw):** якщо всі 9 клітинок заповнені, а жодної виграшної лінії немає.

### 1.2. Ігрові сутності

- **Поле:** квадрат 3x3, 9 клітинок, пронумерованих від 1 до 9:
- **Символи:** `X`, `O` та порожня клітинка (`EMPTY`).
- **Виграшні лінії:** 8 ліній (3 рядки, 3 стовпці, 2 діагоналі).
- **Статус гри:** гра триває, виграв X, виграв O або нічия.

### 1.3. Ігровий процес

1. Гра починається. Людина обирає символ: X або O (регістр не важливий, при некоректному вводі вибір просять повторити).
2. Показується порожнє поле.
3. Першим завжди ходить той, хто грає за X (Людина або Комп'ютер).
4. **Хід Гравця:**
   - Гравець бачить поточне поле.
   - Гравець вводить номер вільної клітинки (1-9).
   - Якщо введено не число, число поза діапазоном або зайняту клітинку, програма повідомляє про помилку і просить ввести хід ще раз.
5. **Хід Комп'ютера:**
   - Комп'ютер обирає випадкову вільну клітинку.
   - Розумної стратегії в базовій версії немає.
6. Після кожного ходу поле показується знову й перевіряється, чи гра закінчилась.
7. Ходи чергуються, доки хтось не виграє або не настане нічия.
8. **Визначення результату:** програма виводить, хто переміг, або повідомляє про нічию.

### 1.4. Поза скоупом (Scope)

У цій простій імплементації **ВІДСУТНІ**:

- Гра двох людей, та комп'ютера проти комп'ютера.
- Вибір, хто ходить першим (першим завжди ходить X).
- Поле іншого розміру (4x4, 5x5).
- Рахунок між кількома партіями.

## 2. Дизайн системи (проєктування)

Система буде побудована на принципах SOLID та інверсії залежностей (DIP), щоб розділити відповідальності та забезпечити гнучкість.

### 2.1. Архітектурні принципи

- **SRP (Single Responsibility):** логіка розділена на компоненти: `Board` (зберігає стан поля), `GameRules` (перевіряє ходи та визначає результат), `Player` (приймає рішення про хід), `GameInput` (зчитує введення), `GameDisplay` (виводить інформацію), `GameController` (керує грою).
- **DIP (Dependency Inversion):** `GameController` (високорівневий модуль) не залежатиме від конкретного способу введення чи виведення (`ConsoleGameInput`, `ConsoleGameDisplay`), а працюватиме через абстракції (`GameInput`, `GameDisplay`, `Player`, `GameRules`). Завдяки інтерфейсу `GameInput` логіка гри не прив'язана до консолі: у майбутньому джерело вибору символу (`readMark()`) та номеру клітинки (`readCell()`) можна легко замінити на отримання команд із месенджера чи іншого інтерфейсу без зміни коду гри.

### 2.2. Компоненти (інтерфейси та класи)

- `model.Mark` (enum): символ у клітинці: `X`, `O`, `EMPTY`.
- `model.GameStatus` (enum): стан гри: `IN_PROGRESS`, `X_WON`, `O_WON`, `DRAW`.
- `model.Board`: клас, що зберігає 9 клітинок (`Mark[]`).
  - `getMark(int cell)`: повертає символ у клітинці.
  - `setMark(int cell, Mark mark)`: ставить символ.
  - `isFull()`: чи заповнене все поле.
- **`interfaces.Player`**: інтерфейс для гравця.
  - `getMove(Board board, Mark mark)`: повертає номер клітинки (1-9), яку обрав гравець.
- `service.HumanPlayer` (implements `Player`): реалізація, що бере хід від користувача через `GameInput`.
- `service.RandomComputerPlayer` (implements `Player`): реалізація AI, що обирає випадкову вільну клітинку.
- **`interfaces.GameRules`**: інтерфейс для правил.
  - `isValidMove(Board board, int cell)`: чи можна поставити символ у клітинку.
  - `getStatus(Board board)`: визначає, чи гра триває, хто виграв або нічия.
- `service.StandardGameRules` (implements `GameRules`): конкретна реалізація правил (перевірка 8 виграшних ліній).
- **`interfaces.GameInput`**: інтерфейс-абстракція джерела даних від користувача (дозволяє отримувати вибір символу та хід із консолі, месенджера тощо).
  - `readMark()`: зчитує вибір символу (X або O).
  - `readCell()`: зчитує номер клітинки.
- `service.ConsoleGameInput` (implements `GameInput`): конкретна реалізація, що зчитує вибір символу та хід із консолі.
- **`interfaces.GameDisplay`**: інтерфейс для виведення.
  - `showWelcome()`, `showBoard(Board board)`, `showMessage(String message)`, `showResult(GameStatus status, Mark humanMark)`: за символом людини визначає, чи це перемога, поразка чи нічия.
- `service.ConsoleGameDisplay` (implements `GameDisplay`): реалізація, що пише в консоль.
- `GameController`: головний клас, що керує грою. Отримує всі залежності (`Player` людини, `Player` комп'ютера, `GameRules`, `GameDisplay`, `GameInput`, `Board`) через конструктор. На початку `playGame()` питає в людини символ, призначає комп'ютеру інший і дає першу чергу тому, хто грає за X. Гравці символ не зберігають: він передається в `getMove(board, mark)`.
- `Main`: створює конкретні об'єкти та передає їх у `GameController`.

## Персональне розширення (Етап 3): Режим «Комп'ютер проти Комп'ютера»

### Нові вимоги
Додано можливість вибору режиму гри в консолі перед початком партії:
1. **Людина проти Комп'ютера** (`HumanPlayer` vs `RandomComputerPlayer`)
2. **Комп'ютер проти Комп'ютера** (`RandomComputerPlayer` vs `RandomComputerPlayer`)

### Зміни в архітектурі (дотримання OCP та DIP)
* **`Main.java`**: додано консольне меню вибору режиму гри (`Scanner`), яке залежно від вибору користувача підключає першим гравцем або `HumanPlayer`, або другий екземпляр `RandomComputerPlayer`.
* **`ConsoleGameDisplay.java`**: оновлено метод `showResult(...)` для коректного відображення переможця (`X` або `O`) в обох режимах гри.
* **`GameController.java` залишився без змін**: оскільки контролер працює виключно через інтерфейс `Player` (принцип DIP), підміна гравця на другого комп'ютерного бота не потребувала модифікації бізнес-логіки контролера (принцип OCP).
* **Тести (`GameLogicTest.java`)**: додано 2 нові JUnit-тести для перевірки коректності ходів та повного завершення партії між двома комп'ютерними гравцями.
* 
### 2.3. UML-діаграма (спрощена)

```mermaid
classDiagram
    class Main {
        +main()$
    }

    class GameController {
        -Player human
        -Player computer
        -GameRules rules
        -GameDisplay display
        -GameInput input
        -Board board
        +GameController(Player, Player, GameRules, GameDisplay, GameInput, Board)
        +playGame()
    }

    class Board {
        -Mark[] cells
        +getMark(int) Mark
        +setMark(int, Mark)
        +isFull() boolean
    }

    class Mark {
        <<enumeration>>
        X
        O
        EMPTY
    }

    class GameStatus {
        <<enumeration>>
        IN_PROGRESS
        X_WON
        O_WON
        DRAW
    }

    class Player {
        <<interface>>
        +getMove(Board, Mark) int
    }

    class GameRules {
        <<interface>>
        +isValidMove(Board, int) boolean
        +getStatus(Board) GameStatus
    }

    class GameInput {
        <<interface>>
        +readMark() Mark
        +readCell() int
    }

    class GameDisplay {
        <<interface>>
        +showWelcome()
        +showBoard(Board)
        +showMessage(String)
        +showResult(GameStatus, Mark)
    }

    class HumanPlayer {
        -GameInput input
        +getMove(Board, Mark) int
    }

    class RandomComputerPlayer {
        +getMove(Board, Mark) int
    }

    class StandardGameRules {
        +isValidMove(Board, int) boolean
        +getStatus(Board) GameStatus
    }

    class ConsoleGameInput {
        +readMark() Mark
        +readCell() int
    }

    class ConsoleGameDisplay {
        +showWelcome()
        +showBoard(Board)
        +showMessage(String)
        +showResult(GameStatus, Mark)
    }

    Main ..> GameController : creates
    Main ..> Board : creates
    Main ..> HumanPlayer : creates
    Main ..> RandomComputerPlayer : creates
    Main ..> StandardGameRules : creates
    Main ..> ConsoleGameInput : creates
    Main ..> ConsoleGameDisplay : creates

    GameController --> Player : uses
    GameController --> GameRules : uses
    GameController --> GameDisplay : uses
    GameController --> GameInput : uses
    GameController --> Board : uses

    HumanPlayer --> GameInput : uses
    Board --> Mark : contains
    GameRules ..> GameStatus : returns

    HumanPlayer ..|> Player : implements
    RandomComputerPlayer ..|> Player : implements
    StandardGameRules ..|> GameRules : implements
    ConsoleGameInput ..|> GameInput : implements
    ConsoleGameDisplay ..|> GameDisplay : implements
```

