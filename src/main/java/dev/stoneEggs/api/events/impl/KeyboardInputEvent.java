package dev.stoneEggs.api.events.impl;

import dev.stoneEggs.api.events.Event;

public class KeyboardInputEvent extends Event {
    public KeyboardInputEvent() {
        super(Stage.Pre);
    }
}
