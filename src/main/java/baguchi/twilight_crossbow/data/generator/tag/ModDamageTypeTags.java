package baguchi.twilight_crossbow.data.generator.tag;

import baguchi.twilight_crossbow.TwilightCrossBow;
import baguchi.twilight_crossbow.init.ModDamageTypes;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.KeyTagProvider;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageType;

import java.util.concurrent.CompletableFuture;

public class ModDamageTypeTags extends KeyTagProvider<DamageType> {

    public ModDamageTypeTags(PackOutput output, CompletableFuture<HolderLookup.Provider> future) {
        super(output, Registries.DAMAGE_TYPE, future, TwilightCrossBow.MODID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        this.tag(DamageTypeTags.IS_EXPLOSION).add(ModDamageTypes.ICE_FIREWORK);
        this.tag(DamageTypeTags.IS_FREEZING).add(ModDamageTypes.ICE_FIREWORK);
        this.tag(DamageTypeTags.AVOIDS_GUARDIAN_THORNS).add(ModDamageTypes.ICE_FIREWORK);
    }
}