package baguchi.twilight_crossbow.mixin.client;

import baguchi.twilight_crossbow.init.ModItems;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import org.spongepowered.asm.mixin.Mixin;
import twilightforest.client.model.entity.NoopModel;
import twilightforest.client.renderer.entity.SnowGuardianRenderer;
import twilightforest.entity.monster.SnowGuardian;

@Mixin(SnowGuardianRenderer.class)
public abstract class SnowGuardianRendererMixin extends HumanoidMobRenderer<SnowGuardian, HumanoidRenderState, NoopModel<HumanoidRenderState>> {

    public SnowGuardianRendererMixin(EntityRendererProvider.Context context, NoopModel<HumanoidRenderState> model, float shadow) {
        super(context, model, shadow);
    }

    @Override
    protected HumanoidModel.ArmPose getArmPose(SnowGuardian mob, HumanoidArm arm) {
        ItemStack itemHeldByArm = mob.getItemHeldByArm(arm);
        if (itemHeldByArm.is(ModItems.ICE_CROSSBOW) || itemHeldByArm.is(ModItems.ENDER_CROSSBOW) || itemHeldByArm.is(ModItems.TRIPLE_CROSSBOW) || itemHeldByArm.is(ModItems.SEEKER_CROSSBOW)) {
            if (mob.getUseItemRemainingTicks() > 0) {
                ItemUseAnimation anim = itemHeldByArm.getUseAnimation();
                if (anim == ItemUseAnimation.CROSSBOW) {
                    return HumanoidModel.ArmPose.CROSSBOW_CHARGE;
                }
            }
        }
        return super.getArmPose(mob, arm);
    }

}
