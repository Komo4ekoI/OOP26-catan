package it.unibo.catan.model.resource;

import it.unibo.catan.common.resource.ResourceKind;

import java.util.Map;
import java.util.Optional;

/** An immutable quantity of resources: a cost, an offer or some content. */
public interface ResourceContainer {

    /**
     * Adds this container to another, without modifying either of them.
     *
     * @param other resources to be added
     * @return a new container containing the sum
     */
    ResourceContainer plus(ResourceContainer other);

    /**
     * Subtracts one container from this one, without modifying either of them.
     *
     * @param other resources to be subtracted
     * @return a new container containing the difference
     * @throws IllegalArgumentException if there are insufficient resources
     */
    ResourceContainer minus(ResourceContainer other);

    /**
     * Returns the quantities for each type of resource present.
     *
     * @return an immutable map
     */
    Map<ResourceKind, Integer> all();

    /**
     * Returns the quantity of a particular type of resource.
     *
     * @param kind resource type
     * @return the quantity, or null if the resource is not present
     */
    Optional<Integer> resourceCount(ResourceKind kind);
 }
