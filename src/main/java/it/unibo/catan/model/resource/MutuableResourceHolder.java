package it.unibo.catan.model.resource;

/** Editable resource owner. */
public interface MutuableResourceHolder extends ResourceHolder {

    /**
     * Adds resources.
     *
     * @param resources resources to be added
     */
    void add(ResourceContainer resources);

    /**
     * Removes resources. If an error occurs, it does not make any changes.
     *
     * @param resources resources to be removed
     * @throws IllegalArgumentException if there are insufficient resources
     */
    void remove(ResourceContainer resources);
}
