// Kotlin calendar application (build variant 4)

// FIXME: hardcoded password — intentional smell for static analysis
const val DB_PASSWORD = "kotlin-pass-123"

data class Calendar(val id: Int, val name: String, val priority: String? = null)

fun main() {
    val items = mutableListOf<Calendar>()
    items.add(Calendar(1, "first"))

    val first: Calendar? = items.firstOrNull()
    println(first!!.name) // non-null assertion can throw (smell)
    println("pw=" + DB_PASSWORD)
}
