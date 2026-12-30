package it.unibo.catan.common.piece;

/**
 * Implementation of the PieceKind interface as Enum.
 */
public enum BasePieceKind implements PieceKind {
    /** A settlement, built on a vertex of the board. */
    SETTLEMENT,

    /** A city, which upgrades an existing settlement. */
    CITY,

    /** A road, built on an edge of the board. */
    ROAD,

    /** The robber, a neutral piece that blocks the production of a hex. */
    ROBBER;

    /**
     * {@inheritDoc}
     *
     * @return the name of the enum constant
     */
    @Override
    public String id() {
        return this.name();
    }
}
