package it.unibo.catan.model.map.grid;

import it.unibo.catan.common.map.EdgePos;
import it.unibo.catan.common.map.HexCoord;
import it.unibo.catan.common.map.VertexPos;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Base axial implementation of HexGrid.
 *
 * <p>
 * Based on <a href="https://www.redblobgames.com/grids/hexagons">Cube Coordinate System</a>
 */
public class AxialHexGrid implements HexGrid {

    /**
     * Generate new axial hex grid.
     */
    public AxialHexGrid() {
        // No init required.
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Set<HexCoord> neighbors(final HexCoord hex) {
        requireNotNull(hex);
        return Arrays.stream(Direction.values())
            .map(d -> sum(hex, d.direction))
            .collect(Collectors.toSet());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean areAdjacent(final HexCoord first, final HexCoord second) {
        requireNotNull(first, second);
        return (
            Math.abs(
                first.q() - second.q()
            ) + Math.abs(
                first.r() - second.r()
            ) + Math.abs(
                first.s() - second.s()
            )
        ) / 2 == 1;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Set<HexCoord> ring(final HexCoord center, final int radius) {
        requireNotNull(center, radius);
        if (radius < 0) {
            throw new IllegalArgumentException("radius can't be negative");
        }
        if (radius == 0) {
            return Set.of(center);
        }
        final Set<HexCoord> results = new HashSet<>();
        HexCoord currentHex = sum(
            Direction.SOUTH_WEST.direction,
            scale(center, radius)
        );
        for (final var direction : Direction.values()) {
            for (int i = 0; i < radius; i++) {
                results.add(currentHex);
                currentHex = sum(currentHex, direction.direction);
            }
        }
        return results;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Set<HexCoord> disk(final HexCoord center, final int radius) {
        requireNotNull(center, radius);
        if (radius < 0) {
            throw new IllegalArgumentException("radius can't be negative");
        }
        return IntStream.rangeClosed(0, radius)
            .mapToObj(r -> ring(center, r))
            .flatMap(Set::stream)
            .collect(Collectors.toSet());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Set<VertexPos> cornersOf(final HexCoord hexCoord) {
        requireNotNull(hexCoord);
        final var directions = Direction.values();
        return IntStream.range(0, directions.length)
            .mapToObj(i -> VertexPos.of(
                hexCoord,
                sum(hexCoord, directions[i].direction),
                sum(hexCoord, directions[(i + 1) % directions.length].direction)
            ))
            .collect(Collectors.toSet());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Set<EdgePos> sidesOf(final HexCoord hexCoord) {
        requireNotNull(hexCoord);
        return this.neighbors(hexCoord).stream()
            .map(n -> EdgePos.of(hexCoord, n))
            .collect(Collectors.toSet());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Set<VertexPos> endpointsOf(final EdgePos position) {
        requireNotNull(position);
        return position.hexes().stream()
            .flatMap(h -> this.cornersOf(h).stream())
            .filter(v -> v.hexes().containsAll(position.hexes()))
            .collect(Collectors.toSet());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Set<EdgePos> edgesOf(final VertexPos position) {
        requireNotNull(position);
        return position.hexes().stream()
            .flatMap(h -> this.sidesOf(h).stream())
            .filter(e -> position.hexes().containsAll(e.hexes()))
            .collect(Collectors.toSet());
    }

    private HexCoord sum(final HexCoord first, final HexCoord second) {
        return new HexCoord(
            first.q() + second.q(),
            first.r() + second.r()
        );
    }

    @SafeVarargs
    private <T> void requireNotNull(final T... items) {
        for (final var item : items) {
            Objects.requireNonNull(item, "item can't be null");
        }
    }

    private HexCoord scale(final HexCoord hex, final int factor) {
        return HexCoord.of(
            hex.q() * factor,
            hex.r() * factor
        );
    }

    private enum Direction {
        EAST(1, 0),
        NORTH_EAST(1, -1),
        NORTH_WEST(0, -1),
        WEST(-1, 0),
        SOUTH_WEST(-1, +1),
        SOUTH_EAST(0, 1);

        private final HexCoord direction;

        Direction(final int q, final int r) {
            direction = new HexCoord(q, r);
        }
    }
}
