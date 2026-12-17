package dev.sakura.fabric;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

public final class SakuraScreen extends Screen {
    private static final int PINK = 0xFFFF8FCB;
    private static final int PANEL = 0xEE17131F;
    private static final int PANEL_2 = 0xFF241B2B;
    private static final int TEXT = 0xFFF8EAF2;
    private static final int MUTED = 0xFFBBA9B7;

    private final List<ModuleToggle> modules = new ArrayList<>();
    private String selectedCategory = "Visuals";

    public SakuraScreen() {
        super(Component.literal("Sakura Client"));
        modules.add(new ModuleToggle("Sakura Trails", "Visuals", "Soft sakura-colored trail effect", false));
        modules.add(new ModuleToggle("Jump Circles", "Visuals", "Decorative rings on landing", true));
        modules.add(new ModuleToggle("Custom Weather", "Visuals", "Client-side weather appearance", false));
        modules.add(new ModuleToggle("Kill Effect", "Visuals", "Cosmetic elimination effect", false));
        modules.add(new ModuleToggle("Crosshair", "HUD", "Custom crosshair appearance", true));
        modules.add(new ModuleToggle("Keystrokes", "HUD", "Show pressed movement keys", false));
        modules.add(new ModuleToggle("Potion Status", "HUD", "Display active effects", true));
        modules.add(new ModuleToggle("Full Bright", "Render", "Increase world visibility", false));
        modules.add(new ModuleToggle("Armor Color", "Cosmetics", "Customize armor color styling", false));
        modules.add(new ModuleToggle("Hand Animations", "Cosmetics", "Cosmetic hand animation preset", false));
    }

    @Override
    protected void init() {
        clearWidgets();
        int left = Math.max(12, (width - 520) / 2);
        int top = Math.max(12, (height - 330) / 2);

        String[] categories = {"Visuals", "HUD", "Render", "Cosmetics"};
        int y = top + 76;
        for (String category : categories) {
            final String choice = category;
            addRenderableWidget(Button.builder(Component.literal(category), b -> {
                selectedCategory = choice;
                rebuildWidgets();
            }).bounds(left + 18, y, 112, 22).build());
            y += 28;
        }

        int cardY = top + 78;
        int shown = 0;
        for (ModuleToggle module : modules) {
            if (!module.category.equals(selectedCategory)) continue;
            if (shown >= 6) break;
            final ModuleToggle target = module;
            addRenderableWidget(Button.builder(
                    Component.literal((module.enabled ? "●  " : "○  ") + module.name),
                    b -> {
                        target.enabled = !target.enabled;
                        rebuildWidgets();
                    }).bounds(left + 154, cardY, 340, 28).build());
            cardY += 39;
            shown++;
        }
    }

    private void rebuildWidgets() {
        clearWidgets();
        init();
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        renderBackground(graphics, mouseX, mouseY, delta);
        int left = Math.max(12, (width - 520) / 2);
        int top = Math.max(12, (height - 330) / 2);

        graphics.fill(left, top, left + 520, top + 330, PANEL);
        graphics.fill(left, top, left + 520, top + 3, PINK);
        graphics.fill(left + 12, top + 12, left + 508, top + 58, PANEL_2);
        graphics.drawString(font, "SAKURA", left + 25, top + 21, PINK, true);
        graphics.drawString(font, "CLIENT  /  VISUAL EXPERIENCE", left + 105, top + 23, TEXT, false);
        graphics.drawString(font, "RIGHT SHIFT  •  MENU", left + 365, top + 24, MUTED, false);

        graphics.fill(left + 12, top + 68, left + 140, top + 316, 0xAA100D16);
        graphics.drawString(font, "CATEGORIES", left + 22, top + 73, MUTED, false);
        graphics.drawString(font, selectedCategory.toUpperCase(), left + 154, top + 66, PINK, true);

        // Subtle sakura petals as decorative pixels.
        for (int i = 0; i < 16; i++) {
            int px = left + 20 + ((i * 37 + (int)(delta * 2)) % 480);
            int py = top + 4 + ((i * 19) % 315);
            graphics.fill(px, py, px + 2, py + 2, 0x66FF9BCF);
        }

        super.render(graphics, mouseX, mouseY, delta);
        graphics.drawString(font, "Modules shown here are UI toggles; effects are added module by module.",
                left + 154, top + 296, MUTED, false);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    private static final class ModuleToggle {
        final String name;
        final String category;
        final String description;
        boolean enabled;

        ModuleToggle(String name, String category, String description, boolean enabled) {
            this.name = name;
            this.category = category;
            this.description = description;
            this.enabled = enabled;
        }
    }
}
