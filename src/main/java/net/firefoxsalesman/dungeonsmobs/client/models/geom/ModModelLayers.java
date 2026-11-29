package net.firefoxsalesman.dungeonsmobs.client.models.geom;

import dev.obscuria.fragmentum.api.client.ClientRegistrar;
import net.firefoxsalesman.dungeonsmobs.client.models.FungusSackModel;
import net.firefoxsalesman.dungeonsmobs.client.models.armor.VanguardShieldModel;
import net.firefoxsalesman.dungeonsmobs.client.models.blaze.WildfireModel;
import net.firefoxsalesman.dungeonsmobs.client.models.ender.EndersentModel;
import net.firefoxsalesman.dungeonsmobs.client.models.ender.EyeHolderEndersentModel;
import net.firefoxsalesman.dungeonsmobs.client.models.illager.ArmoredPillagerModel;
import net.firefoxsalesman.dungeonsmobs.client.models.illager.ArmoredVindicatorModel;
import net.firefoxsalesman.dungeonsmobs.client.models.illager.GeomancerModel;
import net.firefoxsalesman.dungeonsmobs.client.models.illager.IceologerModel;
import net.firefoxsalesman.dungeonsmobs.client.models.illager.IllagerBipedModel;
import net.firefoxsalesman.dungeonsmobs.client.models.illager.MageModel;
import net.firefoxsalesman.dungeonsmobs.client.models.illager.MountaineerModel;
import net.firefoxsalesman.dungeonsmobs.client.models.illager.RoyalGuardModel;
import net.firefoxsalesman.dungeonsmobs.client.models.illager.VindicatorChefModel;
import net.firefoxsalesman.dungeonsmobs.client.models.ocean.DrownedNecromancerModel;
import net.firefoxsalesman.dungeonsmobs.client.models.projectile.SnarelingGlobModel;
import net.firefoxsalesman.dungeonsmobs.client.models.redstone.RedstoneCubeModel;
import net.firefoxsalesman.dungeonsmobs.client.models.undead.NecromancerModel;
import net.firefoxsalesman.dungeonsmobs.client.models.undead.SkeletonVanguardModel;
import net.firefoxsalesman.dungeonsmobs.client.models.undead.SunkenSkeletonModel;
import net.firefoxsalesman.dungeonsmobs.utils.GeneralHelper;
import net.minecraft.client.model.geom.ModelLayerLocation;

public class ModModelLayers {
	public static ModelLayerLocation REDSTONE_CUBE = makeModelLayerLocation("redstone_cube_model");
	public static ModelLayerLocation SUNKEN_SKELETON = makeModelLayerLocation("sunken_skeleton_model");
	public static ModelLayerLocation SNARELING_GLOB = makeModelLayerLocation("snareling_glob_model");

	public static ModelLayerLocation BIPED_ILLAGER_MODEL = makeModelLayerLocation("biped_illager_model");

	public static ModelLayerLocation VANGUARD_SHIELD = makeModelLayerLocation("vanguard_shield_model");
	public static ModelLayerLocation FUNGUS_SACK = makeModelLayerLocation("fungus_sack_model");
	public static final ModelLayerLocation EYE_HOLDER_ENDERSENT_BODY = makeModelLayerLocation("endersent");
	public static final ModelLayerLocation ENDERSENT_BODY = makeModelLayerLocation("eyeless_endersent");
	public static final ModelLayerLocation WILDFIRE_BODY = makeModelLayerLocation("wildfire");
	public static final ModelLayerLocation VINDICATOR_CHEF_BODY = makeModelLayerLocation("vindicator_chef_model");
	public static final ModelLayerLocation ICEOLOGER_BODY = makeModelLayerLocation("iceologer_model");
	public static final ModelLayerLocation MAGE_BODY = makeModelLayerLocation("mage_model");
	public static final ModelLayerLocation MOUNTAINEER_BODY = makeModelLayerLocation("mountaineer_model");
	public static final ModelLayerLocation ROYAL_GUARD_BODY = makeModelLayerLocation("royal_guard_model");
	public static final ModelLayerLocation GEOMANCER_BODY = makeModelLayerLocation("geomancer_model");
	public static final ModelLayerLocation NECROMANCER_BODY = makeModelLayerLocation("necromancer_model");
	public static final ModelLayerLocation DROWNED_NECROMANCER_BODY = makeModelLayerLocation(
			"drowned_necromancer_model");
	public static final ModelLayerLocation SKELETON_VANGUARD_BODY = makeModelLayerLocation(
			"skeleton_vanguard_model");
	public static final ModelLayerLocation ARMORED_PILLAGER_BODY = makeModelLayerLocation(
			"armored_pillager_model");
	public static final ModelLayerLocation ARMORED_VINDICATOR_BODY = makeModelLayerLocation(
			"armored_vindicator_model");

	private static ModelLayerLocation makeModelLayerLocation(String name) {
		return new ModelLayerLocation(GeneralHelper.modLoc(name),
				"main");
	}

	public static void registerLayerDefinitions(ClientRegistrar registrar) {
		registrar.registerModelLayer(REDSTONE_CUBE, RedstoneCubeModel::createBodyLayer);
		registrar.registerModelLayer(SUNKEN_SKELETON, SunkenSkeletonModel::createBodyLayer);
		registrar.registerModelLayer(FUNGUS_SACK, FungusSackModel::createBackpackLayer);
		registrar.registerModelLayer(SNARELING_GLOB, SnarelingGlobModel::createLayer);
		registrar.registerModelLayer(BIPED_ILLAGER_MODEL, IllagerBipedModel::createBodyLayer);
		registrar.registerModelLayer(VANGUARD_SHIELD, VanguardShieldModel::createLayer);
		registrar.registerModelLayer(DROWNED_NECROMANCER_BODY, DrownedNecromancerModel::createBodyLayer);
		registrar.registerModelLayer(NECROMANCER_BODY, NecromancerModel::createBodyLayer);
		registrar.registerModelLayer(ARMORED_PILLAGER_BODY, ArmoredPillagerModel::createBodyLayer);
		registrar.registerModelLayer(ARMORED_VINDICATOR_BODY, ArmoredVindicatorModel::createBodyLayer);
		registrar.registerModelLayer(ROYAL_GUARD_BODY, RoyalGuardModel::createBodyLayer);
		registrar.registerModelLayer(MOUNTAINEER_BODY, MountaineerModel::createBodyLayer);
		registrar.registerModelLayer(GEOMANCER_BODY, GeomancerModel::createBodyLayer);
		registrar.registerModelLayer(VINDICATOR_CHEF_BODY, VindicatorChefModel::createBodyLayer);
		registrar.registerModelLayer(MAGE_BODY, MageModel::createBodyLayer);
		registrar.registerModelLayer(ICEOLOGER_BODY, IceologerModel::createBodyLayer);
		registrar.registerModelLayer(ENDERSENT_BODY, EndersentModel::createBodyLayer);
		registrar.registerModelLayer(EYE_HOLDER_ENDERSENT_BODY, EyeHolderEndersentModel::createBodyLayer);
		registrar.registerModelLayer(WILDFIRE_BODY, WildfireModel::createBodyLayer);
		registrar.registerModelLayer(SKELETON_VANGUARD_BODY, SkeletonVanguardModel::createBodyLayer);
	}
}
