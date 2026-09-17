package io.github.xfacthd.microredstone.common.datagen;

import io.github.xfacthd.microredstone.MicroRedstone;
import io.github.xfacthd.microredstone.common.datagen.providers.MRBlockModelProvider;
import io.github.xfacthd.microredstone.common.datagen.providers.MRItemModelProvider;
import io.github.xfacthd.microredstone.common.datagen.providers.MRLanguageProvider;
import io.github.xfacthd.microredstone.common.datagen.providers.MRRecipeProvider;
import io.github.xfacthd.microredstone.common.datagen.providers.MRSpriteSourceProvider;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.data.recipes.RecipeProvider;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@Mod(MicroRedstone.MOD_ID)
public final class GeneratorHandler {
    public GeneratorHandler(IEventBus modBus) {
        modBus.addListener(GeneratorHandler::onGatherData);
    }

    private static void onGatherData(GatherDataEvent.Client event) {
        event.createReloadableRegistryObjects(
                new RegistrySetBuilder()
                        .add(RecipeProvider.asBootstrap(MRRecipeProvider::new))
        );

        event.createProvider(MRBlockModelProvider::new);
        event.createProvider(MRItemModelProvider::new);
        event.createProvider(MRSpriteSourceProvider::new);
        event.createProvider(MRLanguageProvider::new);
    }
}
