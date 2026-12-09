package net.bon.oddsnends.compat;

import net.bon.oddsnends.OddsNEnds;
import net.minecraft.SharedConstants;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackSelectionConfig;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.metadata.pack.PackMetadataSection;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackCompatibility;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.world.flag.FeatureFlagSet;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.event.AddPackFindersEvent;

import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

public class OddBuiltinPacks {
    public static void dpBFCompat(AddPackFindersEvent event) {
        Path path = ModList.get().getModFileById(OddsNEnds.MOD_ID).getFile().findResource("resourcepacks/bountifulfares_compat");
        PackMetadataSection metadata = new PackMetadataSection(Component.literal("Compatibility for Bountiful Fares"), SharedConstants.getCurrentVersion().getPackVersion(PackType.SERVER_DATA));
        event.addRepositorySource(source -> source.accept(new Pack(
                new PackLocationInfo("oddsnends:bountifulfares_compat", Component.literal("Odds N' Ends + Bountiful Fares"), PackSource.BUILT_IN, Optional.empty()),
                new PathPackResources.PathResourcesSupplier(path),
                new Pack.Metadata(metadata.description(), PackCompatibility.COMPATIBLE, FeatureFlagSet.of(), List.of(), false),
                new PackSelectionConfig(true, Pack.Position.TOP, false)
        )));
    }

    public static void dpFDCompat(AddPackFindersEvent event) {
        Path path = ModList.get().getModFileById(OddsNEnds.MOD_ID).getFile().findResource("resourcepacks/farmersdelight_compat");
        PackMetadataSection metadata = new PackMetadataSection(Component.literal("Compatibility for Farmer's Delight"), SharedConstants.getCurrentVersion().getPackVersion(PackType.SERVER_DATA));
        event.addRepositorySource(source -> source.accept(new Pack(
                new PackLocationInfo("oddsnends:farmersdelight_compat", Component.literal("Odds N' Ends + Farmer's Delight"), PackSource.BUILT_IN, Optional.empty()),
                new PathPackResources.PathResourcesSupplier(path),
                new Pack.Metadata(metadata.description(), PackCompatibility.COMPATIBLE, FeatureFlagSet.of(), List.of(), false),
                new PackSelectionConfig(true, Pack.Position.TOP, false)
        )));
    }

    public static void dpNeapolitanCompat(AddPackFindersEvent event) {
        Path path = ModList.get().getModFileById(OddsNEnds.MOD_ID).getFile().findResource("resourcepacks/neapolitan_compat");
        PackMetadataSection metadata = new PackMetadataSection(Component.literal("Compatibility for Neapolitan"), SharedConstants.getCurrentVersion().getPackVersion(PackType.SERVER_DATA));
        event.addRepositorySource(source -> source.accept(new Pack(
                new PackLocationInfo("oddsnends:neapolitan_compat", Component.literal("Odds N' Ends + Neapolitan"), PackSource.BUILT_IN, Optional.empty()),
                new PathPackResources.PathResourcesSupplier(path),
                new Pack.Metadata(metadata.description(), PackCompatibility.COMPATIBLE, FeatureFlagSet.of(), List.of(), false),
                new PackSelectionConfig(true, Pack.Position.TOP, false)
        )));
    }
}
