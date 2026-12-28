import droidmony.GpuFloor
import kotlin.test.Test
import kotlin.test.assertEquals

class GpuFloorTest {
    @Test fun stockMaximumIsAvailable() {
        assertEquals(100, GpuFloor.selected("100"))
        assertEquals(75, GpuFloor.selected("75"))
        assertEquals(45, GpuFloor.selected("45"))
    }

    @Test fun invalidOrAboveStockFallsBackToDefault() {
        for (raw in listOf("", "invalid", "0", "1", "101", "120", "-20", "50"))
            assertEquals(GpuFloor.DEFAULT, GpuFloor.selected(raw), raw)
    }
}
