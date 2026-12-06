package de.maxhenkel.car;

import de.maxhenkel.car.blocks.tileentity.render.TileEntitySpecialRendererSign;
import de.maxhenkel.car.blocks.tileentity.render.TileEntitySpecialRendererSplitTank;
import de.maxhenkel.car.blocks.tileentity.render.TileEntitySpecialRendererTank;
import de.maxhenkel.car.blocks.tileentity.render.TileentitySpecialRendererGasStation;
import de.maxhenkel.car.blocks.tileentity.render.item.TankSpecialRenderer;
import de.maxhenkel.car.entity.model.GenericCarModel;
import de.maxhenkel.car.events.KeyEvents;
import de.maxhenkel.car.events.PlayerEvents;
import de.maxhenkel.car.events.RenderEvents;
import de.maxhenkel.car.events.SoundEvents;
import de.maxhenkel.car.fluids.ModFluidModels;
import de.maxhenkel.car.fluids.ModFluids;
import de.maxhenkel.car.gui.*;
import de.maxhenkel.corelib.client.obj.OBJModel;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterFluidModelsEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.registries.DeferredClientRegister;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.lwjgl.sdl.SDLScancode;

@Mod(value = CarMod.MODID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = CarMod.MODID, value = Dist.CLIENT)
public class CarModClient {

    private static final DeferredClientRegister.BlockEntityRenderers BLOCK_ENTITY_RENDERERS = new DeferredClientRegister.BlockEntityRenderers(CarMod.MODID);
    private static final DeferredClientRegister.EntityRenderers ENTITY_RENDERERS = new DeferredClientRegister.EntityRenderers(CarMod.MODID);
    private static final DeferredClientRegister.MenuScreen MENU_SCREENS = new DeferredClientRegister.MenuScreen(CarMod.MODID);
    private static final DeferredRegister<MapCodec<? extends SpecialModelRenderer.Unbaked<?>>> SPECIAL_MODEL_RENDERERS = DeferredRegister.create(ClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, CarMod.MODID);

    public static KeyMapping.Category KEY_CATEGORY_CAR;

    public static KeyMapping FORWARD_KEY;
    public static KeyMapping BACK_KEY;
    public static KeyMapping LEFT_KEY;
    public static KeyMapping RIGHT_KEY;

    public static KeyMapping CAR_GUI_KEY;
    public static KeyMapping START_KEY;
    public static KeyMapping HORN_KEY;
    public static KeyMapping CENTER_KEY;

    public CarModClient(IEventBus eventBus) {
        OBJModel.registerRenderPipeline(eventBus);
        BLOCK_ENTITY_RENDERERS.register(eventBus);
        ENTITY_RENDERERS.register(eventBus);
        MENU_SCREENS.register(eventBus);
        SPECIAL_MODEL_RENDERERS.register(eventBus);

        SPECIAL_MODEL_RENDERERS.register("tank", () -> TankSpecialRenderer.Unbaked.MAP_CODEC);

        BLOCK_ENTITY_RENDERERS.registerRenderer(CarMod.GAS_STATION_TILE_ENTITY_TYPE, TileentitySpecialRendererGasStation::new);
        BLOCK_ENTITY_RENDERERS.registerRenderer(CarMod.SPLIT_TANK_TILE_ENTITY_TYPE, TileEntitySpecialRendererSplitTank::new);
        BLOCK_ENTITY_RENDERERS.registerRenderer(CarMod.TANK_TILE_ENTITY_TYPE, c -> new TileEntitySpecialRendererTank(c.entityModelSet()));
        BLOCK_ENTITY_RENDERERS.registerRenderer(CarMod.SIGN_TILE_ENTITY_TYPE, TileEntitySpecialRendererSign::new);

        ENTITY_RENDERERS.registerRenderer(CarMod.CAR_ENTITY_TYPE, GenericCarModel::new);

        MENU_SCREENS.<ContainerBackmixReactor, GuiBackmixReactor>registerScreen(CarMod.BACKMIX_REACTOR_CONTAINER_TYPE, GuiBackmixReactor::new);
        MENU_SCREENS.<ContainerBlastFurnace, GuiBlastFurnace>registerScreen(CarMod.BLAST_FURNACE_CONTAINER_TYPE, GuiBlastFurnace::new);
        MENU_SCREENS.<ContainerCar, GuiCar>registerScreen(CarMod.CAR_CONTAINER_TYPE, GuiCar::new);
        MENU_SCREENS.<ContainerCarInventory, GuiCarInventory>registerScreen(CarMod.CAR_INVENTORY_CONTAINER_TYPE, GuiCarInventory::new);
        MENU_SCREENS.<ContainerCarWorkshopCrafting, GuiCarWorkshopCrafting>registerScreen(CarMod.CAR_WORKSHOP_CRAFTING_CONTAINER_TYPE, GuiCarWorkshopCrafting::new);
        MENU_SCREENS.<ContainerCarWorkshopRepair, GuiCarWorkshopRepair>registerScreen(CarMod.CAR_WORKSHOP_REPAIR_CONTAINER_TYPE, GuiCarWorkshopRepair::new);
        MENU_SCREENS.<ContainerFluidExtractor, GuiFluidExtractor>registerScreen(CarMod.FLUID_EXTRACTOR_CONTAINER_TYPE, GuiFluidExtractor::new);
        MENU_SCREENS.<ContainerGasStation, GuiGasStation>registerScreen(CarMod.GAS_STATION_CONTAINER_TYPE, GuiGasStation::new);
        MENU_SCREENS.<ContainerGasStationAdmin, GuiGasStationAdmin>registerScreen(CarMod.GAS_STATION_ADMIN_CONTAINER_TYPE, GuiGasStationAdmin::new);
        MENU_SCREENS.<ContainerGenerator, GuiGenerator>registerScreen(CarMod.GENERATOR_CONTAINER_TYPE, GuiGenerator::new);
        MENU_SCREENS.<ContainerLicensePlate, GuiLicensePlate>registerScreen(CarMod.LICENSE_PLATE_CONTAINER_TYPE, GuiLicensePlate::new);
        MENU_SCREENS.<ContainerOilMill, GuiOilMill>registerScreen(CarMod.OIL_MILL_CONTAINER_TYPE, GuiOilMill::new);
        MENU_SCREENS.<ContainerPainter, GuiPainter>registerScreen(CarMod.PAINTER_CONTAINER_TYPE, GuiPainter::new);
        MENU_SCREENS.<ContainerSign, GuiSign>registerScreen(CarMod.SIGN_CONTAINER_TYPE, GuiSign::new);
        MENU_SCREENS.<ContainerSplitTank, GuiSplitTank>registerScreen(CarMod.SPLIT_TANK_CONTAINER_TYPE, GuiSplitTank::new);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        NeoForge.EVENT_BUS.register(new RenderEvents());
        NeoForge.EVENT_BUS.register(new SoundEvents());
        NeoForge.EVENT_BUS.register(new KeyEvents());
        NeoForge.EVENT_BUS.register(new PlayerEvents());
    }

    @SubscribeEvent
    static void onRegisterKeyBinds(RegisterKeyMappingsEvent event) {
        KEY_CATEGORY_CAR = new KeyMapping.Category(Identifier.fromNamespaceAndPath(CarMod.MODID, "car"));
        event.registerCategory(KEY_CATEGORY_CAR);

        FORWARD_KEY = new KeyMapping("key.car_forward", SDLScancode.SDL_SCANCODE_W, KEY_CATEGORY_CAR);
        BACK_KEY = new KeyMapping("key.car_back", SDLScancode.SDL_SCANCODE_S, KEY_CATEGORY_CAR);
        LEFT_KEY = new KeyMapping("key.car_left", SDLScancode.SDL_SCANCODE_A, KEY_CATEGORY_CAR);
        RIGHT_KEY = new KeyMapping("key.car_right", SDLScancode.SDL_SCANCODE_D, KEY_CATEGORY_CAR);
        CAR_GUI_KEY = new KeyMapping("key.car_gui", SDLScancode.SDL_SCANCODE_I, KEY_CATEGORY_CAR);
        START_KEY = new KeyMapping("key.car_start", SDLScancode.SDL_SCANCODE_R, KEY_CATEGORY_CAR);
        HORN_KEY = new KeyMapping("key.car_horn", SDLScancode.SDL_SCANCODE_H, KEY_CATEGORY_CAR);
        CENTER_KEY = new KeyMapping("key.center_car", SDLScancode.SDL_SCANCODE_SPACE, KEY_CATEGORY_CAR);

        event.register(FORWARD_KEY);
        event.register(BACK_KEY);
        event.register(LEFT_KEY);
        event.register(RIGHT_KEY);
        event.register(CAR_GUI_KEY);
        event.register(START_KEY);
        event.register(HORN_KEY);
        event.register(CENTER_KEY);
    }

    @SubscribeEvent
    static void registerFluidModels(RegisterFluidModelsEvent event) {
        event.register(ModFluids.CANOLA_OIL, ModFluidModels.CANOLA_OIL_MODEL);
        event.register(ModFluids.METHANOL, ModFluidModels.METHANOL_MODEL);
        event.register(ModFluids.CANOLA_METHANOL_MIX, ModFluidModels.CANOLA_METHANOL_MIX_MODEL);
        event.register(ModFluids.GLYCERIN, ModFluidModels.GLYCERIN_MODEL);
        event.register(ModFluids.BIO_DIESEL, ModFluidModels.BIO_DIESEL_MODEL);
    }

}
