package it.unibo.catan.model.game.module;

import it.unibo.catan.model.game.module.rule.RuleSetBuilder;

/**
 * A game module with its own rules.
 */
@FunctionalInterface
public interface GameModule {

    /**
     * Add all game module rules into the provided builder.
     *
     * @param builder to which rules will be added
     */
    void install(RuleSetBuilder builder);
}
