package it.unibo.catan.common.map;

import java.util.Objects;
import java.util.Set;

/**
 * Position of an edge based on 2 coordinates of the hexagons.
 *
 * @param hexes from which the position was created
 */
public record EdgePos(Set<HexCoord> hexes) {

    /**
     * Build new edge position.
     *
     * @param hexes from which the position will be created
     *
     * @throws IllegalArgumentException if the number of parameters is not equal to 2
     * @throws NullPointerException if {@code hexes} is null or some {@code HexCoord} is null
     */
    public EdgePos {
        Objects.requireNonNull(hexes);
        hexes.forEach(Objects::requireNonNull);
        if (hexes.size() != 2) {
            throw new IllegalArgumentException("Only 2 coordinates of the hexagons are allowed");
        }
        hexes = Set.copyOf(hexes);
    }

    /**
     * Build new edge position with provided coordinates.
     *
     * @param a first position component
     * @param b second position component
     * @return new {@code EdgePos} instance
     */
    public static EdgePos of(final HexCoord a, final HexCoord b) {
        return new EdgePos(Set.of(a, b));
    }
}
