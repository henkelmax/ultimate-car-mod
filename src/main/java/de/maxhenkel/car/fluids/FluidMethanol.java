package de.maxhenkel.car.fluids;

import de.maxhenkel.car.blocks.ModBlocks;
import de.maxhenkel.car.items.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class FluidMethanol extends CarFluid {

    protected FluidMethanol() {
        super("block.car.methanol", ModItems.METHANOL_BUCKET.key(), ModBlocks.METHANOL);
    }

    @Override
    public void applyEffects(Entity entity, BlockState state, Level worldIn, BlockPos pos) {
        if (entity instanceof Player) {
            Player player = (Player) entity;
            if (!player.getAbilities().instabuild && player.isEyeInFluid(ModFluidTags.BLINDING)) {
                player.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 1200, 0, true, false));
            }
        }
    }

}
