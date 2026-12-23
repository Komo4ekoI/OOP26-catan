package it.unibo.catan.model.resource;

/** Who owns the resources (player or bank); read-only. */
public interface ResourceHolder {

    /**
     * Returns the total number of resource cards held.
     *
     * @return the total
     */
    int total();

    /**
     * Checks whether the available resources are sufficient to meet the requirements.
     *
     * @param required resources required
     * @return true if each required resource is available in sufficient quantity
     */
    boolean containsEnough(ResourceContainer required);

    /**
     * Returns an immutable snapshot of the resources currently held.
     *
     * @return the current contents
     */
    ResourceContainer contents();
}
