package it.unibo.catan.common.piece;

/**
 * Interface of a general piece kind.
 */
@FunctionalInterface
public interface PieceKind {

    /**
     * Identifier of the kind of  piece.
     *
     * @return identifier the kind of piece
     */
    String id();
}
