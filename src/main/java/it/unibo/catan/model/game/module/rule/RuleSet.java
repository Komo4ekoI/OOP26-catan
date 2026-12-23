package it.unibo.catan.model.game.module.rule;

import it.unibo.catan.model.turn.action.ActionHandler;
import it.unibo.catan.model.turn.action.GameAction;

import java.util.Optional;

/**
 * The set of relationships between actions and their handlers.
 */
@FunctionalInterface
public interface RuleSet {

    /**
     * Get an Action handle that is capable of performing the provided action.
     *
     * @param action that is intended to handle
     * @return an action handler if it's present
     * @param <A> a game action type
     */
    <A extends GameAction> Optional<ActionHandler<A, ?>> getHandler(A action);
}
