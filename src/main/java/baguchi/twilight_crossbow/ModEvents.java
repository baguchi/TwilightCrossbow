package baguchi.twilight_crossbow;

import baguchi.twilight_crossbow.init.ModItems;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;

@EventBusSubscriber(modid = TwilightCrossBow.MODID)
public class ModEvents {
    @SubscribeEvent
    public static void entityHurts(LivingDamageEvent.Post event) {
        LivingEntity living = event.getEntity();
        DamageSource source = event.getSource();
        Entity trueSource = source.getEntity();

        // triple bow strips invulnerableTime
        if (source.getMsgId().equals("arrow") && trueSource instanceof Player player) {

            if (player.getItemInHand(player.getUsedItemHand()).is(ModItems.TRIPLE_CROSSBOW.get())) {
                living.invulnerableTime = 0;
            }
        }
    }
}
