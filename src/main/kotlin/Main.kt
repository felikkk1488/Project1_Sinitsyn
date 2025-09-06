fun main() {
    val test = "AAADSSSRRTTHAAAA"
    var count = 1

    for (i in 0 until test.length - 1) {
        if (test[i] == test[i + 1]) {
            count++
        } else {
            print(test[i])
            if (count > 1) print(count)
            count = 1
        }
    }

    print(test.last())
    if (count > 1) print(count)
}