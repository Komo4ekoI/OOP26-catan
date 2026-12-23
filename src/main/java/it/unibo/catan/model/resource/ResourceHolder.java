package it.unibo.catan.model.resource;

public interface ResourceHolder {
    int total();
    boolean containsEnough(ResourceContainer container);
    ResourceContainer contents();
}
