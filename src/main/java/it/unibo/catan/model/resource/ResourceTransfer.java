package it.unibo.catan.model.resource;

/** Transfer of resources between owners. */
public interface ResourceTransfer {

    /**
     * Checks whether an owner can transfer the specified resources without moving them.
     *
     * @param from      the person transferring the resources
     * @param resources the resources to be transferred
     * @return the result of the check
     */

    boolean canTransfer(ResourceHolder from, ResourceContainer resources);

    /**
     * Sposta risorse da un possessore a un altro. In caso di errore non modifica nulla.
     *
     * @param from      chi cede
     * @param to        chi riceve
     * @param resources risorse da spostare
     * @throws IllegalArgumentException se chi cede non ha risorse sufficienti
     */
    void tranfer(MutuableResourceHolder from, MutuableResourceHolder to, ResourceContainer resources);

    /**
     * Exchanges resources between two owners. Checks both parties before
     * moving anything: the exchange either takes place in full or not at all.
     *
     * @param first       first owner
     * @param firstGives  resources transferred by the first owner
     * @param second      second owner
     * @param secondGives resources transferred by the second owner
     * @throws IllegalArgumentException if either party does not have sufficient resources
     */
    void exchange(MutuableResourceHolder first, ResourceContainer firstGives,
                  MutuableResourceHolder second, ResourceContainer secondGives);

}
