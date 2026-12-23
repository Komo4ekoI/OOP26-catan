package it.unibo.catan.model.resource;

import java.util.Map;
import java.util.Optional;

public interface ResourceContainer {
    ResourceContainer plus(ResourceContainer plus);
    ResourceContainer minus(ResourceContainer minus);
    Map<ResourceKind, Integer> all();
    Optional<Integer> resourceCount(ResourceKind resourceKind);
 }
