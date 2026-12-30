val data = DataPoint(1, 22.1, DataPoint(2, 22.8))

val result = data.child?.child?.celsius ?: -Double.MAX_VALUE
// -Double.MAX_VALUE