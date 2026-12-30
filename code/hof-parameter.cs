string Transform(string initial, Func&lt;string, string> f) => f(initial);

var result = Transform("hello", x => $"PREFIX_{x.ToUpper()}");
// PREFIX_HELLO