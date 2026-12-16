package it.unibo.catan.common.map;

/**
 * Coordinates of a Hex's position in the coordinate system.
 *
 * <p>
 * This type of coordinate system is intended to represent only
 * the Cube Coordinate System.
 *
 * <p>
 * It is used to represent a two-dimensional hexagonal grid.
 *
 * @param q column coordinate
 * @param r row coordinate
 */
public record HexCoord(int q, int r) {

    /**
     * Get {@code s} coordinate from {@code q} and {@code r} coordinates.
     *
     * @return slice vector position
     */
    public int s() {
        return -q - r;
    }

    /**
     * Build new hex position with provided coordinates.
     *
     * @param q column
     * @param r row
     * @return new {@code HexCoord} instance
     */
    public static HexCoord of(final int q, final int r) {
        return new HexCoord(q, r);
    }
}
