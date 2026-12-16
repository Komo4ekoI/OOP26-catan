package it.unibo.catan.model.map.grid;

import it.unibo.catan.common.map.EdgePos;
import it.unibo.catan.common.map.HexCoord;
import it.unibo.catan.common.map.VertexPos;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HexGridTest {
    private static final Set<HexCoord> TEST_RING_HEXES = Set.of(
        HexCoord.of(3, 0),
        HexCoord.of(2, 1),
        HexCoord.of(1, 1),
        HexCoord.of(1, 0),
        HexCoord.of(2, -1),
        HexCoord.of(3, -1)
    );
    private static final HexCoord TEST_CENTER = HexCoord.of(2, 0);

    private HexGrid grid;

    @BeforeEach
    void setUp() {
        grid = new AxialHexGrid();
    }

    @Test
    void testNeighbors() {
        assertEquals(TEST_RING_HEXES, grid.neighbors(TEST_CENTER));
    }

    @Test
    void testAreAdjacent() {
        assertTrue(grid.areAdjacent(HexCoord.of(0, 0), HexCoord.of(-1, 1)));
        assertFalse(grid.areAdjacent(HexCoord.of(2, 0), HexCoord.of(-1, 2)));
    }

    @Test
    void testRing() {
        assertEquals(TEST_RING_HEXES, grid.ring(TEST_CENTER, 1));
        assertThrows(IllegalArgumentException.class, () -> grid.ring(TEST_CENTER, -1));
    }

    @Test
    void testDisk() {
        final var ringWithCenter = new HashSet<>(TEST_RING_HEXES);
        ringWithCenter.add(TEST_CENTER);
        assertEquals(
            ringWithCenter,
            grid.disk(TEST_CENTER, 1)
        );
        assertThrows(IllegalArgumentException.class, () -> grid.disk(TEST_CENTER, -1));
    }

    @Test
    void testCornersOf() {
        final Set<VertexPos> validCorners = Set.of(
            VertexPos.of(
                TEST_CENTER,
                HexCoord.of(3, -1),
                HexCoord.of(3, 0)
            ),
            VertexPos.of(
                TEST_CENTER,
                HexCoord.of(2, 1),
                HexCoord.of(3, 0)
            ),
            VertexPos.of(
                TEST_CENTER,
                HexCoord.of(2, 1),
                HexCoord.of(1, 1)
            ),
            VertexPos.of(
                TEST_CENTER,
                HexCoord.of(1, 1),
                HexCoord.of(1, 0)
            ),
            VertexPos.of(
                TEST_CENTER,
                HexCoord.of(1, 0),
                HexCoord.of(2, -1)
            ),
            VertexPos.of(
                TEST_CENTER,
                HexCoord.of(2, -1),
                HexCoord.of(3, -1)
            )
        );
        assertEquals(validCorners, grid.cornersOf(TEST_CENTER));
    }

    @Test
    void testSidesOf() {
        final Set<EdgePos> validEdges = Set.of(
            EdgePos.of(
                TEST_CENTER,
                HexCoord.of(2, -1)
            ),
            EdgePos.of(
                TEST_CENTER,
                HexCoord.of(3, -1)
            ),
            EdgePos.of(
                TEST_CENTER,
                HexCoord.of(3, 0)
            ),
            EdgePos.of(
                TEST_CENTER,
                HexCoord.of(2, 1)
            ),
            EdgePos.of(
                TEST_CENTER,
                HexCoord.of(1, 1)
            ),
            EdgePos.of(
                TEST_CENTER,
                HexCoord.of(1, 0)
            )
        );
        assertEquals(validEdges, grid.sidesOf(TEST_CENTER));
    }

    @Test
    void testEndpointsOf() {
        final Set<VertexPos> validCorners = Set.of(
            VertexPos.of(
                TEST_CENTER,
                HexCoord.of(1, 1),
                HexCoord.of(1, 0)
            ),
            VertexPos.of(
                TEST_CENTER,
                HexCoord.of(2, -1),
                HexCoord.of(1, 0)
            )
        );
        assertEquals(validCorners, grid.endpointsOf(EdgePos.of(TEST_CENTER, HexCoord.of(1, 0))));
    }

    @Test
    void testEdgesOf() {
        final Set<EdgePos> validEdges = Set.of(
            EdgePos.of(
                TEST_CENTER,
                HexCoord.of(1, 0)
            ),
            EdgePos.of(
                TEST_CENTER,
                HexCoord.of(2, -1)
            ),
            EdgePos.of(
                HexCoord.of(1, 0),
                HexCoord.of(2, -1)
            )
        );
        assertEquals(
            validEdges,
            grid.edgesOf(VertexPos.of(TEST_CENTER, HexCoord.of(1, 0), HexCoord.of(2, -1)))
        );
    }
}
