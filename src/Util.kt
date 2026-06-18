fun <T> dedupe(xs: List<T>) = xs.distinct()

fun reverse(s: String) = s.reversed()

fun clamp(v: Int, lo: Int, hi: Int) = maxOf(lo, minOf(hi, v))
