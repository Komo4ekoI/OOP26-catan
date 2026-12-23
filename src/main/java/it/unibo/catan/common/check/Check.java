package it.unibo.catan.common.check;


/**
 * It represents a check.
 */
@FunctionalInterface
public interface Check {

    /**
     * Check the validity.
     *
     * @return the result of the control
     */
    boolean isOk();

    /**
     * Control both conditions.
     *
     * @param other a second {@link Check} to be controlled
     * @return a new Check that takes both conditions into account
     */
    default Check and(final Check other) {
        return this.isOk() ? other : this;
    }

    /**
     * A check that always returns {@code true}.
     *
     * @return a check
     */
    default Check ok() {
        return () -> true;
    }

    /**
     * A check that always returns {@code false}.
     *
     * @return a check
     */
    default Check denied() {
        return () -> false;
    }
}
