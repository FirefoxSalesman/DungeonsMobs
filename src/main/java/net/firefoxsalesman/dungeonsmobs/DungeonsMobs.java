package net.firefoxsalesman.dungeonsmobs;

import java.util.List;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import dev.obscuria.fragmentum.api.registry.Deferred;
import dev.obscuria.fragmentum.api.registry.FragmentumRegistry;
import dev.obscuria.fragmentum.api.registry.Registrar;
import net.firefoxsalesman.dungeonslibs.client.ClientProxy;
import net.firefoxsalesman.dungeonslibs.network.CommonProxy;
import net.firefoxsalesman.dungeonslibs.utils.ModHelper;
import net.firefoxsalesman.dungeonsmobs.capabilities.ModCapabilities;
import net.firefoxsalesman.dungeonsmobs.client.ClientEvents;
import net.firefoxsalesman.dungeonsmobs.client.ModItemModelProperties;
import net.firefoxsalesman.dungeonsmobs.client.particle.ModParticleTypes;
import net.firefoxsalesman.dungeonsmobs.config.DungeonsMobsConfig;
import net.firefoxsalesman.dungeonsmobs.entity.ModEntities;
import net.firefoxsalesman.dungeonsmobs.mod.ModBlockEntities;
import net.firefoxsalesman.dungeonsmobs.mod.ModBlocks;
import net.firefoxsalesman.dungeonsmobs.mod.ModEffects;
import net.firefoxsalesman.dungeonsmobs.mod.ModItems;
import net.firefoxsalesman.dungeonsmobs.mod.ModMobEnchants;
import net.firefoxsalesman.dungeonsmobs.mod.ModStructureModifiers;
import net.firefoxsalesman.dungeonsmobs.utils.GeneralHelper;
import net.firefoxsalesman.dungeonsmobs.worldgen.EntitySpawnPlacement;
import net.firefoxsalesman.dungeonsmobs.worldgen.RaidEntries;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig.Type;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(DungeonsMobs.MOD_ID)
public class DungeonsMobs {
	// Define mod id in a common place for everything to reference
	public static final String MOD_ID = "dungeonsmobs";
	// Directly reference a slf4j logger
	public static final Logger LOGGER = LogUtils.getLogger();
	public static CommonProxy PROXY;
	public static Registrar REGISTRAR = FragmentumRegistry.INSTANCE.registrar(MOD_ID);

	public DungeonsMobs() {
		PROXY = DistExecutor.safeRunForDist(() -> ClientProxy::new, () -> CommonProxy::new);
		ModLoadingContext.get().registerConfig(Type.COMMON, DungeonsMobsConfig.COMMON_SPEC,
				"dungeons-mobs-common.toml");
		FMLJavaModLoadingContext.get().getModEventBus().addListener(this::setup);
		FMLJavaModLoadingContext.get().getModEventBus().addListener(this::doClientStuff);

		IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
		ModSoundEvents.init();
		ModEffects.init();

		modEventBus.addListener(this::commonSetup);
		ModEntities.init();
		ModItems.init();
		ModBlocks.init();
		ModBlockEntities.init();
		ModParticleTypes.init();

		ModCapabilities.setupCapabilities();
		ClientEvents.init();

		ModHelper.ENCHANTWITHMOB.runIfLoaded(() -> () -> ModMobEnchants.register(modEventBus));
		MinecraftForge.EVENT_BUS.register(this);
		modEventBus.addListener(this::addCreative);
		ModStructureModifiers.register(modEventBus);
	}

	private void commonSetup(final FMLCommonSetupEvent event) {
	}

	private void addCreative(BuildCreativeModeTabContentsEvent event) {
		if (event.getTabKey() == CreativeModeTabs.COMBAT)
			ModItems.getEntries().forEach((Deferred<Item> item) -> event.accept(item));
		if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS)
			ModEntities.getEntries().forEach((Deferred<Item> item) -> {
				boolean idMatches = false;
				for (String s : List.of("wraith", "necromancer"))
					if (item.holder().is(GeneralHelper.modLoc(s + "_spawn_egg")))
						idMatches = true;
				if (!(ModHelper.GOETY.isLoaded() && idMatches))
					event.accept(item);
			});
	}

	private void setup(final FMLCommonSetupEvent event) {
		event.enqueueWork(EntitySpawnPlacement::createPlacementTypes);
		event.enqueueWork(EntitySpawnPlacement::initSpawnPlacements);
		event.enqueueWork(RaidEntries::initWaveMemberEntries);
	}

	// You can use SubscribeEvent and let the Event Bus discover methods to call
	@SubscribeEvent
	public void onServerStarting(ServerStartingEvent event) {
	}

	private void doClientStuff(final FMLClientSetupEvent event) {
		// ITEM MODEL PROPERTIES
		event.enqueueWork(ModItemModelProperties::registerProperties);
	}

	// You can use EventBusSubscriber to automatically register all static methods
	// in the class annotated with @SubscribeEvent
	@Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
	public static class ClientModEvents {
		@SubscribeEvent
		public static void onClientSetup(FMLClientSetupEvent event) {
		}
	}
}
