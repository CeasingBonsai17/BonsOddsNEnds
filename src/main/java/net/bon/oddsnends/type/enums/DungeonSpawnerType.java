package net.bon.oddsnends.type.enums;

import net.minecraft.util.StringRepresentable;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Skeleton;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public enum DungeonSpawnerType implements StringRepresentable {
    SKELETON("skeleton"),
    ZOMBIE("zombie"),
    HUSK("husk");

    private final String name;

    private DungeonSpawnerType(String name) {
        this.name = name;
    }

    public @NotNull String getSerializedName() {
        return this.name;
    }

    public Monster getMob(Level level) {
        return switch (ordinal()) {
            case 0 -> EntityType.SKELETON.create(level);
            case 1 -> EntityType.ZOMBIE.create(level);
            default -> EntityType.HUSK.create(level);
        };
    }
}