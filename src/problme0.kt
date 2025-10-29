fun problem1000() {
    val (a, b) = readln().split(" ").map { it.toInt() }
    println(a + b)
}

fun problem1008() {
    val (a, b) = readln().split(" ").map { it.toInt() }
    println("%.10f".format(a.toDouble() / b))
}

fun problem1330() {
    val (a, b) = readln().split(" ").map { it.toInt() }
    println(if (a - b > 0) ">" else if (a - b < 0) "<" else "==")
}

fun problem1152() {
    val words = readln().trim().split("\\s+".toRegex()).filter { it.isNotEmpty() }
    println(words.size)
}

fun problem1546() {
    readln()
    val nums = readln().split(" ").map { it.toDouble() }
    val maxNum = nums.maxOrNull() ?: 1.0
    val avg = nums.map { it / maxNum * 100 }.average()
    println(avg)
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

fun problem2908() {
    val (a, b) = readln().split(" ").map { it.reversed().toInt() }
    println(if (a > b) a else b)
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

