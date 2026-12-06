package de.maxhenkel.car.fluids;

import de.maxhenkel.car.CarMod;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModFluids {

    private static final DeferredRegister<Fluid> FLUID_REGISTER = DeferredRegister.create(BuiltInRegistries.FLUID, CarMod.MODID);

    public static final DeferredHolder<Fluid, FluidCanolaOil> CANOLA_OIL = FLUID_REGISTER.register("canola_oil", FluidCanolaOil::new);
    public static final DeferredHolder<Fluid, FluidMethanol> METHANOL = FLUID_REGISTER.register("methanol", FluidMethanol::new);
    public static final DeferredHolder<Fluid, FluidCanolaMethanolMix> CANOLA_METHANOL_MIX = FLUID_REGISTER.register("canola_methanol_mix", FluidCanolaMethanolMix::new);
    public static final DeferredHolder<Fluid, FluidGlycerin> GLYCERIN = FLUID_REGISTER.register("glycerin", FluidGlycerin::new);
    public static final DeferredHolder<Fluid, FluidBioDiesel> BIO_DIESEL = FLUID_REGISTER.register("bio_diesel", FluidBioDiesel::new);

    public static void init(IEventBus eventBus) {
        FLUID_REGISTER.register(eventBus);
    }

}
