package it.unibo.catan.model.resource;

public interface ResourceTransfer {
    //TODO: change from boolean to Check when created
    boolean canTransfer(ResourceHolder from , ResourceContainer container);
    void tranfer(MutuableResourceHolder from, MutuableResourceHolder to, ResourceContainer container);
    void exchange(MutuableResourceHolder first, ResourceContainer firstGives, MutuableResourceHolder second, ResourceContainer secondReceive);
    //TODO: to call it in the future ActionHandler for trades

}
