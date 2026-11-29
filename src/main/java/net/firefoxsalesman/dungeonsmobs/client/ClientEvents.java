package net.firefoxsalesman.dungeonsmobs.client;

import dev.obscuria.fragmentum.api.client.ClientRegistrar;
import dev.obscuria.fragmentum.api.client.FragmentumClientRegistry;
import dev.obscuria.fragmentum.api.registry.Deferred;
import net.firefoxsalesman.dungeonsmobs.DungeonsMobs;
import net.firefoxsalesman.dungeonsmobs.client.models.geom.ModModelLayers;
import net.firefoxsalesman.dungeonsmobs.client.models.illager.WindcallerModel;
import net.firefoxsalesman.dungeonsmobs.client.particle.CorruptedDustParticle;
import net.firefoxsalesman.dungeonsmobs.client.particle.CorruptedMagicParticle;
import net.firefoxsalesman.dungeonsmobs.client.particle.DustParticle;
import net.firefoxsalesman.dungeonsmobs.client.particle.ModParticleTypes;
import net.firefoxsalesman.dungeonsmobs.client.renderer.EmptyRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.blaze.WildfireRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.creeper.IcyCreeperRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.ender.BlastlingRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.ender.EndersentRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.ender.EyeHolderEndersentRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.ender.SnarelingRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.ender.WatchlingRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.golem.SquallGolemRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.illager.ArmoredPillagerRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.illager.ArmoredVindicatorRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.illager.DefaultIllagerRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.illager.GeomancerRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.illager.IceologerRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.illager.MageRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.illager.MountaineerRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.illager.RoyalGuardRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.illager.VindicatorChefRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.jungle.LeapleafRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.jungle.PoisonQuillVineRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.jungle.QuickGrowingVineRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.jungle.WhispererRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.piglin.CustomPiglinRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.projectile.BlueNethershroomRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.projectile.CobwebProjectileRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.projectile.DrownedNecromancerOrbRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.projectile.MageMissileRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.projectile.OrbProjectileRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.projectile.PoisonQuillRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.projectile.SlimeballRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.projectile.SnarelingGlobRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.redstone.MooshroomMonstrosityProjectileRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.redstone.MooshroomMonstrosityRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.redstone.RedstoneCubeRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.redstone.RedstoneGolemRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.redstone.RedstoneMineRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.redstone.RedstoneMonstrosityProjectileRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.redstone.RedstoneMonstrosityRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.slime.ConjuredSlimeRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.summonables.GeomancerBombRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.summonables.GeomancerWallRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.summonables.IceCloudRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.summonables.KelpTrapRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.summonables.SimpleTrapRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.summonables.TridentStormRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.summonables.WindcallerTornadoRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.summonables.WraithFireRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.undead.CustomSkeletonRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.undead.CustomZombieRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.undead.NecromancerRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.undead.SkeletonVanguardRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.undead.WraithRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.water.DrownedNecromancerRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.water.PoisonAnemoneRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.water.QuickGrowingKelpRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.water.SunkenSkeletonRenderer;
import net.firefoxsalesman.dungeonsmobs.client.renderer.water.WavewhispererRenderer;
import net.firefoxsalesman.dungeonsmobs.entity.ModEntities;
import net.firefoxsalesman.dungeonsmobs.items.shield.CustomISTER;
import net.firefoxsalesman.dungeonsmobs.mod.ModBlocks;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.DyeColor;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = DungeonsMobs.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientEvents {
	@SubscribeEvent
	public static void clientInit(FMLClientSetupEvent event) {
		ItemBlockRenderTypes.setRenderLayer(ModBlocks.MAGIC_FIRE.get(), RenderType.cutout());
	}

	public static void init() {
		ClientRegistrar registrar = FragmentumClientRegistry.INSTANCE.registrar(DungeonsMobs.MOD_ID);
		registerEntityRenderers(registrar);
		ModModelLayers.registerLayerDefinitions(registrar);
	}

	private static void registerEntityRenderers(ClientRegistrar registrar) {
		registrar.registerEntityRenderer(ModEntities.JUNGLE_ZOMBIE.as(), CustomZombieRenderer::new);
		registrar.registerEntityRenderer(ModEntities.FROZEN_ZOMBIE.as(), CustomZombieRenderer::new);
		// To match Husk proportions found in MCD
		registrar.registerEntityRenderer(Deferred.Companion.create(() -> Holder.direct(EntityType.HUSK)).as(),
				CustomZombieRenderer::new);

		registrar.registerEntityRenderer(ModEntities.MOSSY_SKELETON.as(), CustomSkeletonRenderer::new);
		registrar.registerEntityRenderer(ModEntities.NECROMANCER.as(), NecromancerRenderer::new);
		registrar.registerEntityRenderer(ModEntities.SKELETON_VANGUARD.as(), SkeletonVanguardRenderer::new);

		registrar.registerEntityRenderer(ModEntities.ROYAL_GUARD.as(), RoyalGuardRenderer::new);
		registrar.registerEntityRenderer(ModEntities.MOUNTAINEER.as(), MountaineerRenderer::new);
		registrar.registerEntityRenderer(ModEntities.ARMORED_PILLAGER.as(),
				ArmoredPillagerRenderer::new);
		registrar.registerEntityRenderer(ModEntities.ARMORED_VINDICATOR.as(),
				ArmoredVindicatorRenderer::new);
		registrar.registerEntityRenderer(ModEntities.VINDICATOR_CHEF.as(), VindicatorChefRenderer::new);
		registrar.registerEntityRenderer(ModEntities.ICEOLOGER.as(), IceologerRenderer::new);
		registrar.registerEntityRenderer(ModEntities.GEOMANCER.as(), GeomancerRenderer::new);
		registrar.registerEntityRenderer(ModEntities.MAGE.as(), MageRenderer::new);
		registrar.registerEntityRenderer(ModEntities.MAGE_CLONE.as(), MageRenderer::new);
		registrar.registerEntityRenderer(ModEntities.WINDCALLER.as(),
				manager -> new DefaultIllagerRenderer<>(manager, new WindcallerModel()));

		registrar.registerEntityRenderer(ModEntities.REDSTONE_CUBE.as(), RedstoneCubeRenderer::new);
		registrar.registerEntityRenderer(ModEntities.REDSTONE_GOLEM.as(), RedstoneGolemRenderer::new);
		registrar.registerEntityRenderer(ModEntities.REDSTONE_MONSTROSITY.as(),
				RedstoneMonstrosityRenderer::new);
		registrar.registerEntityRenderer(ModEntities.MOOSHROOM_MONSTROSITY.as(),
				MooshroomMonstrosityRenderer::new);

		registrar.registerEntityRenderer(ModEntities.WHISPERER.as(), WhispererRenderer::new);
		registrar.registerEntityRenderer(ModEntities.LEAPLEAF.as(), LeapleafRenderer::new);
		registrar.registerEntityRenderer(ModEntities.POISON_QUILL_VINE.as(), PoisonQuillVineRenderer::new);
		registrar.registerEntityRenderer(ModEntities.QUICK_GROWING_VINE.as(), QuickGrowingVineRenderer::new);

		registrar.registerEntityRenderer(ModEntities.POISON_QUILL.as(), PoisonQuillRenderer::new);
		registrar.registerEntityRenderer(ModEntities.MAGE_MISSILE.as(), MageMissileRenderer::new);

		registrar.registerEntityRenderer(ModEntities.ICY_CREEPER.as(), IcyCreeperRenderer::new);

		registrar.registerEntityRenderer(ModEntities.WRAITH.as(), WraithRenderer::new);

		registrar.registerEntityRenderer(ModEntities.CONJURED_SLIME.as(), ConjuredSlimeRenderer::new);

		registrar.registerEntityRenderer(ModEntities.SIMPLE_TRAP.as(), SimpleTrapRenderer::new);
		registrar.registerEntityRenderer(ModEntities.KELP_TRAP.as(), KelpTrapRenderer::new);

		registrar.registerEntityRenderer(ModEntities.WAVEWHISPERER.as(), WavewhispererRenderer::new);
		registrar.registerEntityRenderer(ModEntities.POISON_ANEMONE.as(), PoisonAnemoneRenderer::new);
		registrar.registerEntityRenderer(ModEntities.QUICK_GROWING_KELP.as(), QuickGrowingKelpRenderer::new);
		registrar.registerEntityRenderer(ModEntities.DROWNED_NECROMANCER.as(),
				DrownedNecromancerRenderer::new);
		registrar.registerEntityRenderer(ModEntities.SUNKEN_SKELETON.as(), SunkenSkeletonRenderer::new);

		registrar.registerEntityRenderer(ModEntities.SQUALL_GOLEM.as(), SquallGolemRenderer::new);

		registrar.registerEntityRenderer(Deferred.Companion.create(() -> Holder.direct(EntityType.PIGLIN)).as(),
				manager -> new CustomPiglinRenderer(manager, ModelLayers.PIGLIN,
						ModelLayers.PIGLIN_INNER_ARMOR, ModelLayers.PIGLIN_OUTER_ARMOR, false,
						false));
		registrar.registerEntityRenderer(
				Deferred.Companion.create(() -> Holder.direct(EntityType.ZOMBIFIED_PIGLIN)).as(),
				manager -> new CustomPiglinRenderer(manager, ModelLayers.ZOMBIFIED_PIGLIN,
						ModelLayers.ZOMBIFIED_PIGLIN_INNER_ARMOR,
						ModelLayers.ZOMBIFIED_PIGLIN_OUTER_ARMOR, true, false));
		registrar.registerEntityRenderer(ModEntities.FUNGUS_THROWER.as(),
				manager -> new CustomPiglinRenderer(manager, ModelLayers.PIGLIN,
						ModelLayers.PIGLIN_INNER_ARMOR, ModelLayers.PIGLIN_OUTER_ARMOR, false,
						true));
		registrar.registerEntityRenderer(ModEntities.ZOMBIFIED_FUNGUS_THROWER.as(),
				manager -> new CustomPiglinRenderer(manager, ModelLayers.ZOMBIFIED_PIGLIN,
						ModelLayers.ZOMBIFIED_PIGLIN_INNER_ARMOR,
						ModelLayers.ZOMBIFIED_PIGLIN_OUTER_ARMOR, true, true));

		registrar.registerEntityRenderer(ModEntities.NECROMANCER_ORB.as(), OrbProjectileRenderer::new);
		registrar.registerEntityRenderer(ModEntities.DROWNED_NECROMANCER_ORB.as(),
				DrownedNecromancerOrbRenderer::new);

		registrar.registerEntityRenderer(ModEntities.TRIDENT_STORM.as(), TridentStormRenderer::new);

		registrar.registerEntityRenderer(ModEntities.ENDERSENT.as(), EndersentRenderer::new);
		registrar.registerEntityRenderer(ModEntities.ENDERSENT_EYE_HOLDER.as(),
				EyeHolderEndersentRenderer::new);
		registrar.registerEntityRenderer(ModEntities.BLASTLING.as(), BlastlingRenderer::new);
		registrar.registerEntityRenderer(ModEntities.WATCHLING.as(), WatchlingRenderer::new);
		registrar.registerEntityRenderer(ModEntities.SNARELING.as(), SnarelingRenderer::new);

		registrar.registerEntityRenderer(ModEntities.WILDFIRE.as(), WildfireRenderer::new);

		registrar.registerEntityRenderer(ModEntities.ICE_CLOUD.as(), IceCloudRenderer::new);
		registrar.registerEntityRenderer(ModEntities.REDSTONE_MINE.as(), RedstoneMineRenderer::new);
		registrar.registerEntityRenderer(ModEntities.REDSTONE_MONSTROSITY_PROJECTILE.as(),
				RedstoneMonstrosityProjectileRenderer::new);
		registrar.registerEntityRenderer(ModEntities.MOOSHROOM_MONSTROSITY_PROJECTILE.as(),
				MooshroomMonstrosityProjectileRenderer::new);
		registrar.registerEntityRenderer(ModEntities.TORNADO.as(), WindcallerTornadoRenderer::new);
		registrar.registerEntityRenderer(ModEntities.WINDCALLER_BLAST_PROJECTILE.as(), EmptyRenderer::new);

		registrar.registerEntityRenderer(ModEntities.WRAITH_FIRE.as(), WraithFireRenderer::new);

		registrar.registerEntityRenderer(ModEntities.BLASTLING_BULLET.as(),
				(manager) -> new OrbProjectileRenderer(manager, 0xFFFF93F7, false));
		registrar.registerEntityRenderer(ModEntities.SNARELING_GLOB.as(), SnarelingGlobRenderer::new);
		registrar.registerEntityRenderer(ModEntities.SLIMEBALL.as(), SlimeballRenderer::new);
		registrar.registerEntityRenderer(ModEntities.COBWEB_PROJECTILE.as(), CobwebProjectileRenderer::new);
		registrar.registerEntityRenderer(ModEntities.BLUE_NETHERSHROOM.as(), BlueNethershroomRenderer::new);
		registrar.registerEntityRenderer(ModEntities.GEOMANCER_WALL.as(), GeomancerWallRenderer::new);
		registrar.registerEntityRenderer(ModEntities.GEOMANCER_BOMB.as(), GeomancerBombRenderer::new);

		registrar.registerEntityRenderer(ModEntities.AREA_DAMAGE.as(), EmptyRenderer::new);

	}

	@SubscribeEvent(priority = EventPriority.LOWEST)
	public static void onParticleFactory(RegisterParticleProvidersEvent event) {
		Minecraft.getInstance().particleEngine.register(ModParticleTypes.DUST.get(),
				DustParticle.Factory::new);
		Minecraft.getInstance().particleEngine.register(ModParticleTypes.CORRUPTED_MAGIC.get(),
				CorruptedMagicParticle.Factory::new);
		Minecraft.getInstance().particleEngine.register(ModParticleTypes.CORRUPTED_DUST.get(),
				CorruptedDustParticle.Factory::new);
	}

	@SubscribeEvent
	public static void onClientSetup(ModelEvent.RegisterAdditional event) {
		event.register(CustomISTER.getTridentMRL(DyeColor.YELLOW, false));
		event.register(CustomISTER.getTridentMRL(DyeColor.PURPLE, false));
		event.register(CustomISTER.getTridentMRL(DyeColor.YELLOW, true));
		event.register(CustomISTER.getTridentMRL(DyeColor.PURPLE, true));
	}
}
