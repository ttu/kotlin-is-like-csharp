// Unsafe (throw exception)
val circle: Circle = shape as Circle

// Unsafe, but allows null
val circle: Circle? = shape as Circle?

// Safe (return null)
val circle: Circle? = shape as? Circle