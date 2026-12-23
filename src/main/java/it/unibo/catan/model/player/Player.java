package it.unibo.catan.model.player;

/*
* public id() : PlayerId
public name () : String
public color() : Color
public kind() : PlayerKind
public supply() : PieceSupply
public inventory() : ResourceHolder

* */

import it.unibo.catan.common.player.PlayerID;

public interface Player {
    PlayerID id();
    String getName();
    String getColor();  //TODO: decide how to use this fkn colors
}
