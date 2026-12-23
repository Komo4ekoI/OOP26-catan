package it.unibo.catan.model.player;

import it.unibo.catan.model.resource.MutuableResourceHolder;

public interface MutuablePlayer extends Player{
    MutuableResourceHolder inventory();
    //MutuablePieceSupply supply(); //TODO: delete comment when MutaublePieceSupply is created
}
