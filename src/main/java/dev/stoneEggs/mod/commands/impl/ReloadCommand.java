package dev.stoneEggs.mod.commands.impl;

import dev.stoneEggs.AlienPlus;
import dev.stoneEggs.core.impl.CommandManager;
import dev.stoneEggs.core.impl.ConfigManager;
import dev.stoneEggs.mod.commands.Command;

import java.util.List;

public class ReloadCommand extends Command {

	public ReloadCommand() {
		super("reload", "");
	}

	@Override
	public void runCommand(String[] parameters) {
		CommandManager.sendChatMessage("§fReloading..");
		AlienPlus.CONFIG = new ConfigManager();
		AlienPlus.PREFIX = AlienPlus.CONFIG.getString("prefix", AlienPlus.PREFIX);
		AlienPlus.CONFIG.loadSettings();
		AlienPlus.XRAY.read();
		AlienPlus.TRADE.read();
		AlienPlus.FRIEND.read();
	}

	@Override
	public String[] getAutocorrect(int count, List<String> seperated) {
		return null;
	}
}
