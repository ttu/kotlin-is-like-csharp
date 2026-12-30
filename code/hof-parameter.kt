fun transform(initial: String, f: (String) -> String) = f(initial)

val result = transform("hello", { x -> "PREFIX_${x.uppercase()}" })
// PREFIX_HELLO

// Trailing lambda can be placed outside the parentheses
val result2 = transform("hello") { "PREFIX_${it.uppercase()}" }