package it.unibo.catan.model.piece;

import it.unibo.catan.common.piece.PieceKind;

/** A read-only view of the pieces a player has not yet placed on the board. */
@FunctionalInterface
public interface PieceSupply {

    /**
     * Returns how many pieces of the given kind are still available.
     *
     * @param kind the kind of piece to count
     * @return number of the remaining pieces
     */
    int remaining(PieceKind kind);
}
