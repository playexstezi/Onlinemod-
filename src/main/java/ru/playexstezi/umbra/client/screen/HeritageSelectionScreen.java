package ru.playexstezi.umbra.client.screen;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import ru.playexstezi.umbra.heritage.Heritage;
import ru.playexstezi.umbra.network.UmbraNetwork;
import ru.playexstezi.umbra.network.packet.ChooseHeritageC2S;

public class HeritageSelectionScreen extends Screen {
    private static final Heritage[] CHOICES = {
            Heritage.ABSORPTION, Heritage.MOVEMENT, Heritage.CREATION, Heritage.DISTORTION
    };
    private int buttonLeft;
    private int buttonTop;
    private int buttonWidth;

    public HeritageSelectionScreen() {
        super(Component.translatable("screen.umbra.heritage.title"));
    }

    @Override
    protected void init() {
        buttonWidth = Math.min(260, width - 32);
        buttonLeft = (width - buttonWidth) / 2;
        buttonTop = Math.max(112, height / 2 - 72);

        for (int i = 0; i < CHOICES.length; i++) {
            Heritage heritage = CHOICES[i];
            int y = buttonTop + i * 27;
            addRenderableWidget(Button.builder(
                    Component.translatable("heritage.umbra." + heritage.serializedName()),
                    button -> choose(heritage)
            ).bounds(buttonLeft, y, buttonWidth, 22).build());
        }

        addRenderableWidget(Button.builder(
                Component.translatable("screen.umbra.heritage.decline"),
                button -> choose(Heritage.NONE)
        ).bounds(buttonLeft, buttonTop + CHOICES.length * 27 + 5, buttonWidth, 22).build());

        addRenderableWidget(Button.builder(
                Component.translatable("screen.umbra.heritage.later"),
                button -> onClose()
        ).bounds(buttonLeft, buttonTop + CHOICES.length * 27 + 31, buttonWidth, 20).build());
    }

    private void choose(Heritage heritage) {
        UmbraNetwork.CHANNEL.sendToServer(new ChooseHeritageC2S(heritage));
        onClose();
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(graphics);
        graphics.drawCenteredString(font, title, width / 2, 28, 0xFFFFFF);
        graphics.drawCenteredString(font,
                Component.translatable("screen.umbra.heritage.subtitle"),
                width / 2, 48, 0xB8B8B8);

        Component description = Component.translatable("screen.umbra.heritage.hint");
        if (mouseX >= buttonLeft && mouseX <= buttonLeft + buttonWidth) {
            for (int i = 0; i < CHOICES.length; i++) {
                int y = buttonTop + i * 27;
                if (mouseY >= y && mouseY <= y + 22) {
                    description = Component.translatable(
                            "screen.umbra.heritage.description." + CHOICES[i].serializedName());
                    break;
                }
            }
        }
        int textY = 68;
        for (var line : font.split(description, Math.max(100, width - 32))) {
            graphics.drawCenteredString(font, line, width / 2, textY, 0xD0D0D0);
            textY += 10;
        }

        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return true;
    }
}
