// Kotlin 2.2 supports guard conditions in when
val result = when (item) {
    is Square -> handle(item)
    is Circle if item.radius &lt; 10 -> handleUnder10(item)
    is Circle if item.radius == 20 -> handle20(item)
    is Circle -> handle(item)
    else -> throw Exception("Unknown shape")
}

// Same with if statements
if (item is Square) {
} else if (item is Circle && item.radius &lt; 10) {
} else if (item is Circle && item.radius == 20) {
} else if (item is Circle) {
}