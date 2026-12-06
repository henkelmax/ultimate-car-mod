package de.maxhenkel.car.fluids;

import de.maxhenkel.car.blocks.ModBlocks;
import de.maxhenkel.car.items.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class FluidCanolaMethanolMix extends CarFluid {

    protected FluidCanolaMethanolMix() {
        super("block.car.canola_methanol_mix", ModItems.CANOLA_METHANOL_MIX_BUCKET.key(), ModBlocks.CANOLA_METHANOL_MIX);
    }

    @Override
    public void applyEffects(Entity entity, BlockState state, Level worldIn, BlockPos pos) {

    }
}
