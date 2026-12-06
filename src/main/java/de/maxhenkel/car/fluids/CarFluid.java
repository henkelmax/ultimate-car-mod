package de.maxhenkel.car.fluids;

import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.LiquidBlock;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;

import java.util.function.Supplier;

public abstract class CarFluid extends BaseFlowingFluid implements IEffectApplyable {

    public CarFluid(String descriptionId, ResourceKey<Item> bucket, Supplier<? extends LiquidBlock> block) {
        super(Properties.of()
                .bucketItem(bucket)
                .soundEvent(SoundEvents.BUCKET_FILL)
                .explosionResistance(1F)
                .descriptionId(descriptionId)
                .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)
                .sound(SoundActions.FLUID_VAPORIZE, SoundEvents.FIRE_EXTINGUISH), block);
    }

}
