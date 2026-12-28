package droidmony

/** The phone's picture stays inside Android's gesture areas. Values are physical pixels. */
object Viewport {
    data class Edges(val left: Int, val top: Int, val right: Int, val bottom: Int)

    /** Keep the display centred; the space beyond each edge is left to Android. */
    @JvmStatic fun safe(gestures: Edges, cutout: Edges, density: Float): Edges {
        fun dp(n: Int) = (n * density.coerceAtLeast(1f) + .5f).toInt()
        val side = maxOf(dp(24), gestures.left + dp(8), gestures.right + dp(8), cutout.left + dp(8), cutout.right + dp(8))
        val end = maxOf(dp(20), gestures.bottom + dp(8), cutout.top + dp(8), cutout.bottom + dp(8))
        return Edges(side, end, side, end)
    }
}
