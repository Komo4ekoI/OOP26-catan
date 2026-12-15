package it.unibo.catan.model.map.grid;

import it.unibo.catan.common.map.EdgePos;
import it.unibo.catan.common.map.HexCoord;
import it.unibo.catan.common.map.VertexPos;

import java.util.Set;

/**
 * Geometric representation of the hexagon grid.
 */
public interface HexGrid {

    /**
     * Get neighbors of the provided hex coordinates.
     *
     * @param hex coordinate
     * @return {@code Set} with hexagon coordinates of neighbors
     */
    Set<HexCoord> neighbors(HexCoord hex);

    /**
     * Check whether two hexagons are geometrically adjacent.
     *
     * @param first hexagon coordinates
     * @param second hexagon coordinates
     * @return {@code true} if two hexagons are adjacent
     */
    boolean areAdjacent(HexCoord first, HexCoord second);

    /**
     * Get the coordinates of all hexagons within a radius.
     *
     * @param center of the ring
     * @param radius of the circle
     *
     * @return {@code Set} of hexagon coordinates that lie within the radius
     *
     * @throws IllegalArgumentException if {@code radius} is negative
     * @throws NullPointerException if {@code center} is null
     */
    Set<HexCoord> ring(HexCoord center, int radius);

    /**
     * Get the coordinates of all hexagons that lie on the radius.
     *
     * @param center of the disk
     * @param radius of the circle
     *
     * @return {@code Set} of hexagon coordinates that lie on the radius
     *
     * @throws IllegalArgumentException if {@code radius} is negative
     * @throws NullPointerException if {@code center} is null
     */
    Set<HexCoord> disk(HexCoord center, int radius);

    /**
     * Get the positions of the vertices of a hexagon.
     *
     * @param hexCoord of the hexagon
     *
     * @return {@code Set} of vertex positions that are adjacent to the hex
     *
     * @throws NullPointerException if {@code hexCoord} is null
     */
    Set<VertexPos> cornersOf(HexCoord hexCoord);

    /**
     * Get the positions of the edges of a hexagon.
     *
     * @param hexCoord of the hexagon
     *
     * @return {@code Set} of edge positions that are adjacent to the hex
     *
     * @throws NullPointerException if {@code hexCoord} is null
     */
    Set<EdgePos> sidesOf(HexCoord hexCoord);

    /**
     * Get the vertices of an edge.
     *
     * @param position of the edge
     *
     * @return {@code Set} of vertex positions that are adjacent to the edge
     *
     * @throws NullPointerException if {@code position} is null
     */
    Set<VertexPos> endpointsOf(EdgePos position);

    /**
     * Get the edges of a vertex.
     *
     * @param position of the vertex
     *
     * @return {@code Set} of edge positions that are adjacent to the vertex
     *
     * @throws NullPointerException if {@code position} is null
     */
    Set<EdgePos> edgesOf(VertexPos position);
}
