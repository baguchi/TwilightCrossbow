package baguchi.twilight_crossbow.data.generator.models;

import baguchi.twilight_crossbow.init.ModItems;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ItemModelOutput;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelInstance;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.RangeSelectItemModel;
import net.minecraft.client.renderer.item.SelectItemModel;
import net.minecraft.client.renderer.item.properties.numeric.CrossbowPull;
import net.minecraft.client.renderer.item.properties.select.Charge;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Item;

import java.util.function.BiConsumer;

public class ModItemModels extends ItemModelGenerators {
    public ModItemModels(ItemModelOutput itemModelOutput, BiConsumer<Identifier, ModelInstance> modelOutput) {
        super(itemModelOutput, modelOutput);
    }

    @Override
    public void run() {
        this.generateFlatItem(ModItems.CROSSBOW_UPGRADE_SMITHING_TEMPLATE.get(), ModelTemplates.FLAT_ITEM);
        this.generateCrossbow(ModItems.ENDER_CROSSBOW.get());
        this.generateCrossbow(ModItems.ICE_CROSSBOW.get());
        this.generateCrossbow(ModItems.SEEKER_CROSSBOW.get());
        this.generateCrossbow(ModItems.TRIPLE_CROSSBOW.get());
    }

    public void generateCrossbow(Item item) {
        ItemModel.Unbaked crossbowModel = ItemModelUtils.plainModel(this.createFlatItemModel(item, ModelTemplates.CROSSBOW));
        ItemModel.Unbaked pulling0 = ItemModelUtils.plainModel(this.createFlatItemModel(item, "_pulling_0", ModelTemplates.CROSSBOW));
        ItemModel.Unbaked pulling1 = ItemModelUtils.plainModel(this.createFlatItemModel(item, "_pulling_1", ModelTemplates.CROSSBOW));
        ItemModel.Unbaked pulling2 = ItemModelUtils.plainModel(this.createFlatItemModel(item, "_pulling_2", ModelTemplates.CROSSBOW));
        ItemModel.Unbaked loadedArrow = ItemModelUtils.plainModel(this.createFlatItemModel(item, "_arrow", ModelTemplates.CROSSBOW));
        ItemModel.Unbaked loadedFirework = ItemModelUtils.plainModel(this.createFlatItemModel(item, "_firework", ModelTemplates.CROSSBOW));
        this.itemModelOutput.accept(item, ItemModelUtils.select(new Charge(), ItemModelUtils.conditional(ItemModelUtils.isUsingItem(), ItemModelUtils.rangeSelect(new CrossbowPull(), pulling0, new RangeSelectItemModel.Entry[]{ItemModelUtils.override(pulling1, 0.58F), ItemModelUtils.override(pulling2, 1.0F)}), crossbowModel), new SelectItemModel.SwitchCase[]{ItemModelUtils.when(CrossbowItem.ChargeType.ARROW, loadedArrow), ItemModelUtils.when(CrossbowItem.ChargeType.ROCKET, loadedFirework)}));
    }
}
