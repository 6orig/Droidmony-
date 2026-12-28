import droidmony.Viewport
import kotlin.test.Test
import kotlin.test.assertEquals

class ViewportTest {
    private val none = Viewport.Edges(0, 0, 0, 0)

    @Test fun narrowBorderWithoutSystemGestures() {
        assertEquals(Viewport.Edges(24, 20, 24, 20), Viewport.safe(none, none, 1f))
        assertEquals(Viewport.Edges(72, 60, 72, 60), Viewport.safe(none, none, 3f))
    }

    @Test fun bothBackEdgesAndHomeGestureStayOutside() {
        val gestures = Viewport.Edges(27, 0, 34, 37)
        assertEquals(Viewport.Edges(42, 45, 42, 45), Viewport.safe(gestures, none, 1f))
    }

    @Test fun cutoutIsOutsideThePicture() {
        val cutout = Viewport.Edges(56, 58, 6, 0)
        assertEquals(Viewport.Edges(72, 74, 72, 74), Viewport.safe(none, cutout, 2f))
    }
}
