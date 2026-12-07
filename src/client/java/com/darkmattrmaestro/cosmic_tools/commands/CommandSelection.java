package com.darkmattrmaestro.cosmic_tools.commands;

import com.darkmattrmaestro.cosmic_tools.imgui_windows.SelectionWindow;
import com.darkmattrmaestro.cosmic_tools.utils.OptionalMods;
import finalforeach.cosmicreach.chat.IChat;
import finalforeach.cosmicreach.chat.commands.Command;
import org.tympanic.imgui_integration.imgui.ImGuiManager;

import static com.darkmattrmaestro.cosmic_tools.utils.ChatUtils.sendMsg;

public class CommandSelection extends Command {

    public void run(IChat chat) {
        super.run(chat);

        switch (this.getNumberOfArgs()) {
            case 0: {
                if (!OptionalMods.hasImgui()) {
                    sendMsg("The Dear ImGui Integration Mod is required for this command! The mod can be found at https://crmods.org/mod/imgui-integration");
                    return;
                }

                ImGuiManager.INSTANCE.windows.add(new SelectionWindow());

                break;
            }
            default: {
                sendMsg("Incorrect number of arguments!");
                break;
            }
        }
    }

    public String getShortDescription() {
        return "Manipulate block selections. Paste, copy, cut, clear and duplicate blocks.";
    }
}
