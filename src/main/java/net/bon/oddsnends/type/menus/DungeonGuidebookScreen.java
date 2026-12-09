package net.bon.oddsnends.type.menus;

import net.bon.oddsnends.OddsNEnds;
import net.bon.oddsnends.type.items.GuidebookItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.FocusableTextWidget;
import net.minecraft.client.gui.layouts.HeaderAndFooterLayout;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.inventory.PageButton;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

import java.io.IOException;

@OnlyIn(Dist.CLIENT)
public class DungeonGuidebookScreen extends Screen {
    private int currentPage;
    public final InteractionHand HAND;
    public final Player PLAYER;
    private PageButton forwardButton;
    private PageButton backButton;
    public String namespace;
    public String bookName;
    public int pageCount;

    public DungeonGuidebookScreen(Component title, Player player, InteractionHand hand, String namespace, String bookName, int pageCount) {
        super(title);
        HAND = hand;
        PLAYER = player;
        this.namespace = namespace;
        this.bookName = bookName;
        this.pageCount = pageCount;
    }

    protected void init() {
        if(PLAYER.getItemInHand(HAND).getItem() instanceof GuidebookItem) {
            this.createMenuControls();
            this.createPageControlButtons();
        } else {
            this.onClose();
        }
    }

    protected void createMenuControls() {
        this.addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, (p_315823_) -> {
            this.onClose();
        }).bounds(this.width / 2 - 100, 196, 200, 20).build());
    }

    protected void createPageControlButtons() {
        int i = (this.width - 280) / 2;
        this.forwardButton = addRenderableWidget(new PageButton(i + 234, 158, true, (button) -> {
            this.pageForward();
        }, true));
        this.backButton = addRenderableWidget(new PageButton(i + 22, 158, false, (button) -> {
            this.pageBack();
        }, true));


        this.updateButtonVisibility();
    }

    private int getNumPages() {
        return pageCount;
    }

    protected void pageBack() {
        if (currentPage > 0) {
            --currentPage;
        }

        this.updateButtonVisibility();
    }

    protected void pageForward() {
        if (currentPage < this.getNumPages() - 1) {
            ++currentPage;
        }

        this.updateButtonVisibility();
    }

    private void updateButtonVisibility() {
        this.forwardButton.visible = currentPage < this.getNumPages() - 1;
        this.backButton.visible = currentPage > 0;
    }

    public ResourceLocation getPage(int page) {
        return ResourceLocation.fromNamespaceAndPath(namespace, "textures/gui/" + bookName + "/page_" + page + ".png");
    }


    public void renderBackground(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        renderTransparentBackground(guiGraphics);
        guiGraphics.blit(getPage(currentPage), ((width - 280) / 2) +1, 2, 0, 0, 0, 281, 192, 288, 256);
    }
}