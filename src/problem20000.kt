fun problem25083(){
    print("         ,r'\"7\n" +
            "r`-_   ,'  ,/\n" +
            " \\. \". L_r'\n" +
            "   `~\\/\n" +
            "      |\n" +
            "      |")
}

fun problem25304() {
    var total = readln().toInt()
    repeat(readln().toInt()) {
        val (a, b) = readln().split(" ").map { it.toInt() }
        total -= a * b
    }
    println(if (total == 0) "Yes" else "No")
}

fun problem25314(){
    repeat((readln().toInt())/4){
        print("long ")
    }
    print("int")
}

fun problem27866(){
    readln().run{
        println(this[readln().toInt()-1])
    }
}