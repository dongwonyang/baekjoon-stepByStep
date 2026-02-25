import java.io.BufferedReader
import java.io.InputStreamReader
import kotlin.math.pow

fun problem10171() {
    println(
            "\\    /\\\n" +
                    " )  ( ')\n" +
                    "(  /  )\n" +
                    " \\(__)|"
    )
}

fun problme10172() {
    println("|\\_/|\n" +
            "|q p|   /}\n" +
            "( 0 )\"\"\"\\\n" +
            "|\"^\"`    |\n" +
            "||_/=\\\\__|")
}

@OptIn(ExperimentalStdlibApi::class)
fun problem10798() {
    val input = Array(5) {
        readln().let {
            it to it.length
        }
    }
    val resultString = StringBuilder()

    repeat(input.maxOf { it.second }) { index ->
        repeat(5) { num ->
            val target = input[num]
            if (index < target.second) {
                resultString.append(target.first[index])
            }
        }
    }

    println(resultString)

    //숏코딩
//    List(5) { readln() }.also { l ->
//        (0..<l.map { it.length }.max()).forEach {
//            for (i in 0..4) {
//                print(l[i].getOrNull(it) ?: "")
//            }
//        }
//    }
}

fun problem10430() {
    val (a, b, c) = readln().split(" ").map { it.toInt() }

    println((a + b) % c)
    println((a % c + b % c) % c)
    println(a * b % c)
    println(a % c * (b % c) % c)
}

fun problem10807() {
    val num = readln().toInt()
    val list = readln().split(" ").map { it.toInt() }.subList(0, num - 1)
    val target = readln().toInt()
    println(list.count { it == target })
}

fun problem10818() {
    readln().toInt()
    readln().split(" ").map { it.toInt() }.apply {
        println("${min()} ${max()}")
    }
}

fun problem10810() {
    fun readToIntList(): List<Int> {
        return readln().split(" ").map { it.toInt() }
    }

    val (n, m) = readToIntList()
    val basket = MutableList(n) { 0 }

    repeat(m) {
        readToIntList().let {
            for (i in it[0]..it[1]) {
                basket[i - 1] = it[2]
            }
        }
    }

    println(basket.joinToString(" "))
}

fun problem10811() {
    fun readToIntList(): List<Int> {
        return readln().split(" ").map { it.toInt() }
    }

    val (size, repeat) = readToIntList()
    val basket = MutableList(size) { it + 1 }

    repeat(repeat) {
        var (left, right) = readToIntList()
        left--
        right--

        while (left < right) {
            basket[left] = basket[right].also { basket[right] = basket[left] }
            left++
            right--
        }
    }

    println(basket.joinToString(" "))
}

fun problem10809() {
    readln().let {
        for (c in 'a'..'z') {
            print("${it.indexOf(c)} ")
        }
    }
}

fun problem10813() {
    fun readToIntList(): List<Int> {
        return readln().split(" ").map { it.toInt() }
    }

    val (n, m) = readToIntList()
    val basket = MutableList(n) { it + 1 }

    repeat(m) {
        val (a, b) = readToIntList()
        var temp = 0;

        temp = basket[a - 1]
        basket[a - 1] = basket[b - 1]
        basket[b - 1] = temp
    }

    println(basket.joinToString(" "))
}

fun problem10869() {
    val (a, b) = readln().split(" ").map { it.toInt() }
    println(
            listOf(
                    a + b,
                    a - b,
                    a * b,
                    a / b,
                    a % b
            ).joinToString("\n")
    )
}

fun problem10871() {
    val (a, x) = readln().split(" ").map { it.toInt() }
    readln().split(" ").map { it.toInt() }.subList(0, a).filter { it < x }.forEach { print("$it ") }
}

fun problem10926() {
    val id = readln()

    println("$id??!")
}

fun problem10950() {
    repeat(readln().toInt()) {
        readln().split(" ").map { it.toInt() }.let {
            println(it.sum())
        }
    }
}

fun problem10951() {
    while (true) {
        val result = readlnOrNull()?.split(" ")?.map { it.toInt() }?.sum() ?: break
        println(result)
    }
}

fun problem10952() {
    while (true) {
        val nums = readln().split(" ").map { it.toInt() }
        if (nums.all { it == 0 }) break
        println(nums.sum())
    }
}

fun problem10988() {
    val str = readln()

    println(if (str == str.reversed()) 1 else 0)
}

fun problem11005() {
    readln().split(" ").let {
        val sb = StringBuilder()
        val unit = it[1].toInt()

        var decimal = it[0].toInt()
        while(decimal > 0){
            val temp = decimal % unit

            val ch = if (temp < 10) {
                '0' + temp
            } else {
                'A' + (temp - 10)
            }

            sb.append(ch)
            decimal /= unit
        }

        println(sb.reversed())
    }
}

fun problem11021() {
    val sb = StringBuilder()

    repeat(readln().toInt()) {
        sb.append("Case #${it + 1}: ${readln().split(" ").map { it.toInt() }.sum()}\n")
    }
    print(sb)
}

fun problem11022() {
    val sb = StringBuilder()

    repeat(readln().toInt()) {
        val (a, b) = readln().split(" ").map { it.toInt() }
        sb.append("Case #${it + 1}: $a + $b = ${a + b}\n")
    }
    print(sb)
}

fun problem11382() {
    val (a, b, c) = readln().split(" ").map { it.toLong() }
    println(a + b + c)
}

fun problem11654() {
    println(readln().first().code)
}

fun problem11718() {
    while (true) {
        val line = readlnOrNull() ?: break
        println(line)
    }
}

fun problem11653() {
    var n = readln().toInt()

    for (i in 2..kotlin.math.sqrt(n.toDouble()).toInt()) {
        while (n % i == 0) {
            println(i)
            n /= i
        }
    }

    if (n > 1) {
        println(n)
    }
}


fun problem11720() {
    readln()
    println(readln().sumOf { it.digitToInt() })
}

fun problem14681() {
    val nums = List(2) { readln().toInt() }

    println(when {
        nums[0] > 0 && nums[1] > 0 -> 1
        nums[0] < 0 && nums[1] > 0 -> 2
        nums[0] < 0 && nums[1] < 0 -> 3
        nums[0] > 0 && nums[1] < 0 -> 4
        else -> ""
    })
}

fun problem15552() {
    val br = BufferedReader(InputStreamReader(System.`in`))
    val sb = StringBuilder()

    repeat(br.readLine().toInt()) {
        val (a, b) = br.readLine().split(" ").map { it.toInt() }
        sb.append(a + b).append('\n')
    }
    print(sb)
}

fun problem18108() {
    val a = readln().toInt()

    println("${a - 543}")
}
