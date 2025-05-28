package dev.stoneEggs.api.events.impl;

import dev.stoneEggs.api.events.Event;

public class GameLeftEvent extends Event {
    public GameLeftEvent() {
        super(Stage.Post);
    }
}
