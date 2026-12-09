package net.bon.oddsnends.resourcykeys;

import net.bon.oddsnends.OddsNEnds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;

import java.util.List;

public class OddUtil {

    public static final ResourceKey<Level> CATACOMBS = ResourceKey.create(Registries.DIMENSION, OddsNEnds.id("the_catacombs"));
    public static final ResourceKey<Biome> CATACOMBS_BIOME = ResourceKey.create(Registries.BIOME, OddsNEnds.id("the_catacombs"));


    public static List<Direction> planeFromAxis(Direction.Axis axis) {
        return switch(axis) {
            case Y -> Direction.Plane.HORIZONTAL.stream().toList();
            case X -> List.of(Direction.UP, Direction.DOWN, Direction.NORTH, Direction.SOUTH);
            case Z -> List.of(Direction.UP, Direction.DOWN, Direction.WEST, Direction.EAST);
        };
    }

    public static List<BlockPos> neighborPos(BlockPos pos) {
        List<BlockPos> neighborPos = new java.util.ArrayList<>(List.of());
        BlockPos.MutableBlockPos pos1 = pos.below().mutable();

        for(int i = 3; i > 0; i--) {
            for(Direction dir : Direction.Plane.HORIZONTAL) {
                neighborPos.add(pos1.immutable());
                neighborPos.add(pos1.relative(dir));
                if(i == 2) neighborPos.add(pos1.relative(dir).relative(dir.getClockWise()));
            }
            pos1.move(Direction.UP);
        }
        return neighborPos;
    }

    public static List<BlockPos> horizontalNeighborPos(BlockPos pos) {
        List<BlockPos> neighborPos = new java.util.ArrayList<>(List.of());
        neighborPos.add(pos);
        for(Direction dir : Direction.Plane.HORIZONTAL) {
            neighborPos.add(pos.relative(dir));
            neighborPos.add(pos.relative(dir).relative(dir.getClockWise()));
        }
        return neighborPos;
    }

    public static List<BlockPos> neighborPos3d(BlockPos pos) {
        List<BlockPos> neighborPos = new java.util.ArrayList<>(List.of());
        BlockPos.MutableBlockPos pos1 = pos.below().mutable();

        for(int i = 3; i > 0; i--) {
            List<BlockPos> horizontals = horizontalNeighborPos(pos1);
            for(int h = horizontals.size(); h > 0; h--) {
                neighborPos.add(horizontals.get(h -1));
            }
            pos1.move(Direction.UP);
        }
        return neighborPos;
    }
}