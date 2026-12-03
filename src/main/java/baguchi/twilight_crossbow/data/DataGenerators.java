package baguchi.twilight_crossbow.data;

import baguchi.twilight_crossbow.TwilightCrossBow;
import baguchi.twilight_crossbow.data.generator.CraftingGenerator;
import baguchi.twilight_crossbow.data.generator.loot.LootModifierProviderFactory;
import baguchi.twilight_crossbow.data.generator.loot.ModLootTableProvider;
import baguchi.twilight_crossbow.data.generator.models.ModModelData;
import baguchi.twilight_crossbow.data.generator.tag.ModDamageTypeTags;
import baguchi.twilight_crossbow.data.generator.tag.ModItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = TwilightCrossBow.MODID)
public class DataGenerators {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();

        DatapackBuiltinEntriesProvider datapackProvider = new RegistryDataGenerator(packOutput, event.getLookupProvider());

        CompletableFuture<HolderLookup.Provider> lookupProvider = datapackProvider.getRegistryProvider();
        generator.addProvider(true, datapackProvider);
        generator.addProvider(true, new LootModifierProviderFactory().create(event, datapackProvider));
        generator.addProvider(true, new ModModelData(packOutput));

        generator.addProvider(true, new ModItemTags(packOutput, lookupProvider));
        generator.addProvider(true, new ModDamageTypeTags(packOutput, lookupProvider));
        generator.addProvider(true, ModLootTableProvider.create(packOutput, lookupProvider));
        generator.addProvider(true, new Runner(packOutput, lookupProvider));
    }

    public static final class Runner extends RecipeProvider.Runner {
        public Runner(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
            super(output, lookupProvider);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider lookupProvider, RecipeOutput output) {
            return new CraftingGenerator(lookupProvider, output);
        }

        @Override
        public String getName() {
            return TwilightCrossBow.MODID + "recipes";
        }
    }
}