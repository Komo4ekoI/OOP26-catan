package it.unibo.catan.common.map;

import java.util.Objects;
import java.util.Set;

/**
 * Position of a vertex based on 3 coordinates of the hexagons.
 *
 * @param hexes from which the position was created
 */
public record VertexPos(Set<HexCoord> hexes) {

    /**
     * Build new vertex position.
     *
     * @param hexes from which the position will be created
     *
     * @throws IllegalArgumentException if the number of parameters is not equal to 3
     * @throws NullPointerException if {@code hexes} is null or some {@code HexCoord} is null
     */
    public VertexPos {
        Objects.requireNonNull(hexes);
        hexes.forEach(Objects::requireNonNull);
        if (hexes.size() != 3) {
            throw new IllegalArgumentException("Only 3 coordinates of the hexagons are allowed");
        }
        hexes = Set.copyOf(hexes);
    }

    /**
     * Build new vertex position with provided coordinates.
     *
     * @param a first position component
     * @param b second position component
     * @param c third position component
     * @return new {@code VertexPos} instance
     */
    public static VertexPos of(final HexCoord a, final HexCoord b, final HexCoord c) {
        return new VertexPos(Set.of(a, b, c));
    }
}
