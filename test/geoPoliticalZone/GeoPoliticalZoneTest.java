
package geoPoliticalZone;

import geoPolitalZone.GeoPoliticalZone;
import geoPolitalZone.StateZoneFinder;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GeoPoliticalZoneTest {
    private final StateZoneFinder finder = new StateZoneFinder();


    @Test
    public void testAkwaIbomIsSouthSouth() {
        assertEquals(GeoPoliticalZone.SOUTH_SOUTH,
                finder.findZone("Akwa Ibom"));
    }

    @Test
    public void testLagosIsSouthWest() {
        assertEquals(GeoPoliticalZone.SOUTH_WEST,
                finder.findZone("Lagos"));
    }

    @Test
    public void testBenueIsNorthCentral() {
        assertEquals(GeoPoliticalZone.NORTH_CENTRAL,
                finder.findZone("Benue"));
    }

    @Test
    public void testKanoIsNorthWest() {
        assertEquals(GeoPoliticalZone.NORTH_WEST,
                finder.findZone("Kano"));
    }

    @Test
    public void testAbiaIsSouthEast() {
        assertEquals(GeoPoliticalZone.SOUTH_EAST,
                finder.findZone("Abia"));
    }

    @Test
    public void testBornoIsNorthEast() {
        assertEquals(GeoPoliticalZone.NORTH_EAST,
                finder.findZone("Borno"));
    }

    @Test
    public void testStateWithExtraSpaces() {
        assertEquals(GeoPoliticalZone.SOUTH_SOUTH,
                finder.findZone("  Akwa Ibom  "));
    }

    @Test
    public void testInvalidState() {
        assertThrows(IllegalArgumentException.class,
                () -> finder.findZone("London"));
    }
}
