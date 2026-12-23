package it.unibo.catan.model;

/** Color of a player. */
@FunctionalInterface
public interface Color {

    /**
     * Returns the textual identifier for the color.
     *
     * @return the identifier
     */
    String idColor();
}
