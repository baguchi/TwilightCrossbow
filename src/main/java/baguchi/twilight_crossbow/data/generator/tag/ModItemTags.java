package baguchi.twilight_crossbow.data.generator.tag;

import baguchi.twilight_crossbow.TwilightCrossBow;
import baguchi.twilight_crossbow.init.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModItemTags extends ItemTagsProvider {
    public ModItemTags(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider, TwilightCrossBow.MODID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ItemTags.CROSSBOW_ENCHANTABLE).add(ModItems.ENDER_CROSSBOW.asItem())
                .add(ModItems.TRIPLE_CROSSBOW.asItem()).add(ModItems.SEEKER_CROSSBOW.asItem()).add(ModItems.ICE_CROSSBOW.asItem());
        tag(ItemTags.DURABILITY_ENCHANTABLE).add(ModItems.ENDER_CROSSBOW.asItem())
                .add(ModItems.TRIPLE_CROSSBOW.asItem()).add(ModItems.SEEKER_CROSSBOW.asItem()).add(ModItems.ICE_CROSSBOW.asItem());
    }
}
