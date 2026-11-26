fun factorielle(n: Int): Long {
    var resultat: Long = 1
    for (i in 1..n) {
        resultat *= i
    }
    return resultat
}

fun main() {
    val n = 5
    val res = factorielle(n)
    println("$n! = $res")

    // Vérification manuelle : 5! = 5 * 4 * 3 * 2 * 1 = 120
    val verification = 5 * 4 * 3 * 2 * 1
    println("Vérification (5 * 4 * 3 * 2 * 1) = $verification")
    println("Algorithme correct ? ${res == verification.toLong()}")
}