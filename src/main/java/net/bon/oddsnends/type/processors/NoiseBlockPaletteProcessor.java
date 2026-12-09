package net.bon.oddsnends.type.processors;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.bon.oddsnends.registries.OddStructProcessors;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.structure.templatesystem.*;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.List;

public class NoiseBlockPaletteProcessor extends StructureProcessor {

    public static final MapCodec<NoiseBlockPaletteProcessor> CODEC = RecordCodecBuilder.mapCodec((codec) -> codec.group(
            DensityFunction.CODEC.fieldOf("noise").forGetter((p) -> p.noise),
            PaletteEntry.CODEC.listOf().fieldOf("entries").forGetter((p) -> p.entries)
    ).apply(codec, NoiseBlockPaletteProcessor::new));

    private final Holder<DensityFunction> noise;
    private final List<PaletteEntry> entries;

    public NoiseBlockPaletteProcessor(Holder<DensityFunction> noise, List<PaletteEntry> entries) {
        this.noise = noise;
        this.entries = entries;
    }

    @Nullable
    @Override
    public StructureTemplate.StructureBlockInfo processBlock(LevelReader level, BlockPos offset, BlockPos pos, StructureTemplate.StructureBlockInfo blockInfo, StructureTemplate.StructureBlockInfo relativeBlockInfo, StructurePlaceSettings settings) {
        double value = noise.value().compute(new DensityFunction.SinglePointContext(pos.getX(), pos.getY(), pos.getZ()));

        StructureTemplate.StructureBlockInfo toReturn = relativeBlockInfo;

        for(PaletteEntry entry : entries) {
            BlockState returnBlock = relativeBlockInfo.state();
            if(value <= entry.value) {
                returnBlock = entry.block.defaultBlockState();
            }

            toReturn = new StructureTemplate.StructureBlockInfo(relativeBlockInfo.pos(), returnBlock, relativeBlockInfo.nbt());
        }

        return toReturn;
    }

    @Override
    protected @NotNull StructureProcessorType<?> getType() {
        return OddStructProcessors.NOISE_BLOCK_PALETTE.get();
    }

    public record PaletteEntry(Block block, double value) {
        public static final Codec<PaletteEntry> CODEC = RecordCodecBuilder.create((codec) -> codec.group(
                Block.CODEC.fieldOf("block").forGetter(PaletteEntry::block),
                Codec.DOUBLE.fieldOf("value").forGetter(PaletteEntry::value)
        ).apply(codec, PaletteEntry::new));

        public PaletteEntry(Block block, double value) {
            this.block = block;
            this.value = value;
        }

        public Block block() {
            return this.block;
        }
        public double value() {
            return this.value;
        }
    }
}
