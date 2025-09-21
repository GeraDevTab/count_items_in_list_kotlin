fun main() {
    val items = listOf("a", "b", "a", "c")
    println(items.count {it == "a"})
}