package it.unibo.catan.model.player;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

/** Read-only view of the players in a match. */
public interface Players {

    /**
     * Returns all players.
     *
     * @return an immutable collection of players
     */
    Collection<? extends Player> all();

    /**
     * Searches for a player by their ID.
     *
     * @param id the ID to search for
     * @return the player, or null if they do not exist
     */
    Optional<? extends Player> getPlayer(Integer id);

    /**
     * Returns the order of play.
     *
     * @return an immutable list of identifiers, in turn order
     */
    List<Player> order();
}
