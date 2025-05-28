package dev.stoneEggs.mod.commands.impl;

import dev.stoneEggs.AlienPlus;
import dev.stoneEggs.core.Manager;
import dev.stoneEggs.core.impl.CommandManager;
import dev.stoneEggs.core.impl.ConfigManager;
import dev.stoneEggs.mod.commands.Command;

import java.util.List;

public class LoadCommand extends Command {

	public LoadCommand() {
		super("load", "[config]");
	}

	@Override
	public void runCommand(String[] parameters) {
		if (parameters.length == 0) {
			sendUsage();
			return;
		}
		CommandManager.sendChatMessage("§fLoading..");
		ConfigManager.options = Manager.getFile(parameters[0] + ".cfg");
		AlienPlus.CONFIG = new ConfigManager();
		AlienPlus.PREFIX = AlienPlus.CONFIG.getString("prefix", AlienPlus.PREFIX);
		AlienPlus.CONFIG.loadSettings();
        ConfigManager.options = Manager.getFile("options.txt");
		AlienPlus.save();
	}

	@Override
	public String[] getAutocorrect(int count, List<String> seperated) {
		return null;
	}
}
