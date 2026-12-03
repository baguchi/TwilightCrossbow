package baguchi.twilight_crossbow.init;

import baguchi.twilight_crossbow.TwilightCrossBow;
import baguchi.twilight_crossbow.item.EnderCrossbowItem;
import baguchi.twilight_crossbow.item.IceCrossBowItem;
import baguchi.twilight_crossbow.item.SeekerCrossBowItem;
import baguchi.twilight_crossbow.item.TripleCrossBowItem;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SmithingTemplateItem;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import twilightforest.tags.TFItemTags;

import java.util.List;

public class ModItems {
    public static final DeferredRegister.Items ITEM_REGISTRY = DeferredRegister.createItems(TwilightCrossBow.MODID);

    public static final DeferredItem<Item> TRIPLE_CROSSBOW = ITEM_REGISTRY.registerItem("triple_crossbow", (properties) -> new TripleCrossBowItem((properties.rarity(Rarity.UNCOMMON).repairable(Items.GOLD_INGOT).durability(412).component(DataComponents.CHARGED_PROJECTILES, ChargedProjectiles.EMPTY).stacksTo(1))));
    public static final DeferredItem<Item> ICE_CROSSBOW = ITEM_REGISTRY.registerItem("ice_crossbow", (properties) -> new IceCrossBowItem((properties.rarity(Rarity.UNCOMMON).repairable(TFItemTags.REPAIRS_ICE_TOOLS).durability(412).component(DataComponents.CHARGED_PROJECTILES, ChargedProjectiles.EMPTY).stacksTo(1))));
    public static final DeferredItem<Item> SEEKER_CROSSBOW = ITEM_REGISTRY.registerItem("seeker_crossbow", (properties) -> new SeekerCrossBowItem((properties.rarity(Rarity.UNCOMMON).repairable(TFItemTags.REPAIRS_STEELEAF_TOOLS).durability(412).component(DataComponents.CHARGED_PROJECTILES, ChargedProjectiles.EMPTY).stacksTo(1))));
    public static final DeferredItem<Item> ENDER_CROSSBOW = ITEM_REGISTRY.registerItem("ender_crossbow", (properties) -> new EnderCrossbowItem((properties.rarity(Rarity.UNCOMMON).repairable(Items.ENDER_PEARL).durability(412).component(DataComponents.CHARGED_PROJECTILES, ChargedProjectiles.EMPTY).stacksTo(1))));
    //public static final DeferredItem<Item> KNIGHT_CROSSBOW = ITEM_REGISTRY.register("knight_crossbow", (properties) -> new KnightCrossBowItem((properties.rarity(Rarity.UNCOMMON).durability(512).component(DataComponents.CHARGED_PROJECTILES, ChargedProjectiles.EMPTY).stacksTo(1))));


    private static final ChatFormatting DESCRIPTION_FORMAT = ChatFormatting.BLUE;
    private static final ChatFormatting TITLE_FORMAT = ChatFormatting.GRAY;

    private static final Component CROSSBOW_UPGRADE_APPLIES_TO = Component.translatable(
                    Util.makeDescriptionId("item", Identifier.fromNamespaceAndPath(TwilightCrossBow.MODID, "smithing_template.crossbow_upgrade.applies_to"))
            )
            .withStyle(DESCRIPTION_FORMAT);
    private static final Component CROSSBOW_UPGRADE_INGREDIENTS = Component.translatable(
                    Util.makeDescriptionId("item", Identifier.fromNamespaceAndPath(TwilightCrossBow.MODID, "smithing_template.crossbow_upgrade.ingredients"))
            )
            .withStyle(DESCRIPTION_FORMAT);
    private static final Component CROSSBOW_UPGRADE_BASE_SLOT_DESCRIPTION = Component.translatable(
            Util.makeDescriptionId("item", Identifier.fromNamespaceAndPath(TwilightCrossBow.MODID, "smithing_template.crossbow_upgrade.base_slot_description"))
    );
    private static final Component CROSSBOW_UPGRADE_ADDITIONS_SLOT_DESCRIPTION = Component.translatable(
            Util.makeDescriptionId("item", Identifier.fromNamespaceAndPath(TwilightCrossBow.MODID, "smithing_template.crossbow_upgrade.additions_slot_description"))
    );

    private static final Identifier EMPTY_SLOT_BOW = Identifier.fromNamespaceAndPath(TwilightCrossBow.MODID, "item/empty_slot_bow");

    public static final DeferredItem<Item> CROSSBOW_UPGRADE_SMITHING_TEMPLATE = ITEM_REGISTRY.registerItem("crossbow_upgrade_smithing_template", ModItems::createCrossbowUpgradeTemplate);


    public static SmithingTemplateItem createCrossbowUpgradeTemplate(Item.Properties properties) {
        return new SmithingTemplateItem(
                CROSSBOW_UPGRADE_APPLIES_TO,
                CROSSBOW_UPGRADE_INGREDIENTS,
                CROSSBOW_UPGRADE_BASE_SLOT_DESCRIPTION,
                CROSSBOW_UPGRADE_ADDITIONS_SLOT_DESCRIPTION,
                createCrossbowUpgradeIconList(),
                createEmptyMaterialList(),
                properties
        );
    }

    private static List<Identifier> createCrossbowUpgradeIconList() {
        return List.of(
                EMPTY_SLOT_BOW
        );
    }

    private static List<Identifier> createEmptyMaterialList() {
        return List.of();
    }

}