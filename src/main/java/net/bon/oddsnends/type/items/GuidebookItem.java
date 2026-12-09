package net.bon.oddsnends.type.items;

import net.bon.oddsnends.type.menus.DungeonGuidebookScreen;
import net.minecraft.client.GameNarrator;
import net.minecraft.client.Minecraft;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class GuidebookItem extends Item {

    public String namespace;
    public String bookName;
    public int pageCount;

    public GuidebookItem(Properties properties, String namespace, String bookName, int pageCount) {
        super(properties);
        this.namespace = namespace;
        this.bookName = bookName;
        this.pageCount = pageCount;
    }

    public @NotNull InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);
        if(level.isClientSide()) {
            openItemGui(hand, player);
        }
        player.awardStat(Stats.ITEM_USED.get(this));
        return InteractionResultHolder.sidedSuccess(itemstack, level.isClientSide());
    }

    public void openItemGui(InteractionHand hand, Player player) {
        Minecraft.getInstance().setScreen(new DungeonGuidebookScreen(GameNarrator.NO_TITLE, player, hand, namespace, bookName, pageCount));
    }
}