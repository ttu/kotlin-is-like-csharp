// C# 9 records
public record Customer(int Id, string Name);

var customer = new Customer(1, "Sachin");

// with returns a new object, the original doesn't change
var updated = customer with { Id = 2 };

Console.WriteLine(customer); // Customer { Id = 1, Name = Sachin }
Console.WriteLine(updated); // Customer { Id = 2, Name = Sachin }
