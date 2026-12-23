package it.unibo.catan.model.player;

import it.unibo.catan.model.resource.MutuableResourceHolder;

/** A player whose status can be changed. */

public interface MutuablePlayer extends Player {

    /**
     * Returns the player’s editable inventory.
     *
     * @return the inventory
     */
    @Override
    MutuableResourceHolder inventory();
    //MutuablePieceSupply supply();
}
