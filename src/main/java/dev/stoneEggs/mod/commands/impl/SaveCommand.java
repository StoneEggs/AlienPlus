package dev.stoneEggs.mod.commands.impl;

import dev.stoneEggs.AlienPlus;
import dev.stoneEggs.core.Manager;
import dev.stoneEggs.core.impl.CommandManager;
import dev.stoneEggs.core.impl.ConfigManager;
import dev.stoneEggs.mod.commands.Command;

import java.util.List;

public class SaveCommand extends Command {

	public SaveCommand() {
		super("save", "");
	}

	@Override
	public void runCommand(String[] parameters) {
		if (parameters.length == 1) {
			CommandManager.sendChatMessage("§fSaving config named " + parameters[0]);
			ConfigManager.options = Manager.getFile(parameters[0] + ".cfg");
			AlienPlus.save();
			ConfigManager.options = Manager.getFile("options.txt");
		} else {
			CommandManager.sendChatMessage("§fSaving..");
		}
		AlienPlus.save();
	}

	@Override
	public String[] getAutocorrect(int count, List<String> seperated) {
		return null;
	}
}
