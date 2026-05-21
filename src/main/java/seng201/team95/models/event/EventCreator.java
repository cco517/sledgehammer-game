package seng201.team95.models.event;

import seng201.team95.models.Area;
import seng201.team95.models.event.choice.ChoiceCreator;

import java.util.List;
import java.util.Random;

/**
 * EventCreator is responsible for generating Event objects based on area and a random int.
 *
 * Each event contains a description and a set of possible EventChoices.
 *
 * Events are selected either from, regular events (common encounters) or
 * area-specific events based on Area enum (moon, planet, ship)
 *
 * This class controls overall event variety and gameplay randomness.
 */
public class EventCreator {
    private final Random random = new Random();
    private final ChoiceCreator choiceCreator = new ChoiceCreator();

    protected final List<String> regularEvents = List.of("Pirates", "Aliens", "DistressSignal", "ImperialRaid", "Ruins", "SystemInstability", "UnknownPresence",
            "AbandonedCache", "HostileContact", "AnomalousPhenomenon");
    protected final List<String> moonEvents = List.of("CraterField", "AbandonedBase", "LowGravityDrift", "LunarSignal", "MoonInstability");
    protected final List<String> planetEvents = List.of("VolcanicZone", "AncientRuins", "HostileEcosystem", "ResourceField", "PlanetaryDisturbance", "CrystalCanyons",
            "MeteorCrashSite", "ToxicGasFields", "CollapsedMiningColony", "MoltenCoreExpedition");
    protected final List<String> shipEvents = List.of("Hyperdrive", "DerelictShip", "Anomaly", "SpaceStation");

    /**
     * Creates a random event based on the current area.
     *
     * Random as well as area specific events have a chance to be generated.
     * Calls the corresponding findEvent base on area.
     *
     * @param area the current game area (Area enum)
     * @return Event returns the selected event
     */
    public Event createEvent(Area area){
        int chanceOfSpecialEvent = random.nextInt(0,3);
        if(chanceOfSpecialEvent != 0){
            return findEvent(regularEvents.get(random.nextInt(0,regularEvents.size())));
        }else{
            return switch (area) {
                case MOON -> findEvent(moonEvents.get(random.nextInt(0, moonEvents.size())));
                case PLANET -> findEvent(planetEvents.get(random.nextInt(0, planetEvents.size())));
                case SHIP -> findEvent(shipEvents.get(random.nextInt(0, shipEvents.size())));
            };
        }

    }

    /**
     * Finds the event based on the passed in event description
     * e.g. "Pirates" corresponds to the pirate event.
     *
     * @param name the name of the event selected previously
     * @return Event the event selected based on the description passed in
     */
    public Event findEvent(String name){
        return switch (name) {
            case "Pirates" ->
                    new Event("You are attacked by a band of Space Pirates", List.of(choiceCreator.runAway(50),
                            choiceCreator.fightEasy(60),
                            choiceCreator.bribe(100),
                            choiceCreator.reason(90))
                    );
            case "Aliens" -> new Event("A hostile alien vessel emerges from warp space",
                            List.of(
                                    choiceCreator.runAway(50),
                                    choiceCreator.negotiate(80),
                                    choiceCreator.hackSystem(70),
                                    choiceCreator.investigate(90)
                            )
                    );
            case "Hyperdrive" -> new Event("Your Hyperdrive breaks down", List.of(choiceCreator.fixYourself(80),
                    choiceCreator.buyNew(90),
                    choiceCreator.findDrive(90),
                    choiceCreator.ignoreDrive(90))
            );
            case "DerelictShip" -> new Event("You discover a drifting derelict vessel full of unknown cargo",
                            List.of(
                                    choiceCreator.salvage(60),
                                    choiceCreator.investigate(50),
                                    choiceCreator.attemptRepair(90),
                                    choiceCreator.evade(70)
                            )
                    );
            case "Anomaly" -> new Event("A strange spatial anomaly distorts reality around your ship",
                            List.of(
                                    choiceCreator.investigate(90),
                                    choiceCreator.studyArtifact(60),
                                    choiceCreator.overchargeSystems(40),
                                    choiceCreator.evade(100)
                            )
                    );
            case "DistressSignal" -> new Event("You intercept a distress signal of unknown origin",
                            List.of(
                                    choiceCreator.negotiate(70),
                                    choiceCreator.hackSystem(50),
                                    choiceCreator.investigate(50),
                                    choiceCreator.callReinforcements(90)
                            )
                    );
            case "ImperialRaid" -> new Event("An Imperial war patrol locks approaches",
                            List.of(
                                    choiceCreator.forceThrough(40),
                                    choiceCreator.runAway(70),
                                    choiceCreator.overchargeSystems(80),
                                    choiceCreator.sacrifice(60)
                            )
                    );
            case "SpaceStation" -> new Event("You arrive at a neutral trading station in deep space",
                            List.of(
                                    choiceCreator.negotiate(40),
                                    choiceCreator.salvage(80),
                                    choiceCreator.scout(50),
                                    choiceCreator.evade(30)
                            )
                    );
            case "Ruins" ->
                    new Event("You find ancient ruins",
                            List.of(
                                    choiceCreator.investigate(70),
                                    choiceCreator.studyArtifact(60),
                                    choiceCreator.salvage(50),
                                    choiceCreator.forceThrough(90)
                            )
                    );
            case "SystemInstability" ->
                    new Event("Your systems report unusual instability across multiple readings",
                            List.of(
                                    choiceCreator.attemptRepair(70),
                                    choiceCreator.overchargeSystems(90),
                                    choiceCreator.evade(100),
                                    choiceCreator.hackSystem(70)
                            )
                    );
            case "UnknownPresence" ->
                    new Event("Something unknown is tracking your position without revealing itself",
                            List.of(
                                    choiceCreator.negotiate(110),
                                    choiceCreator.evade(80),
                                    choiceCreator.investigate(90),
                                    choiceCreator.sacrifice(40)
                            )
                    );
            case "AbandonedCache" ->
                    new Event("You discover an abandoned resource cache in isolation",
                            List.of(
                                    choiceCreator.salvage(50),
                                    choiceCreator.scout(90),
                                    choiceCreator.investigate(70),
                                    choiceCreator.evade(50)
                            )
                    );
            case "HostileContact" ->
                    new Event("A hostile force locks onto your position",
                            List.of(
                                    choiceCreator.fightEasy(70),
                                    choiceCreator.forceThrough(90),
                                    choiceCreator.runAway(100),
                                    choiceCreator.overchargeSystems(60)
                            )
                    );
            case "AnomalousPhenomenon" ->
                    new Event("A strange phenomenon distorts nearby readings and reality signals",
                            List.of(
                                    choiceCreator.studyArtifact(80),
                                    choiceCreator.investigate(90),
                                    choiceCreator.overchargeSystems(70),
                                    choiceCreator.evade(50)
                            )
                    );
            case "VolcanicZone" ->
                    new Event("You enter an unstable volcanic region overflowing with rare minerals",
                            List.of(
                                    choiceCreator.crossLavaFields(85),
                                    choiceCreator.harvestVolatileGas(80),
                                    choiceCreator.mineCrystalVeins(75),
                                    choiceCreator.evade(60)
                            )
                    );
            case "AncientRuins" ->
                    new Event("Ancient alien vaults lie buried beneath the planet surface",
                            List.of(
                                    choiceCreator.raidAncientVault(95),
                                    choiceCreator.descendIntoCaverns(80),
                                    choiceCreator.searchMeteorImpact(70),
                                    choiceCreator.evade(65)
                            )
                    );
            case "HostileEcosystem" ->
                    new Event("Violent storms and dangerous wildlife cover the resource-rich terrain",
                            List.of(
                                    choiceCreator.stripMineSurface(85),
                                    choiceCreator.crossLavaFields(90),
                                    choiceCreator.mineCrystalVeins(75),
                                    choiceCreator.evade(55)
                            )
                    );
            case "ResourceField" ->
                    new Event("Scanners detect enormous underground resource deposits",
                            List.of(
                                    choiceCreator.stripMineSurface(80),
                                    choiceCreator.mineCrystalVeins(70),
                                    choiceCreator.searchMeteorImpact(85),
                                    choiceCreator.harvestVolatileGas(90)
                            )
                    );
            case "PlanetaryDisturbance" ->
                    new Event("Seismic instability tears through a region packed with valuable resources",
                            List.of(
                                    choiceCreator.descendIntoCaverns(85),
                                    choiceCreator.searchMeteorImpact(75),
                                    choiceCreator.harvestVolatileGas(95),
                                    choiceCreator.crossLavaFields(80)
                            )
                    );
            case "CrystalCanyons" ->
                    new Event("Massive crystal formations stretch across dangerous canyon systems",
                            List.of(
                                    choiceCreator.mineCrystalVeins(70),
                                    choiceCreator.descendIntoCaverns(85),
                                    choiceCreator.crossLavaFields(90),
                                    choiceCreator.evade(60)
                            )
                    );
            case "MeteorCrashSite" ->
                    new Event("A recent meteor strike may contain valuable exotic materials",
                            List.of(
                                    choiceCreator.searchMeteorImpact(75),
                                    choiceCreator.stripMineSurface(85),
                                    choiceCreator.harvestVolatileGas(95),
                                    choiceCreator.evade(50)
                            )
                    );
            case "ToxicGasFields" ->
                    new Event("Dense toxic gas clouds cover a highly valuable extraction zone",
                            List.of(
                                    choiceCreator.harvestVolatileGas(80),
                                    choiceCreator.mineCrystalVeins(85),
                                    choiceCreator.descendIntoCaverns(90),
                                    choiceCreator.evade(55)
                            )
                    );
            case "CollapsedMiningColony" ->
                    new Event("A destroyed mining colony may still contain untouched resources",
                            List.of(
                                    choiceCreator.stripMineSurface(75),
                                    choiceCreator.raidAncientVault(90),
                                    choiceCreator.searchMeteorImpact(80),
                                    choiceCreator.descendIntoCaverns(70)
                            )
                    );
            case "MoltenCoreExpedition" ->
                    new Event("Sensors reveal valuable materials close to the planet's unstable core",
                            List.of(
                                    choiceCreator.crossLavaFields(85),
                                    choiceCreator.harvestVolatileGas(90),
                                    choiceCreator.mineCrystalVeins(80),
                                    choiceCreator.raidAncientVault(100)
                            )
                    );
            case "CraterField" ->
                    new Event("You traverse a vast crater field under silent skies",
                            List.of(
                                    choiceCreator.investigateCrater(40),
                                    choiceCreator.lowGravityTraverse(50),
                                    choiceCreator.salvage(90),
                                    choiceCreator.evade(80)
                            )
                    );
            case "AbandonedBase" ->
                    new Event("You find an abandoned outpost frozen in silence",
                            List.of(
                                    choiceCreator.investigate(70),
                                    choiceCreator.hackSystem(90),
                                    choiceCreator.salvage(50),
                                    choiceCreator.studyArtifact(60)
                            )
                    );
            case "LowGravityDrift" ->
                    new Event("Low gravity causes unstable movement across the terrain",
                            List.of(
                                    choiceCreator.lowGravityTraverse(80),
                                    choiceCreator.evade(40),
                                    choiceCreator.forceThrough(100),
                                    choiceCreator.exploreHazard(50)
                            )
                    );
            case "LunarSignal" ->
                    new Event("A faint signal pulses from beneath the lunar surface",
                            List.of(
                                    choiceCreator.hackSystem(50),
                                    choiceCreator.investigate(90),
                                    choiceCreator.negotiate(60),
                                    choiceCreator.scanSurface(90)
                            )
                    );
            case "MoonInstability" ->
                    new Event("Seismic instability threatens the structure of the moon",
                            List.of(
                                    choiceCreator.evade(90),
                                    choiceCreator.attemptRepair(50),
                                    choiceCreator.lowGravityTraverse(40),
                                    choiceCreator.investigate(70)
                            )
                    );
            default -> new Event("", List.of());
        };

    }
}
