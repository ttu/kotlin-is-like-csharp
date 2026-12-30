data class Customer(val id: Long, val name: String)

val customer = Customer(1, "Sachin")

// copy() returns a new object, the original doesn't change
val updated = customer.copy(id = 2)

println(customer) // Customer(id=1, name=Sachin)
println(updated) // Customer(id=2, name=Sachin)
