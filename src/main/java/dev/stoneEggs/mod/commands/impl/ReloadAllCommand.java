package dev.stoneEggs.mod.commands.impl;

import dev.stoneEggs.AlienPlus;
import dev.stoneEggs.core.impl.CommandManager;
import dev.stoneEggs.mod.commands.Command;

import java.util.List;

public class ReloadAllCommand extends Command {

	public ReloadAllCommand() {
		super("reloadall", "");
	}

	@Override
	public void runCommand(String[] parameters) {
		CommandManager.sendChatMessage("§fReloading..");
		AlienPlus.unload();
        try {
            AlienPlus.load();
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

	@Override
	public String[] getAutocorrect(int count, List<String> seperated) {
		return null;
	}
}
