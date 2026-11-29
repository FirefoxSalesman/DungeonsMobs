package net.firefoxsalesman.dungeonsmobs.config;

import java.util.List;
import java.util.Set;

import com.google.common.collect.Lists;

import dev.obscuria.fragmentum.api.config.ConfigBuilder;
import dev.obscuria.fragmentum.api.config.Configurable;
import net.firefoxsalesman.dungeonsmobs.DungeonsMobs;

public class DungeonsMobsConfig {

	public static Configurable<List<? extends String>> REDSTONE_MONSTROSITY_MOB_SUMMONS;
	public static Configurable<List<? extends String>> MOOSHROOM_MONSTROSITY_MOB_SUMMONS;
	public static Configurable<List<? extends String>> WILDFIRE_MOB_SUMMONS;
	public static Configurable<List<? extends String>> ENDERSENT_MOB_SUMMONS;
	public static Configurable<List<? extends String>> NECROMANCER_MOB_SUMMONS;
	public static Configurable<List<? extends String>> DROWNED_NECROMANCER_MOB_SUMMONS;

	public static Configurable<Boolean> ENABLE_ICY_CREEPER_GRIEFING;
	public static Configurable<Boolean> ENABLE_BIOME_SPECIFIC_RAIDERS;
	public static Configurable<Boolean> ENABLE_ARMORED_PILLAGERS_IN_RAIDS;
	public static Configurable<Boolean> ENABLE_ARMORED_VINDICATORS_IN_RAIDS;
	public static Configurable<Boolean> ENABLE_MOUNTAINEERS_IN_RAIDS;
	public static Configurable<Boolean> ENABLE_ROYAL_GUARDS_IN_RAIDS;
	public static Configurable<Boolean> ENABLE_GEOMANCERS_IN_RAIDS;
	public static Configurable<Boolean> ENABLE_MAGES_IN_RAIDS;
	public static Configurable<Boolean> ENABLE_ILLUSIONERS_IN_RAIDS;
	public static Configurable<Boolean> ENABLE_ICEOLOGERS_IN_RAIDS;
	public static Configurable<Boolean> ENABLE_WINDCALLERS_IN_RAIDS;
	public static Configurable<Boolean> ENABLE_SQUALL_GOLEMS_IN_RAIDS;
	public static Configurable<Boolean> ENABLE_REDSTONE_GOLEMS_IN_RAIDS;
	public static Configurable<Boolean> ENABLE_REDSTONE_MONSTROSITIES_IN_RAIDS;

	public static Configurable<Boolean> ENABLE_FIREWORK_ILLUSIONERS;
	public static Configurable<Boolean> ENABLE_STRONGER_HUSKS;
	public static Configurable<Boolean> ENABLE_RANGED_SPIDERS;
	public static Configurable<Boolean> ENABLE_HOSTILE_MOOSHROOMS;
	public static Configurable<Boolean> ENABLE_ITEM_TAB;

	public static Set<Configurable<?>> VALUES;

	static {
		ConfigBuilder builder = ConfigBuilder.Companion.create("dungeons-mobs-common.toml");
		// MOB CONFIGURATION
		builder.comment("Mob Configuration");
		WILDFIRE_MOB_SUMMONS = builder
				.comment("Add mobs (preferably blaze-related) that the Wildfire can summon. \n"
						+ "To do so, enter the namespace ID of the mob, like \"minecraft:blaze\".\n"
						+
						"If this list is empty, blazes will be summoned instead.\n"
						+ "If a mob chosen from this list cannot be spawned, a blaze will be summoned instead.")
				.define("wildfireMobSummons", Lists.newArrayList(
						"minecraft:blaze"));
		REDSTONE_MONSTROSITY_MOB_SUMMONS = builder
				.comment("Add mobs that the Redstone Monstrosity can summon. \n"
						+ "To do so, enter the namespace ID of the mob, like \"dungeonsmobs:redstone_cube\".\n"
						+
						"If this list is empty, redstone cubes will be summoned instead.\n"
						+ "If a mob chosen from this list cannot be spawned, a redstone cube will be summoned instead.")
				.define("redstoneMonstrosityMobSummons", Lists.newArrayList(
						"dungeonsmobs:redstone_cube"));
		MOOSHROOM_MONSTROSITY_MOB_SUMMONS = builder
				.comment("Add mobs that the Mooshroom Monstrosity can summon. \n"
						+ "To do so, enter the namespace ID of the mob, like \"minecraft:mooshroom\".\n"
						+
						"If this list is empty, mooshrooms will be summoned instead.\n"
						+ "If a mob chosen from this list cannot be spawned, a mooshroom will be summoned instead.")
				.define("mooshroomMonstrosityMobSummons", Lists.newArrayList(
						"minecraft:mooshroom"));
		ENDERSENT_MOB_SUMMONS = builder
				.comment("Add mobs (preferably end-related) that the Endersent can summon. \n"
						+ "To do so, enter the namespace ID of the mob, like \"dungeonsmobs:watchling\".\n"
						+
						"If this list is empty, watchlings will be summoned instead.\n"
						+ "If a mob chosen from this list cannot be spawned, a watchling will be summoned instead.")
				.define("endersentMobSummons", Lists.newArrayList(
						"dungeonsmobs:watchling"));
		NECROMANCER_MOB_SUMMONS = builder
				.comment("Add mobs (preferably undead) that the Necromancer can summon. \n"
						+ "To do so, enter the namespace ID of the mob, like \"minecraft:zombie\".\n"
						+
						"If this list is empty, zombies will be summoned instead.\n" +
						"If a mob chosen from this list cannot be spawned, a zombie will be summoned instead.")
				.define("necromancerMobSummons", Lists.newArrayList(
						"minecraft:zombie",
						"minecraft:skeleton"));
		DROWNED_NECROMANCER_MOB_SUMMONS = builder
				.comment("Add mobs (preferably undead and aquatic) that the Drowned Necromancer can summon. \n"
						+ "To do so, enter the namespace ID of the mob, like \"minecraft:drowned\".\n"
						+
						"If this list is empty, drowned will be summoned instead.\n" +
						"If a mob chosen from this list cannot be spawned, a drowned will be summoned instead.")
				.define("drownedNecromancerMobSummons", Lists.newArrayList(
						"minecraft:drowned",
						"dungeonsmobs:sunken_skeleton"));

		// RAID CONFIGURATION
		builder.comment("Raid Configuration");
		ENABLE_BIOME_SPECIFIC_RAIDERS = builder
				.comment("Enables logic for only allowing certain raiders to spawn as a part of raids in certain biome types.  \n"
						+ "This will make the Mountaineers, Windcaller, Iceologer and Squall Golem only spawn as raiders in their allowed biomes. \n"
						+ "If they are not allowed to spawn as part of a raid in a given biome, \n"
						+ "another equivalent Illager type (Vindicator, Evoker, Ravager) will spawn instead. \n"
						+ "If they are not configured to be added to raids, \n"
						+ "they will replace their equivalent Illager type (Vindicator, Evoker, Ravager) in raids taking place in their allowed biomes. [true / false]")
				.define("enableBiomeSpecificRaiders", false);
		ENABLE_ARMORED_PILLAGERS_IN_RAIDS = builder
				.comment("Enable the addition of Armored Pillagers to raids. [true / false]")
				.define("enableArmoredPillagersInRaids", true);
		ENABLE_ARMORED_VINDICATORS_IN_RAIDS = builder
				.comment("Enable the addition of Armored Vindicators to raids. [true / false]")
				.define("enableArmoredVindicatorsInRaids", true);
		ENABLE_MOUNTAINEERS_IN_RAIDS = builder
				.comment("Enable the addition of Mountaineers to raids. [true / false]")
				.define("enableMountaineersInRaids", false);
		ENABLE_ROYAL_GUARDS_IN_RAIDS = builder
				.comment("Enable the addition of Royal Guards to raids. [true / false]")
				.define("enableRoyalGuardsInRaids", false);
		ENABLE_GEOMANCERS_IN_RAIDS = builder
				.comment("Enable the addition of Geomancers to raids. [true / false]")
				.define("enableGeomancersInRaids", true);
		ENABLE_MAGES_IN_RAIDS = builder
				.comment("Enable the addition of Mages to raids. [true / false]")
				.define("enableMagesInRaids", false);
		ENABLE_ILLUSIONERS_IN_RAIDS = builder
				.comment("Enable the addition of Illusioners to raids. [true / false]")
				.define("enableIllusionersInRaids", false);
		ENABLE_ICEOLOGERS_IN_RAIDS = builder
				.comment("Enable the addition of Iceologers to raids. [true / false]")
				.define("enableIceologersInRaids", false);
		ENABLE_WINDCALLERS_IN_RAIDS = builder
				.comment("Enable the addition of Windcallers to raids. [true / false]")
				.define("enableWindcallersInRaids", false);
		ENABLE_SQUALL_GOLEMS_IN_RAIDS = builder
				.comment("Enable the addition of Squall Golems to raids. [true / false]")
				.define("enableSquallGolemsInRaids", true);
		ENABLE_REDSTONE_GOLEMS_IN_RAIDS = builder
				.comment("Enable the addition of Redstone Golems to raids. [true / false]")
				.define("enableRedstoneGolemsInRaids", true);
		ENABLE_REDSTONE_MONSTROSITIES_IN_RAIDS = builder
				.comment("Enable the addition of Redstone Monstrosities to raids. [true / false]")
				.define("enableRedstoneMonstrositiesInRaids", true);
		// MOB CONFIGURATION
		builder.comment("Mob Configuration");
		ENABLE_ICY_CREEPER_GRIEFING = builder
				.comment("Enable the default ability of Icy Creeper Explosions to grief the environment. \n"
						+
						"If you prefer their explosions to not damage the environment, disable this feature. [true / false]")
				.define("enablyIcyCreeperGriefing", true);
		// VANILLA MOB CONFIGURATION
		builder.comment("Vanilla Mob Configuration");
		ENABLE_FIREWORK_ILLUSIONERS = builder
				.comment("Makes illusioners shoot fireworks, as they would in Minecraft Dungeons. [true / false]")
				.define("enableFireworkIllusioners", true);
		ENABLE_STRONGER_HUSKS = builder
				.comment("Enable the addition of additional attributes to Husks to make them as powerful as they are in Minecraft Dungeons. [true / false]")
				.define("enableStrongerHusks", true);
		ENABLE_RANGED_SPIDERS = builder
				.comment("Enables Spiders and Cave Spiders shooting webs as a ranged attack like they do in Minecraft Dungeons. [true / false]")
				.define("enableRangedSpiders", true);
		ENABLE_HOSTILE_MOOSHROOMS = builder
				.comment("Makes Mooshrooms hostile, like in Minecraft Dungeons. [true / false]")
				.define("enableHostileMooshrooms", true);
		VALUES = builder.buildCommon(DungeonsMobs.MOD_ID);
	}

	public static void init() {
	}
}
