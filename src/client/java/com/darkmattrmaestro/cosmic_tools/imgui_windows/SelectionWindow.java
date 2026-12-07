package com.darkmattrmaestro.cosmic_tools.imgui_windows;

import com.darkmattrmaestro.cosmic_tools.Constants;
import com.darkmattrmaestro.cosmic_tools.items.ClientSelectionWand;
import com.darkmattrmaestro.cosmic_tools.utils.Selection;
import com.darkmattrmaestro.cosmic_tools.utils.SoundUtils;
import finalforeach.cosmicreach.gamestates.ChatMenu;
import finalforeach.cosmicreach.gamestates.InGame;
import finalforeach.cosmicreach.gamestates.PauseMenu;
import imgui.ImGui;
import imgui.ImGuiStyle;
import imgui.flag.ImGuiWindowFlags;
import imgui.type.ImBoolean;
import imgui.type.ImString;
import org.tympanic.imgui_integration.imgui.ImGuiManager;
import org.tympanic.imgui_integration.imgui.ImGuiWindow;

import javax.swing.*;
import java.util.Objects;

public class SelectionWindow extends ImGuiWindow {
    private final ImBoolean SHOW = new ImBoolean(true);

    private final ImString ERROR_MSG = new ImString();

    @Override
    public void init() {
        this.renderIn(ChatMenu.class);
        this.renderIn(InGame.class);
        this.renderIn(PauseMenu.class);
    }

    @Override
    public void render() {
        if (SHOW.get()) {
            ImGuiStyle style = ImGui.getStyle();

            // Start window
            if (ImGui.begin("Selection Manipulation", SHOW, ImGuiWindowFlags.AlwaysAutoResize)) {
                // Selection positions and sizes
                Selection selection = ClientSelectionWand.getSelection();
                if (selection != null) {
                    ImGui.inputInt3("Copy Origin", Objects.requireNonNull(ClientSelectionWand.getSelection()).minPos.toList());
                    ImGui.inputInt3("Copy Width",
                            new int[] {
                                    (ClientSelectionWand.getSelection()).sizeX(),
                                    (ClientSelectionWand.getSelection()).sizeY(),
                                    (ClientSelectionWand.getSelection()).sizeZ()
                            }
                    );
                } else {
                    ImGui.text("No copy origin set.");
                }

                if (ImGui.button("Set pos 1")) {
                    if (ClientSelectionWand.setFirstPos()) {
                        SoundUtils.scrollSound();
                    } else {
                        SoundUtils.successFailSound(false);
                    }
                }
                ImGui.sameLine();
                if (ImGui.button("Set pos 2")) {
                    if (ClientSelectionWand.setSecondPos()) {
                        SoundUtils.scrollSound();
                    } else {
                        SoundUtils.successFailSound(false);
                    }
                }

                ImGui.spacing();

                Selection pasteSelection = ClientSelectionWand.getPasteSelection();
                if (pasteSelection != null) {
                    ImGui.inputInt3("Paste Origin", Objects.requireNonNull(ClientSelectionWand.getPasteSelection()).minPos.toList());
                } else {
                    ImGui.text("No paste origin set.");
                }
                if (ImGui.button("Set paste origin")) {
                    if (ClientSelectionWand.setPastePos()) {
                        SoundUtils.scrollSound();
                    } else {
                        SoundUtils.successFailSound(false);
                    }
                }

                ImGui.spacing();

                boolean performedAction = false;
                boolean failedAction = false;

                if (ImGui.button("Copy")) {
                    performedAction = true;
                    if (!ClientSelectionWand.copyBlocks()) {
                        failedAction = true;
                        ERROR_MSG.set("Failed to copy selection");
                    }
                }

                ImGui.sameLine();

                if (ImGui.button("Paste")) {
                    performedAction = true;
                    if (!ClientSelectionWand.pasteBlocks()) {
                        failedAction = true;
                        ERROR_MSG.set("Failed to paste selection");
                    }
                }

                ImGui.sameLine();

                if (ImGui.button("Duplicate")) {
                    performedAction = true;
                    if (!ClientSelectionWand.duplicateBlocks()) {
                        failedAction = true;
                        ERROR_MSG.set("Failed to duplicate selection");
                    }
                }

                ImGui.sameLine();

                if (ImGui.button("Cut")) {
                    performedAction = true;
                    if (!ClientSelectionWand.cutBlocks()) {
                        failedAction = true;
                        ERROR_MSG.set("Failed to cut selection");
                    }
                }

                ImGui.sameLine();

                if (ImGui.button("Clear")) {
                    performedAction = true;
                    if (!ClientSelectionWand.clearBlocks()) {
                        failedAction = true;
                        ERROR_MSG.set("Failed to clear selection");
                    }
                }

                if (performedAction) {
                    SoundUtils.successFailSound(!failedAction);
                    if (failedAction) {
                        ImGui.openPopup("Error");
                    }
                }

                // Error popup
                if (ImGui.beginPopupModal("Error", ImGuiWindowFlags.AlwaysAutoResize | ImGuiWindowFlags.NoSavedSettings | ImGuiWindowFlags.NoMove)) {
                    ImGui.text(ERROR_MSG.get());
                    String buttonMSG = "Close";
                    float size = ImGui.calcTextSizeX(buttonMSG) + style.getFramePaddingX() * 2;
                    float avail = ImGui.getContentRegionAvailX();
                    float off = (avail - size) * 0.5f;
                    if (off > 0.0f) { ImGui.setCursorPosX(ImGui.getCursorPosX() + off); }
                    if (ImGui.button(buttonMSG)) {
                        ImGui.closeCurrentPopup();
                    }
                    ImGui.endPopup();
                }
            }
            ImGui.end();
        } else {
            ImGuiManager.INSTANCE.closeWindow(this);
        }
    }

    @Override
    public void tick() {

    }

    @Override
    public void dispose() {
        Constants.LOGGER.info("dispose window");
    }
}