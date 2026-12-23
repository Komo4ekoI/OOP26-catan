package it.unibo.catan.model.game.module.rule;

import it.unibo.catan.model.turn.action.ActionHandler;
import it.unibo.catan.model.turn.action.GameAction;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Base RuleSetBuilder implementation.
 */
public final class RuleSetBuilderImpl implements RuleSetBuilder {
    private final Map<Class<? extends GameAction>, ActionHandler<? extends GameAction, ?>> rules = new HashMap<>();

    /**
     * Create a new RuleSetBuilder.
     */
    public RuleSetBuilderImpl() {
        // No init required.
    }

    @Override
    public <A extends GameAction> RuleSetBuilder addHandler(final Class<A> type, final ActionHandler<A, ?> handler) {
        if (rules.putIfAbsent(type, handler) != null) {
            throw new IllegalArgumentException("the same action cannot be added twice");
        }
        return this;
    }

    @Override
    @SuppressWarnings({"unchecked", "addHandler already filters the relationship between the action and the handler"})
    public RuleSet build() {
        final var copy = Map.copyOf(rules);
        return new RuleSet() {
            @Override
            public <A extends GameAction> Optional<ActionHandler<A, ?>> getHandler(final A action) {
                return Optional.ofNullable((ActionHandler<A, ?>) copy.get(action.getClass()));
            }
        };
    }
}
