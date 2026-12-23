package it.unibo.catan.model.turn.action;

import it.unibo.catan.common.player.PlayerID;

/**
 * Base interface to represent a game action.
 */
@SuppressWarnings({
    "PMD.ImplicitFunctionalInterface",
    "This implies an extension of this interface that will include more parameters data"
})
public interface GameAction {

    /**
     * Player who initiated an action.
     *
     * @return value of the actor
     */
    PlayerID actor();
}
