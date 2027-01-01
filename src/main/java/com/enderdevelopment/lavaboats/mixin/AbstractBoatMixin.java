package com.enderdevelopment.lavaboats.mixin;

import com.enderdevelopment.lavaboats.LavaBoatsMod;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Boats are normally destroyed by lava damage. This mixin delays the first
 * lava damage tick, so a boat entering lava stays intact for 5 game ticks
 * before taking lava damage as usual.
 */
@Mixin(AbstractBoat.class)
public abstract class AbstractBoatMixin {

    @Shadow
    public abstract int getRemainingFireTicks();

    @Shadow
    public int tickCount;

    /**
     * Tick count at which the boat entered lava; -1 means it has not touched
     * lava since it was spawned.
     */
    private int lava_boats$lavaEntryTick = -1;

    @Inject(method = "lavaHurt", at = @At("HEAD"), cancellable = true)
    private void lava_boats$delayLavaDamage(CallbackInfo ci) {
        if (this.lava_boats$lavaEntryTick < 0) {
            // First contact with lava: start the 5-tick protection window.
            this.lava_boats$lavaEntryTick = this.tickCount;
        }
        if (this.tickCount - this.lava_boats$lavaEntryTick < LavaBoatsMod.LAVA_GRACE_TICKS) {
            // Within the grace window: suppress lava damage and burning.
            ((AbstractBoat) (Object) this).clearFire();
            ci.cancel();
        }
    }
}
