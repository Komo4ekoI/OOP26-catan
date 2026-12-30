package it.unibo.catan.model.player;

import it.unibo.catan.common.player.PlayerID;
import it.unibo.catan.model.piece.PieceSupply;
import it.unibo.catan.model.resource.ResourceHolder;

/** Read-only view of a player. */
public interface Player {

    /**
     * Returns the player’s ID.
     *
     * @return the unique ID
     */
    PlayerID id();

    /**
     * Returns the player’s name.
     *
     * @return the name
     */
    String getName();

    /**
     * Returns the colour of the player’s pieces.
     *
     * @return the colour
     */
    String getColor();

    /**
     * Returns the items the player is carrying.
     *
     * @return the inventory, read-only
     */
    ResourceHolder inventory();

    /**
     * Returns the piece supply of the player that is carrying.
     *
     * @return PieceSupply
     */
    PieceSupply supply();
}
