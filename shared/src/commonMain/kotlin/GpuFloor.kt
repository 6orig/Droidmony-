package droidmony

/** KGSL's minimum GPU frequency request, as a percentage of the phone's *stock* maximum.
 * Only used while a Turnip drawing context has work. This is not an overclock, and the kernel
 * can reject the request or lower the clock for thermal reasons.
 */
object GpuFloor {
    const val DEFAULT = 45
    val choices = listOf(45, 60, 75, 100)

    @JvmStatic fun selected(raw: String): Int = raw.toIntOrNull()?.takeIf { it in choices } ?: DEFAULT
}
