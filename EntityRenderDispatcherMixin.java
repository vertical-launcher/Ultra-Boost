package dev.ultraboost.mixin;

import dev.ultraboost.UltraBoostClient;
import net.minecraft.world.entity.Entity;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderDispatcher.class)
public class EntityRenderDispatcherMixin {

    @Inject(
        method = "shouldRender",
        at = @At("HEAD"),
        cancellable = true
    )
    private void ultraboost$culling(
        Entity entity,
        Frustum frustum,
        double x,
        double y,
        double z,
        CallbackInfoReturnable<Boolean> cir
    ) {
        if (!UltraBoostClient.ENTITY_CULLING) return;

        double dx = entity.getX() - x;
        double dy = entity.getY() - y;
        double dz = entity.getZ() - z;

        double distance = dx * dx + dy * dy + dz * dz;

        if (distance > UltraBoostClient.RENDER_DISTANCE
                * UltraBoostClient.RENDER_DISTANCE) {
            cir.setReturnValue(false);
        }
    }
}