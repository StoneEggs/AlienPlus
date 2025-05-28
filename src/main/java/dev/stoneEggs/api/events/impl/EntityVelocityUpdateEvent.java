package dev.stoneEggs.api.events.impl;

import dev.stoneEggs.api.events.Event;

public class EntityVelocityUpdateEvent extends Event {
    public EntityVelocityUpdateEvent() {
        super(Stage.Pre);
    }
}
