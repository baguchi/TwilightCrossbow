package baguchi.twilight_crossbow.client;

import baguchi.twilight_crossbow.TwilightCrossBow;
import baguchi.twilight_crossbow.init.ModEntities;
import net.minecraft.client.renderer.entity.FireworkEntityRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.ModelEvent;

@EventBusSubscriber(modid = TwilightCrossBow.MODID, value = Dist.CLIENT)
public class ClientRegistrar {

    @SubscribeEvent
    public static void modelBake(ModelEvent.ModifyBakingResult event) {

    }

    @SubscribeEvent
    public static void registerEntityRenders(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.ICE_FIREWORK.get(), FireworkEntityRenderer::new);
        event.registerEntityRenderer(ModEntities.SEEKER_FIREWORK.get(), FireworkEntityRenderer::new);
    }
}
