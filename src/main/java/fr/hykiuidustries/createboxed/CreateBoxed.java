package fr.hykiuidustries.createboxed;

import com.mojang.logging.LogUtils;
import fr.hykiuidustries.createboxed.modules.ModuleLoader;
import fr.hykiuidustries.createboxed.modules.ServiceRegistry;
import fr.hykiuidustries.createboxed.plot.PlotModule;
import fr.hykiuidustries.createboxed.team.TeamsModule;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;

import java.nio.file.Path;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(CreateBoxed.MOD_ID)
public class CreateBoxed {
    public static final String MOD_ID = "createboxed";

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MOD_ID);

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(
        Registries.CREATIVE_MODE_TAB,
        MOD_ID
    );

    private static final Logger LOGGER = LogUtils.getLogger();
    private final ModuleLoader loader;

    public CreateBoxed(IEventBus modEventBus, ModContainer container) {
        BLOCKS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);
        ModItems.register(modEventBus);
        modEventBus.addListener(this::addCreative);
        modEventBus.addListener(this::onCommonSetup);

        Path baseFolder = FMLPaths.CONFIGDIR.get().resolve(MOD_ID);

        ServiceRegistry services = new ServiceRegistry();
        this.loader = new ModuleLoader(services, LOGGER, baseFolder);
        loader.register(new PlotModule());
        loader.register(new TeamsModule());

        container.registerConfig(ModConfig.Type.COMMON, loader.buildConfig());
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {

            event.accept(ModItems.GEODE);

            event.accept(ModItems.RAW_BRASS_NUGGET_ORE);
            event.accept(ModItems.RAW_DIAMOND_NUGGET_ORE);
            event.accept(ModItems.RAW_EMERALD_NUGGET_ORE);
            event.accept(ModItems.RAW_IRON_NUGGET_ORE);
            event.accept(ModItems.RAW_GOLD_NUGGET_ORE);
            event.accept(ModItems.RAW_COPPER_NUGGET_ORE);
            event.accept(ModItems.RAW_ZINC_NUGGET_ORE);
            event.accept(ModItems.RAW_LAPIS_NUGGET_ORE);
            event.accept(ModItems.RAW_QUARTZ_NUGGET_ORE);
            event.accept(ModItems.RAW_ROSE_GOLD_NUGGET_ORE);

            event.accept(ModItems.RAW_BRASS_CHUNK_ORE);
            event.accept(ModItems.RAW_DIAMOND_CHUNK_ORE);
            event.accept(ModItems.RAW_EMERALD_CHUNK_ORE);
            event.accept(ModItems.RAW_IRON_CHUNK_ORE);
            event.accept(ModItems.RAW_GOLD_CHUNK_ORE);
            event.accept(ModItems.RAW_COPPER_CHUNK_ORE);
            event.accept(ModItems.RAW_ZINC_CHUNK_ORE);
            event.accept(ModItems.RAW_LAPIS_CHUNK_ORE);
            event.accept(ModItems.RAW_QUARTZ_CHUNK_ORE);
            event.accept(ModItems.RAW_ROSE_GOLD_CHUNK_ORE);
        }
    }

    private void onCommonSetup(FMLCommonSetupEvent event) {
        loader.enableAll();
    }
}