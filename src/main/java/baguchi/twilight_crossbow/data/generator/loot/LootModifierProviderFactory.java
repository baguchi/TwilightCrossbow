package baguchi.twilight_crossbow.data.generator.loot;

import baguchi.twilight_crossbow.TwilightCrossBow;
import baguchi.twilight_crossbow.init.ModBuiltInLootTables;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.common.loot.AddTableLootModifier;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootTableIdCondition;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import twilightforest.loot.TFLootTables;

public class LootModifierProviderFactory {

    public GlobalLootModifierProvider create(GatherDataEvent.Client event, DatapackBuiltinEntriesProvider provider) {
        return new GlobalLootModifierProvider(
                event.getGenerator().getPackOutput(),
                provider.getRegistryProvider(),
                TwilightCrossBow.MODID
        ) {
            @Override
            protected void start() {
                addTable(TFLootTables.AURORA_CACHE, ModBuiltInLootTables.MODDED_CROSSBOW, 0.25F);
            }


            private void addTable(ResourceKey<LootTable> table, ResourceKey<LootTable> rewriteTable, float chance) {
                add(TwilightCrossBow.prefix(table), new AddTableLootModifier(new LootItemCondition[]{
                        LootTableIdCondition.builder(table.identifier()).build(),
                        LootItemRandomChanceCondition.randomChance(chance).build()
                }, IGlobalLootModifier.DEFAULT_PRIORITY, rewriteTable));
            }
        };
    }

}