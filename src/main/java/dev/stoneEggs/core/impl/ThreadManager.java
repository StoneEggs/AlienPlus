package dev.stoneEggs.core.impl;

import dev.stoneEggs.AlienPlus;
import dev.stoneEggs.api.utils.world.BlockUtil;
import dev.stoneEggs.api.events.eventbus.EventHandler;
import dev.stoneEggs.api.events.eventbus.EventPriority;
import dev.stoneEggs.api.events.impl.TickEvent;
import dev.stoneEggs.mod.modules.impl.render.PlaceRender;

public class ThreadManager {
    public static ClientService clientService;

    public ThreadManager() {
        AlienPlus.EVENT_BUS.subscribe(this);
        clientService = new ClientService();
        clientService.setName("AlienClientService");
        clientService.setDaemon(true);
        clientService.start();
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onEvent(TickEvent event) {
        if (event.isPre()) {
            if (!clientService.isAlive()) {
                clientService = new ClientService();
                clientService.setName("AlienClientService");
                clientService.setDaemon(true);
                clientService.start();
            }
            BlockUtil.placedPos.forEach(pos -> PlaceRender.renderMap.put(pos, PlaceRender.INSTANCE.create(pos)));
            BlockUtil.placedPos.clear();
            AlienPlus.SERVER.onUpdate();
            AlienPlus.PLAYER.onUpdate();
            AlienPlus.MODULE.onUpdate();
            AlienPlus.GUI.onUpdate();
            AlienPlus.POP.onUpdate();
        }
    }

    public static class ClientService extends Thread {
        @Override
        public void run() {
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    if (AlienPlus.MODULE != null) {
                        AlienPlus.MODULE.onThread();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
