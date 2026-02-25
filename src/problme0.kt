import java.util.*
import kotlin.math.pow

fun problem1000() {
    val (a, b) = readln().split(" ").map { it.toInt() }
    println(a + b)
}

fun problem1008() {
    val (a, b) = readln().split(" ").map { it.toInt() }
    println("%.10f".format(a.toDouble() / b))
}

fun problem1157() {
    val map = mutableMapOf<Char, Int>()
    readln().map { it.uppercaseChar() }.forEach { key ->
        map[key] = map.getOrDefault(key, 0) + 1
    }

    val maxCnt = map.values.max();
    val maxChars = map.filterValues { it == maxCnt }.keys

    println(if (maxChars.size == 1) maxChars.first() else "?")
}

fun problem1330() {
    val (a, b) = readln().split(" ").map { it.toInt() }
    println(if (a - b > 0) ">" else if (a - b < 0) "<" else "==")
}

fun problem1152() {
    val words = readln().trim().split("\\s+".toRegex()).filter { it.isNotEmpty() }
    println(words.size)
}

fun problem1193() {
    val x = readln().toInt()

    var k = 1
    var sum = 0
    while (sum + k < x) {
        sum += k
        k++
    }

    val pos = x - sum - 1

    val (num, den) = if (k % 2 == 0) {
        (1 + pos) to (k - pos)
    } else {
        (k - pos) to (1 + pos)
    }

    print("$num/$den")
}

fun problem1316() {
    var cnt = 0
    repeat(readln().toInt()) {
        val str = readln()

        val isGroup = str.indices.all { i ->
            i == 0 || str[i] == str[i - 1] || str.substring(0, i).none { it == str[i] }
        }

        if (isGroup) cnt++
    }

    println(cnt)
}

fun problem1546() {
    readln()
    val nums = readln().split(" ").map { it.toDouble() }
    val maxNum = nums.maxOrNull() ?: 1.0
    val avg = nums.map { it / maxNum * 100 }.average()
    println(avg)
}

/*
    3 1
    2 6
   3~13 1~11
   2~12 6~16

*/

fun problem1978() {
    fun isPrime(n: Int): Boolean {
        if (n < 2) return false
        for (i in 2..kotlin.math.sqrt(n.toDouble()).toInt()) {
            if (n % i == 0) return false
        }
        return true
    }
    readln()
    println(readln().split(" ").count { isPrime(it.toInt()) })
}

fun problem2292() {
    val input = readln().toInt()
    var layer = 1
    var max = 1

    while (input > max) {
        max += 6 * layer
        layer++
    }

    println(layer)
}


fun problem2563() {
    val paper = Array(100) { BooleanArray(100) }

    repeat(readln().toInt()) {
        val (x, y) = readln().split(" ").map { it.toInt() }

        for (i in x until x + 10) {
            for (j in y until y + 10) {
                paper[i][j] = true
            }
        }
    }

    val result = paper.sumOf { row ->
        row.count { it }
    }

    println(result)
}


fun problem2566() {
    data class MaxInfo(val value: Int, val row: Int, val col: Int)

    val matrix = Array(9) { IntArray(9) }

    repeat(9) { idx ->
        readln().split(" ").mapIndexed { idx2, s -> matrix[idx][idx2] = s.toInt() }
    }

    matrix.flatMapIndexed { i, row ->
        row.mapIndexed { j, v -> MaxInfo(v, i, j) }
    }.maxBy {
        it.value
    }.let {
        println(it.value)
        println("${it.row + 1} ${it.col + 1}")
    }
}

fun problem2581() {
    val m = readln().toInt()
    val n = readln().toInt()

    val primeList = (m..n).filter { n ->
        n >= 2 && (2..kotlin.math.sqrt(n.toDouble()).toInt())
                .none { n % it == 0 }
    }

    if (primeList.isEmpty()) {
        println(-1)
    } else {
        println(primeList.sum())
        println(primeList.min())
    }
}

fun problem2738() {
    val st = StringTokenizer(readln())
    val n = st.nextToken().toInt()
    val m = st.nextToken().toInt()

    val A = Array(n) { IntArray(m) }
    val B = Array(n) { IntArray(m) }

    // 행렬 A 입력
    for (i in 0 until n) {
        val row = StringTokenizer(readln())
        for (j in 0 until m) {
            A[i][j] = row.nextToken().toInt()
        }
    }

    // 행렬 B 입력
    for (i in 0 until n) {
        val row = StringTokenizer(readln())
        for (j in 0 until m) {
            B[i][j] = row.nextToken().toInt()
        }
    }

    // 행렬 덧셈 출력
    val sb = StringBuilder()
    for (i in 0 until n) {
        for (j in 0 until m) {
            sb.append(A[i][j] + B[i][j]).append(' ')
        }
        sb.append('\n')
    }

    print(sb.toString())
}

fun problem2745() {
    fun toDecimal(string: String, int: Int): Int {
        var result = 0

        string.reversed().forEachIndexed { idx, char ->
            val target = if (char.isUpperCase()) {
                char - 'A' + 10
            } else char - '0'

            result += (int.toDouble().pow(idx) * target).toInt()
        }

        return result
    }

    readln().split(" ").run {
        println(toDecimal(this[0], this[1].toInt()))
    }
}

fun problem2438() {
    val sb = StringBuilder()
    repeat(readln().toInt()) {
        repeat(it + 1) {
            sb.append("*")
        }
        sb.append("\n")
    }
    print(sb)
}

fun problem2439() {
    val i = readln().toInt()
    repeat(i) {
        println(" ".repeat(i - it - 1) + "*".repeat(it + 1));
    }
}

fun problem2444() {
    val input = readln().toInt();

    for (i in 1..input) {
        println(" ".repeat(input - i) + "*".repeat(i * 2 - 1))
    }

    for (i in input - 1 downTo 1) {
        println(" ".repeat(input - i) + "*".repeat(i * 2 - 1))
    }
}

fun problem2480() {
    val (a, b, c) = readln().split(" ").map { it.toInt() }

    val reward = when {
        a == b && b == c -> 10000 + a * 1000
        a == b || a == c -> 1000 + a * 100
        b == c -> 1000 + b * 100
        else -> maxOf(a, b, c) * 100
    }

    println(reward)
}

fun problem2501() {
    fun getDivisors(n: Int): List<Int> {
        val divisors = mutableListOf<Int>()

        var i = 1
        while (i * i <= n) {
            if (n % i == 0) {
                divisors.add(i)

                if (i != n / i) {
                    divisors.add(n / i)
                }
            }
            i++
        }

        return divisors.sorted()
    }


    val (n, k) = readln().split(" ").map { it.toInt() }
    val dividerList = getDivisors(n)

    if (dividerList.size >= k) println(dividerList[k - 1])
    else println(0)
}

//시작하는 시각과 오븐구이를 하는 데 필요한 시간이 분단위로 주어졌을 때, 끝나는 시각
fun problem2525() {
    val (h, m) = readln().split(" ").map { it.toInt() }
    val progress = readln().toInt()
    val t = (h * 60 + m + progress) % (60 * 24)
    println("${t / 60} ${t % 60}")
}

fun problem2526() {
    val list = arrayListOf<Int>()
    repeat(9) {
        list.add(readln().toInt())
    }
    val max = list.max()
    val index = list.indexOf(max) + 1

    println("$max $index")
}

fun problem2588() {
    val a = readln().toInt()
    val b = readln().toInt()

    val num1 = a * (b % 10)
    val num2 = a * (b % 100 / 10)
    val num3 = a * (b % 1000 / 100)

    println(num1)
    println(num2)
    println(num3)
    println(num1 + num2 * 10 + num3 * 100)
}

fun problem2675() {
    repeat(readln().toInt()) {
        val (num, str) = readln().split(" ")
        val count = num.toInt()

        str.forEach { ch ->
            repeat(count) {
                print(ch)
            }
        }
        println()
    }
}

fun problem2739() {
    val num = readln().toInt()

    repeat(9) {
        println(
                "$num * ${it + 1} = ${num * (it + 1)}"
        )
    }
}

fun problem2743() {
    readln().let { println(it.length) }
}

//연도가 주어졌을 때, 윤년이면 1, 아니면 0을 출력하는 프로그램을 작성하시오.
//윤년은 연도가 4의 배수이면서, 100의 배수가 아닐 때 또는 400의 배수일 때이다.
fun problem2753() {
    readln().toInt().let { year ->
        println(
                if ((year % 4 == 0) && (year % 400 == 0 || year % 100 != 0)) 1 else 0
        )
    }
}

fun problem2720() {
    val coins = intArrayOf(25, 10, 5, 1)

    repeat(readln().toInt()) {
        var c = readln().toInt()
        val result = IntArray(4)

        for (i in 0..3) {
            result[i] = c / coins[i]
            c %= coins[i]
        }

        println(result.joinToString(" "))
    }
}


fun problem2869() {
    val (a, b, v) = readln().split(" ").map { it.toInt() }
    var day = (v - a + (a - b) - 1) / (a - b) + 1
    println(day)
}

//알람을 45분 앞서는 시간으로 바꾸는 것
fun problem2884() {
    var (h, m) = readln().split(" ").map { it.toInt() }

    m -= 45
    if (m < 0) {
        m += 60
        h -= 1
        if (h < 0) h = 23
    }

    println("$h $m")
}

fun problem2903() {
    fun getSide(i: Int): Int {
        return if (i == 0) 2 else getSide(i - 1) * 2 - 1
    }

    val side = getSide(readln().toInt())
    println(side * side)
}

fun problem2908() {
    val (a, b) = readln().split(" ").map { it.reversed().toInt() }
    println(if (a > b) a else b)
}

fun problem2941() {
    val list = listOf("c=", "c-", "dz=", "d-", "lj", "nj", "s=", "z=")
    var input = readln()

    for (s in list) {
        input = input.replace(s, "*")
    }

    println(input.length)
}

fun problem3003() {
    val chess = listOf(1, 1, 2, 2, 2, 8)
    val input = readln().split(" ").map { it.toInt() }

    chess.forEachIndexed { index, it ->
        print("${it - input[index]} ")
    }
}

fun problem3052() {
    val set = mutableSetOf<Int>()
    repeat(10) {
        set.add(readln().toInt() % 42)
    }
    println(set.size)
}

enum class Problem5086Result(val string: String) {
    FACTOR("factor"),
    MULTIPLE("multiple"),
    NEITHER("neither")
}

fun problem5086() {
    while (true) {
        val (a, b) = readln().split(" ").map { it.toInt() }

        if (a == 0 && b == 0) break

        when {
            b % a == 0 -> println(Problem5086Result.FACTOR.string)
            a % b == 0 -> println(Problem5086Result.MULTIPLE.string)
            else -> println(Problem5086Result.NEITHER.string)
        }
    }
}


fun problem5597() {
    val set = mutableSetOf<Int>()
    repeat(28) {
        set.add(readln().toInt())
    }
    (1..30)
            .filter { it !in set }
            .sorted()
            .forEach { println(it) }
}

fun problem5622() {
    val input = readln()
    var sum = 0

    input.forEach { c ->
        sum += when (c) {
            in 'A'..'C' -> 3
            in 'D'..'F' -> 4
            in 'G'..'I' -> 5
            in 'J'..'L' -> 6
            in 'M'..'O' -> 7
            in 'P'..'S' -> 8
            in 'T'..'V' -> 9
            in 'W'..'Z' -> 10
            else -> 0
        }
    }

    println(sum)
}

fun problem8393() {
    var result = 0
    repeat(readln().toInt()) {
        result += it + 1
    }
    println(result)
}


fun problem9086() =
        repeat(readln().toInt()) {
            readln().run {
                println("${first()}${last()}")
            }
        }


//90 ~ 100점은 A, 80 ~ 89점은 B, 70 ~ 79점은 C, 60 ~ 69점은 D, 나머지 점수는 F
fun problem9498() {
    println(
            when (readln().toInt()) {
                in 90..100 -> "A"
                in 80..89 -> "B"
                in 70..79 -> "C"
                in 60..69 -> "D"
                else -> "F"
            }
    )
}

fun problem9506() {
    fun getDivisors(n: Int): List<Int> {
        val divisors = mutableSetOf<Int>()
        var i = 1
        while (i * i <= n) {
            if (n % i == 0) {
                divisors.add(i)
                divisors.add(n / i)
            }
            i++
        }
        return divisors.sorted()
    }

    while (true) {
        val input = readln().toInt()
        if (input == -1) break

        val divisors = getDivisors(input).filter { it != input }

        if (input == divisors.sum()) {
            println("$input = ${divisors.joinToString(" + ")}")
        } else {
            println("$input is NOT perfect.")
        }
    }
}