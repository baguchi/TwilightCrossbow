package baguchi.twilight_crossbow.init;

import baguchi.twilight_crossbow.TwilightCrossBow;
import baguchi.twilight_crossbow.entity.IceFireworkRocketEntity;
import baguchi.twilight_crossbow.entity.SeekerFireworkRocketEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEntities {
    public static final DeferredRegister.Entities ENTITIES = DeferredRegister.createEntities(TwilightCrossBow.MODID);

    public static final DeferredHolder<EntityType<?>, EntityType<IceFireworkRocketEntity>> ICE_FIREWORK = ENTITIES.registerEntityType("ice_firework", IceFireworkRocketEntity::new, MobCategory.MISC, builder -> builder
            .sized(0.35F, 0.35F).updateInterval(20));

    public static final DeferredHolder<EntityType<?>, EntityType<SeekerFireworkRocketEntity>> SEEKER_FIREWORK = ENTITIES.registerEntityType("seeker_firework", SeekerFireworkRocketEntity::new, MobCategory.MISC, builder -> builder
            .sized(0.35F, 0.35F).updateInterval(20));
}