package it.unibo.catan.model.turn.action;

import it.unibo.catan.common.check.Check;

/**
 * Handles a specific type of in-game action.
 *
 * @param <A> an action to be handled
 * @param <C> a context required to handle the action
 */
public interface ActionHandler<A extends GameAction, C> {

    /**
     * Check whether an action can be performed.
     *
     * @param action which is planned to be handled out
     * @param context at the time of the call
     * @return the check
     * @see Check
     */
    Check validate(A action, C context);

    /**
     * Execute the action.
     *
     * @param action to be executed
     * @param context at the time of the call
     */
    void execute(A action, C context);

    /**
     * Type of action the handler can manage.
     *
     * @return an action type
     */
    Class<A> actionType();
}
