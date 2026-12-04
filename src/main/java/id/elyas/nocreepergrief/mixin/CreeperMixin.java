package id.elyas.nocreepergrief.mixin;

import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.level.Level;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Creeper.class)
public abstract class CreeperMixin {
    /** Only the block interaction changes; radius, damage and knockback stay vanilla. */
    @Redirect(
        method = "explodeCreeper",
        at = @At(
            value = "FIELD",
            target = "Lnet/minecraft/world/level/Level$ExplosionInteraction;MOB:Lnet/minecraft/world/level/Level$ExplosionInteraction;",
            opcode = Opcodes.GETSTATIC
        )
    )
    private Level.ExplosionInteraction nocreepergrief$keepBlocks() {
        return Level.ExplosionInteraction.NONE;
    }
}
