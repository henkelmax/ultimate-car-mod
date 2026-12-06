package de.maxhenkel.car.loottable;

import com.mojang.serialization.*;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import de.maxhenkel.car.CarMod;
import de.maxhenkel.car.blocks.tileentity.TileEntityTank;
import net.minecraft.core.Holder;
import net.minecraft.util.context.ContextKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.SimpleFluidContent;

import java.util.Optional;
import java.util.Set;

public class CopyFluid extends LootItemConditionalFunction.ContextUser {

    public static final MapCodec<CopyFluid> CODEC = RecordCodecBuilder.mapCodec(instance -> commonFields(instance).apply(instance, CopyFluid::new));

    protected CopyFluid(Optional<Holder<LootItemCondition>> condition) {
        super(condition);
    }

    @Override
    public MapCodec<? extends LootItemConditionalFunction.ContextUser> codec() {
        return CODEC;
    }

    @Override
    public ItemStack run(ItemStack stack, LootContext context) {
        BlockEntity tileEntity = context.getOptional(LootContextParams.BLOCK_ENTITY);
        if (!(tileEntity instanceof TileEntityTank tank)) {
            return stack;
        }
        FluidStack fluid = tank.getFluid();
        if (fluid.isEmpty()) {
            return stack;
        }
        stack.set(CarMod.FLUID_STACK_DATA_COMPONENT, SimpleFluidContent.copyOf(fluid));
        return stack;
    }

    @Override
    public Set<ContextKey<?>> getRequiredParams() {
        return Set.of(LootContextParams.BLOCK_ENTITY);
    }

}
