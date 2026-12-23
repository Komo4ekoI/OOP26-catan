package it.unibo.catan.model.resource;

public interface MutuableResourceHolder extends ResourceHolder{
    void add(ResourceContainer addIt);
    void remove(ResourceContainer removeIt);
}
