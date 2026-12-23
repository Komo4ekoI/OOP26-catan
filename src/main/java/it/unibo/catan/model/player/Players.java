package it.unibo.catan.model.player;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface Players {
    Collection<? extends Player> all();
    Optional<? extends Player> getPlayer(Integer id);
    List<Player> order();
}
