(string City, int High, int Low, double RainChance) FetchForecast() =>
    ("Helsinki", 21, 13, 0.4);

var forecast = FetchForecast();
Console.WriteLine(forecast.City);

var (city, high, low, rainChance) = FetchForecast();
