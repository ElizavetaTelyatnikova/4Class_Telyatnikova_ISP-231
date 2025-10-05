import kotlin.random.Random
fun main() {
    //1
    greetPlayer()
    greetPlayer()
    //2
    showChatMessage(text = "Привет, рыцарь!")
    showChatMessage(text = "Враг приближается!")
    showPlayerStats(name = "Aragorn", health = 100)
    showPlayerStats(name = "Legolas", health = 85)
    //3
    createCharacter(name = "Араrорн", level = 10, classType = "Рыцарь")
    createCharacter(name = "Леголас", level = 5)
    createCharacter(name = "Гэндальф")
    //4
    createItem(name = "Меч", price = 50)
    createItem(price = 200, name = "Зелье")
    createItem(name = "Посох", isMagic = true, price = 150)
    //5
    val sword = mutableListOf("Меч")
    upgradeWeapon(weapon = sword)
    println(sword)
    //6
    val damage = calculateDamage(baseDamage = 50, multiplier = 1.5)
    println("Нанесён урон: $damage HP")
    //7
    showWarning("Низкий уровень здоровья!")
    //8
    println(isPlayerAlive(health = 10))
    println(isPlayerAlive(health = 0))
    //9
    val a = sum(a = 1, b = 2)
    val b = sum(a = 1.5, b = 2.5)
    val c = sum(a = 1, b = 2, c = 3)
    val d = sum(a = 2, b = 1.5)
    val e = sum(a = 1.5, b = 2)
    attack()
    attack(enemy = "Гоблин")
    attack(enemy = "Дракон", damage = 50)
    attacka(target = "Орк")
    attackaa(targetId = 1001)
    usePotion(name = "Лечебное", power = 50)
    usePotion1(power = 30, name = "Магическое")
    //10
    greet("Игрок")
    val sum = fun(x: Int, y: Int): Int = x + y
    println(sum(10,15))
    val sum1 = fun(x: Int, y: Int): Int { return x + y}
    println(sum1(10, 15))
    //11
    val hello: () -> Unit = { println("Hello Kotlin") }
    hello()
    hello()
    attack("Гоблин")
    println("Урон: ${calculateDamage(10, 1.5)}")
    //12
    applyEffect { it + 20 }
    applyEffect { it - 50 }
    onEvent(eventType = "Дождь") {
        println("Игрок получает эффект 'Мокрый'")
    }
    //13
    val kills = createCounter()
    println(kills())
    println(kills())
    //14
    val board = Array(3) { Array(3) { ' ' } }
    var currentPlayer = 'X' // Человек — X
    var moves = 0
    println("Крестики-нолики: Ты (X) против Компьютера (O)")
    printBoard(board)
    while (true) {
        if (currentPlayer == 'X') {
            println("Твой ход! Введите строку и столбец (0, 1 или 2):")
            val row = readln().toInt()
            val col = readln().toInt()
            if (row !in 0..2 || col !in 0..2) {
                println("Неверные координаты. Повторите попытку.")
                continue
            }
            if (board[row][col] != ' ') {
                println("Ячейка уже занята. Попробуй снова.")
                continue
            }
            board[row][col] = currentPlayer
        } else {
            println("Ход компьютера:")
            val (row, col) = getComputerMove(board)
            println("Компьютер выбрал: $row $col")
            board[row][col] = currentPlayer
        }
        moves++
        printBoard(board)
        if (checkWin(board, currentPlayer)) {
            println(
                if (currentPlayer == 'X') "Ты победил!" else
                    "Компьютер победил!"
            )
            break
        } else if (moves == 9) {
            println("Ничья!")
            break
        }
        currentPlayer = if (currentPlayer == 'X') 'O' else 'X'
    }
    println("Игра окончена.")
    //15
    val options = arrayOf("Камень", "Бумага", "Ножницы")
    val gameChoice = getGameChoice(optionsParam = options)
    val userChoice = getUserChoice(optionsParam = options)
    printResult(userChoice, gameChoice)
}

fun greetPlayer() {
    println("Добро пожаловать в игру!")
}
fun showChatMessage(text: String) {
    println(text)
}

fun showPlayerStats(name: String, health: Int) {
    println("Игрок: $name | Здоровье: $health HP")
}
fun createCharacter(name: String, level: Int = 1, classType: String = "Новичок") {
    println("Имя: $name | Уровень: $level | Класс: $classType")
}
fun createItem(name: String, price: Int, isMagic: Boolean = false) {
    println("Предмет: $name | Цена: $price${if (isMagic) " (магический)" else ""}")
}
fun upgradeWeapon(weapon: MutableList<String>) {
    weapon.add("Улучшение +1")
}
fun calculateDamage(baseDamage: Int, multiplier: Double): Int {
    return (baseDamage * multiplier).toInt()
}
fun showWarning(message: String): Unit {
    println("ВНИМАНИЕ: $message")
}
fun isPlayerAlive(health: Int): Boolean = health > 0
fun sum(a: Int, b: Int): Int {
    return a + b
}

fun sum(a: Double, b: Double): Double {
    return a + b
}

fun sum(a: Int, b: Int, c: Int): Int {
    return a + b + c
}

fun sum(a: Int, b: Double): Double {
    return a + b
}

fun sum(a: Double, b: Int): Double {
    return a + b
}
fun attack() {
    println("Атака по воздуху!")
}

fun attack(enemy: String) {
    println("Атакован $enemy!")
}

fun attack(enemy: String, damage: Int) {
    println("Атакован $enemy с уроном $damage HP!")
}

fun attacka(target: String) {
    println("Атакован $target!")
}

fun attackaa(targetId: Int) {
    println("Атакован враг с ID $targetId!")
}

fun usePotion(name: String, power: Int) {
    println("Использовано $name (+$power HP)")
}

fun usePotion1(power: Int, name: String) {
    println("Использовано $name (+$power MP)")
}
val greet = fun(name: String) {
    println("Привет, $name!")
}
val attack = { enemy: String -> println("Атакован $enemy!") }
val calculateDamage = { base: Int, multiplier: Double -> (base * multiplier).toInt() }
fun applyEffect(effect: (Int) -> Int) {
    val health = 100
    println("Новое здоровье: ${effect(health)}")
}

fun onEvent(eventType: String, action: (String) -> Unit) {
    println("Событие: $eventType")
    action(eventType)
}
fun createCounter(): () -> Int {
    var count = 0
    return { ++count }
}
fun printBoard(board: Array<Array<Char>>) {
    println("  0 1 2")
    for (i in board.indices) {
        print("$i ")
        println(board[i].joinToString("|") { if (it == ' ') "_" else it.toString() })
    }
    println()
}

fun checkWin(board: Array<Array<Char>>, player: Char): Boolean {
    for (i in 0..2) {
        if (board[i][0] == player && board[i][1] == player &&
            board[i][2] == player
        ) {
            return true
        }
        if (board[0][i] == player && board[1][i] == player &&
            board[2][i] == player
        ) {
            return true
        }
    }
    if (board[0][0] == player && board[1][1] == player &&
        board[2][2] == player
    ) {
        return true
    }
    if (board[0][2] == player && board[1][1] == player &&
        board[2][0] == player
    ) {
        return true
    }
    return false
}

fun getComputerMove(board: Array<Array<Char>>): Pair<Int, Int> {
    val emptyCells = mutableListOf<Pair<Int, Int>>()
    for (i in 0..2) {
        for (j in 0..2) {
            if (board[i][j] == ' ') {
                emptyCells.add(Pair(i, j))
            }
        }
    }
    return emptyCells[Random.nextInt(emptyCells.size)]
}
fun getGameChoice(optionsParam: Array<String>) =
    optionsParam[(Math.random() * optionsParam.size).toInt()]

fun getUserChoice(optionsParam: Array<String>): String {
    var isValidChoice = false
    var userChoice = ""
    while (!isValidChoice) {
        print("Пожалуйста введите одно из следующих значений: ")
        for (item in optionsParam) print(" $item")
        println()
        val userInput = readLine()
        if (userInput != null && userInput in optionsParam) {
            isValidChoice = true
            userChoice = userInput
        }
        if (!isValidChoice) println("Неверный ввод.")
    }
    return userChoice
}

fun printResult(userChoice: String, gameChoice: String) {
    val result: String
    if (userChoice == gameChoice) {
        result = "Ничья!"
    } else if ((userChoice == "Камень" && gameChoice == "Ножницы") ||
        (userChoice == "Бумага" && gameChoice == "Камень") ||
        (userChoice == "Ножницы" && gameChoice == "Бумага")
    ) {
        result = "Вы победили!"
    } else {
        result = "Вы проиграли!"
    }
    println("Ваш выбор $userChoice. Я выбираю $gameChoice. $result")
}