package it.unibo.catan.common.resource;

/** Kind of resource. */
@FunctionalInterface
public interface ResourceKind {

    /**
     * Returns the textual identifier of the resource.
     *
     * @return the identifier
     */
    String id();
}
