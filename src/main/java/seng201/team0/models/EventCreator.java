package seng201.team0.models;

import java.util.List;
import java.util.Random;

public class EventCreator {
    private final Random random = new Random();
    private final ChoiceCreator choiceCreator = new ChoiceCreator();

    protected final List<String> regularEvents = List.of("Pirates", "Aliens", "DistressSignal", "ImperialRaid", "Ruins", "SystemInstability", "UnknownPresence",
            "AbandonedCache", "HostileContact", "AnomalousPhenomenon");
    protected final List<String> moonEvents = List.of("CraterField", "AbandonedBase", "LowGravityDrift", "LunarSignal", "MoonInstability");
    protected final List<String> planetEvents = List.of("VolcanicZone", "AncientRuins", "HostileEcosystem", "ResourceField", "PlanetaryDisturbance");
    protected final List<String> shipEvents = List.of("Hyperdrive", "DerelictShip", "Anomaly", "SpaceStation");

    public Event createEvent(Area area){
        int chanceOfSpecialEvent = random.nextInt(0,3);
        if(chanceOfSpecialEvent != 0){
            return findEvent(regularEvents.get(random.nextInt(0,regularEvents.size())));
        }else{
            return switch (area) {
                case MOON -> findEvent(moonEvents.get(random.nextInt(0, moonEvents.size())));
                case PLANET -> findEvent(planetEvents.get(random.nextInt(0, planetEvents.size())));
                case SHIP -> findEvent(shipEvents.get(random.nextInt(0, shipEvents.size())));
                default -> findEvent("");
            };
        }

    }

    public Event findEvent(String name){
        return switch (name) {
            case "Pirates" ->
                    new Event("You are attacked by a band of Space Pirates", List.of(choiceCreator.runAway(50),
                            choiceCreator.fightEasy(60),
                            choiceCreator.bribe(10),
                            choiceCreator.reason(10))
                    );
            case "Aliens" -> new Event("A hostile alien vessel emerges from warp space",
                            List.of(
                                    choiceCreator.runAway(70),
                                    choiceCreator.negotiate(40),
                                    choiceCreator.hackSystem(50),
                                    choiceCreator.investigate(30)
                            )
                    );
            case "Hyperdrive" -> new Event("Your Hyperdrive breaks down", List.of(choiceCreator.fixYourself(80),
                    choiceCreator.buyNew(60),
                    choiceCreator.findDrive(10),
                    choiceCreator.ignoreDrive(10))
            );
            case "DerelictShip" -> new Event("You discover a drifting derelict vessel full of unknown cargo",
                            List.of(
                                    choiceCreator.salvage(60),
                                    choiceCreator.investigate(50),
                                    choiceCreator.attemptRepair(40),
                                    choiceCreator.evade(20)
                            )
                    );
            case "Anomaly" -> new Event("A strange spatial anomaly distorts reality around your ship",
                            List.of(
                                    choiceCreator.investigate(60),
                                    choiceCreator.studyArtifact(50),
                                    choiceCreator.overchargeSystems(40),
                                    choiceCreator.evade(70)
                            )
                    );
            case "DistressSignal" -> new Event("You intercept a distress signal of unknown origin",
                            List.of(
                                    choiceCreator.negotiate(60),
                                    choiceCreator.hackSystem(50),
                                    choiceCreator.investigate(50),
                                    choiceCreator.callReinforcements(30)
                            )
                    );
            case "ImperialRaid" -> new Event("An Imperial war patrol locks approaches",
                            List.of(
                                    choiceCreator.forceThrough(70),
                                    choiceCreator.runAway(60),
                                    choiceCreator.overchargeSystems(50),
                                    choiceCreator.sacrifice(20)
                            )
                    );
            case "SpaceStation" -> new Event("You arrive at a neutral trading station in deep space",
                            List.of(
                                    choiceCreator.negotiate(70),
                                    choiceCreator.salvage(40),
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
                                    choiceCreator.forceThrough(40)
                            )
                    );
            case "SystemInstability" ->
                    new Event("Your systems report unusual instability across multiple readings",
                            List.of(
                                    choiceCreator.attemptRepair(70),
                                    choiceCreator.overchargeSystems(50),
                                    choiceCreator.evade(60),
                                    choiceCreator.hackSystem(40)
                            )
                    );
            case "UnknownPresence" ->
                    new Event("Something unknown is tracking your position without revealing itself",
                            List.of(
                                    choiceCreator.negotiate(60),
                                    choiceCreator.evade(70),
                                    choiceCreator.investigate(50),
                                    choiceCreator.sacrifice(20)
                            )
                    );
            case "AbandonedCache" ->
                    new Event("You discover an abandoned resource cache in isolation",
                            List.of(
                                    choiceCreator.salvage(70),
                                    choiceCreator.scout(50),
                                    choiceCreator.investigate(40),
                                    choiceCreator.evade(30)
                            )
                    );
            case "HostileContact" ->
                    new Event("A hostile force locks onto your position",
                            List.of(
                                    choiceCreator.fightEasy(70),
                                    choiceCreator.forceThrough(60),
                                    choiceCreator.runAway(60),
                                    choiceCreator.overchargeSystems(40)
                            )
                    );
            case "AnomalousPhenomenon" ->
                    new Event("A strange phenomenon distorts nearby readings and reality signals",
                            List.of(
                                    choiceCreator.studyArtifact(60),
                                    choiceCreator.investigate(70),
                                    choiceCreator.overchargeSystems(50),
                                    choiceCreator.evade(80)
                            )
                    );
            case "VolcanicZone" ->
                    new Event("You enter an unstable volcanic region rich with rare minerals",
                            List.of(
                                    choiceCreator.exploreHazard(70),
                                    choiceCreator.scanSurface(60),
                                    choiceCreator.investigate(50),
                                    choiceCreator.evade(60)
                            )
                    );
            case "AncientRuins" ->
                    new Event("You discover ancient ruins buried beneath alien soil",
                            List.of(
                                    choiceCreator.investigateCrater(70),
                                    choiceCreator.studyArtifact(60),
                                    choiceCreator.salvage(50),
                                    choiceCreator.sacrifice(20)
                            )
                    );
            case "HostileEcosystem" ->
                    new Event("The environment itself seems hostile and unpredictable",
                            List.of(
                                    choiceCreator.evade(70),
                                    choiceCreator.exploreHazard(60),
                                    choiceCreator.forceThrough(50),
                                    choiceCreator.attemptRepair(40)
                            )
                    );
            case "ResourceField" ->
                    new Event("A rich surface resource field is detected nearby",
                            List.of(
                                    choiceCreator.salvage(70),
                                    choiceCreator.scanSurface(60),
                                    choiceCreator.scout(50),
                                    choiceCreator.investigate(40)
                            )
                    );
            case "PlanetaryDisturbance" ->
                    new Event("Strange seismic activity disrupts the surrounding area",
                            List.of(
                                    choiceCreator.overchargeSystems(50),
                                    choiceCreator.evade(70),
                                    choiceCreator.investigate(60),
                                    choiceCreator.attemptRepair(40)
                            )
                    );
            case "CraterField" ->
                    new Event("You traverse a vast crater field under silent skies",
                            List.of(
                                    choiceCreator.investigateCrater(70),
                                    choiceCreator.lowGravityTraverse(60),
                                    choiceCreator.salvage(50),
                                    choiceCreator.evade(60)
                            )
                    );
            case "AbandonedBase" ->
                    new Event("You find an abandoned outpost frozen in silence",
                            List.of(
                                    choiceCreator.investigate(70),
                                    choiceCreator.hackSystem(60),
                                    choiceCreator.salvage(60),
                                    choiceCreator.studyArtifact(50)
                            )
                    );
            case "LowGravityDrift" ->
                    new Event("Low gravity causes unstable movement across the terrain",
                            List.of(
                                    choiceCreator.lowGravityTraverse(70),
                                    choiceCreator.evade(60),
                                    choiceCreator.forceThrough(50),
                                    choiceCreator.overchargeSystems(40)
                            )
                    );
            case "LunarSignal" ->
                    new Event("A faint signal pulses from beneath the lunar surface",
                            List.of(
                                    choiceCreator.hackSystem(60),
                                    choiceCreator.investigate(70),
                                    choiceCreator.negotiate(40),
                                    choiceCreator.sacrifice(20)
                            )
                    );
            case "MoonInstability" ->
                    new Event("Seismic instability threatens the structure of the moon",
                            List.of(
                                    choiceCreator.evade(70),
                                    choiceCreator.attemptRepair(50),
                                    choiceCreator.overchargeSystems(40),
                                    choiceCreator.investigate(60)
                            )
                    );
            default -> new Event("", List.of());
        };

    }
}
