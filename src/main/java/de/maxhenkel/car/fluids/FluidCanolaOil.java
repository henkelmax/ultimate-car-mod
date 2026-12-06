package de.maxhenkel.car.fluids;

import de.maxhenkel.car.blocks.ModBlocks;
import de.maxhenkel.car.items.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class FluidCanolaOil extends CarFluid {

    protected FluidCanolaOil() {
        super("block.car.canola_oil", ModItems.CANOLA_OIL_BUCKET.key(), ModBlocks.CANOLA_OIL);
    }

    @Override
    public void applyEffects(Entity entity, BlockState state, Level worldIn, BlockPos pos) {

    }
}
