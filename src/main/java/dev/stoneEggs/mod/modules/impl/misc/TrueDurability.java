package dev.stoneEggs.mod.modules.impl.misc;

import dev.stoneEggs.api.events.eventbus.EventHandler;
import dev.stoneEggs.api.events.impl.DurabilityEvent;
import dev.stoneEggs.mod.modules.Module;

public class TrueDurability extends Module {

    public TrueDurability() {
        super("TrueDurability", Category.Misc);
        setChinese("耐久度修正");
    }

    @EventHandler
    public void onDurability(DurabilityEvent event) {
        int dura = event.getItemDamage();
        if (event.getDamage() < 0) {
            dura = event.getDamage();
        }
        event.cancel();
        event.setDamage(dura);
    }
}
