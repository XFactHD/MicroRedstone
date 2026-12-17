package io.github.xfacthd.microredstone.client;

import com.mojang.serialization.MapCodec;
import io.github.xfacthd.microredstone.MicroRedstone;
import io.github.xfacthd.microredstone.client.model.UnbakedMicrochipModel;
import io.github.xfacthd.microredstone.client.net.ClientNetworkHandler;
import io.github.xfacthd.microredstone.client.screen.microchip.MicrochipCircuitScreen;
import io.github.xfacthd.microredstone.client.screen.workbench.CircuitWorkbenchScreen;
import io.github.xfacthd.microredstone.client.screen.microchip.MicrochipScreen;
import io.github.xfacthd.microredstone.client.texture.AreaMaskSource;
import io.github.xfacthd.microredstone.client.texture.PortOverlaySource;
import io.github.xfacthd.microredstone.client.texture.StackingSource;
import io.github.xfacthd.microredstone.common.MRContent;
import io.github.xfacthd.microredstone.common.data.library.ClientCircuitLibrary;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.texture.atlas.SpriteSource;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.model.block.CustomUnbakedBlockStateModel;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.client.registries.NeoForgeClientRegistries;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(value = MicroRedstone.MOD_ID, dist = Dist.CLIENT)
public final class MRClient {
    private static final DependentDeferredRegister.MenuScreen MENU_SCREENS = DependentDeferredRegister.createMenuScreens(MicroRedstone.MOD_ID);
    private static final DeferredRegister<MapCodec<? extends SpriteSource>> SPRITE_SOURCES = register(ClientRegistries.SPRITE_SOURCE_TYPE);
    private static final DeferredRegister<MapCodec<? extends CustomUnbakedBlockStateModel>> BLOCK_STATE_MODELS = register(NeoForgeClientRegistries.Keys.BLOCK_STATE_MODEL_TYPE);

    public MRClient(IEventBus modBus) {
        MENU_SCREENS.register(modBus);
        SPRITE_SOURCES.register(modBus);
        BLOCK_STATE_MODELS.register(modBus);

        MENU_SCREENS.registerScreen(MRContent.MENU_TYPE_MICROCHIP, MicrochipScreen::new);
        MENU_SCREENS.registerScreen(MRContent.MENU_TYPE_MICROCHIP_CIRCUIT, MicrochipCircuitScreen::new);
        MENU_SCREENS.registerScreen(MRContent.MENU_TYPE_CIRCUIT_WORKBENCH, CircuitWorkbenchScreen::new);

        SPRITE_SOURCES.register("mask", () -> AreaMaskSource.CODEC);
        SPRITE_SOURCES.register("port_overlay", () -> PortOverlaySource.CODEC);
        SPRITE_SOURCES.register("stacking", () -> StackingSource.CODEC);

        BLOCK_STATE_MODELS.register("microchip", () -> UnbakedMicrochipModel.CODEC);

        modBus.addListener(ClientNetworkHandler::onRegisterClientPayloadHandlers);

        NeoForge.EVENT_BUS.addListener(ClientCircuitLibrary::onPlayerDisconnect);
    }

    private static <T> DeferredRegister<T> register(ResourceKey<Registry<T>> key) {
        return DeferredRegister.create(key, MicroRedstone.MOD_ID);
    }
}
