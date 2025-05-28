package dev.stoneEggs.api.events.impl;

import dev.stoneEggs.api.events.Event;

public class UpdateWalkingPlayerEvent extends Event {
    public UpdateWalkingPlayerEvent(Stage stage) {
        super(stage);
    }
}
