fun problem25083() {
    print("         ,r'\"7\n" +
            "r`-_   ,'  ,/\n" +
            " \\. \". L_r'\n" +
            "   `~\\/\n" +
            "      |\n" +
            "      |")
}

fun problem25206() {
    var totalScore = 0.0
    var totalcredit = 0.0

    while (true) {
        val input = readlnOrNull()?.split(" ") ?: break
        val credit = input[1].toDouble()
        val grade = input[2]

        if (grade == "P") continue

        val score = when (grade) {
            "A+" -> 4.5
            "A0" -> 4.0
            "B+" -> 3.5
            "B0" -> 3.0
            "C+" -> 2.5
            "C0" -> 2.0
            "D+" -> 1.5
            "D0" -> 1.0
            "F"  -> 0.0
            else -> 0.0
        }

        totalScore +=  credit * score
        totalcredit += credit
    }

    println(totalScore / totalcredit)
}


fun problem25304() {
    var total = readln().toInt()
    repeat(readln().toInt()) {
        val (a, b) = readln().split(" ").map { it.toInt() }
        total -= a * b
    }
    println(if (total == 0) "Yes" else "No")
}

fun problem25314() {
    repeat((readln().toInt()) / 4) {
        print("long ")
    }
    print("int")
}

fun problem27866() {
    readln().run {
        println(this[readln().toInt() - 1])
    }
}