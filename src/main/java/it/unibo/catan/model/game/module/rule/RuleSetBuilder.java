package it.unibo.catan.model.game.module.rule;

import it.unibo.catan.model.turn.action.ActionHandler;
import it.unibo.catan.model.turn.action.GameAction;

/**
 * A builder of the {@link RuleSet}.
 */
public interface RuleSetBuilder {

    /**
     * Add a new action handler to the set.
     * One GameAction type can be added only once.
     *
     * @param type of the action to be handled
     * @param handler that can handle the specified {@code action}
     * @param <A> action type
     * @return the same builder
     * @throws IllegalArgumentException if {@code type} is already added
     */
    <A extends GameAction> RuleSetBuilder addHandler(Class<A> type, ActionHandler<A, ?> handler);

    /**
     * Build new RuleSet.
     *
     * @return a rule set
     */
    RuleSet build();
}
