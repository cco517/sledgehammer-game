package seng201.team95.models.event.choice;

import seng201.team95.models.Stat;

import java.util.List;

/**
 * Choice creator is responsible for generating event choice outcomes based on the given choice.
 * Dictates possible failure and success outcomes for the players choice.
 *
 * Implements a pseudo builder pattern.
 *
 * These dictate the result of a given event and the choice the player picks.
 * This could be altering a statistic increasing gold or event just.
 *
 * @author seng201 team95
 */
public class ChoiceCreator {

    // Regular choices

    public EventChoice runAway(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Run Away", List.of(new ChoiceOutcome("You successfully escape", 70, Stat.GOLD, 0),
                                                                                new ChoiceOutcome("You escaped and stole 15 gold!", 30,Stat.GOLD, 15)),
                                                                        List.of(new ChoiceOutcome("You escape and lose stamina from exhaustion", 60,Stat.STAMINA, 5),
                                                                                new ChoiceOutcome("You escape and drop gold in your haste", 40,Stat.GOLD, 8)));
    }

    public EventChoice fightEasy(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Fight", List.of(new ChoiceOutcome("You Defeat them and take their gold", 70,Stat.GOLD, 15),
                                                                             new ChoiceOutcome("You beat them and take their treasure", 30,Stat.GOLD, 35)),
                                                                     List.of(new ChoiceOutcome("You lose the fight and flee", 50,Stat.STAMINA, 5),
                                                                             new ChoiceOutcome("You're beaten and barely escape", 20,Stat.STAMINA, 15),
                                                                             new ChoiceOutcome("They beat you and take your gold", 30,Stat.GOLD, 15)));
    }

    public EventChoice bribe(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Bribe", List.of(new ChoiceOutcome("They pity you and give you 5 gold", 100,Stat.GOLD, 5)),
                                                                    List.of(new ChoiceOutcome("They happily accept your offer", 50,Stat.GOLD, 10),
                                                                             new ChoiceOutcome("They accept your offer at a high price", 30,Stat.GOLD, 20),
                                                                             new ChoiceOutcome("They would rather take all your gold, and a fight ensues", 20,Stat.STAMINA, 7)));
    }

    public EventChoice reason(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Try reason", List.of(new ChoiceOutcome("You're so convincing they give you gold", 30,Stat.GOLD, 25),
                                                                                new ChoiceOutcome("They agree to a truce and you both move on", 70,Stat.GOLD, 0)),
                                                                        List.of(new ChoiceOutcome("They would rather speak with actions then words and attack", 70,Stat.STAMINA, 8),
                                                                                new ChoiceOutcome("They punch your adventurer in the face and continue", 30,Stat.STAMINA, 2)));
    }

    // Ship choices

    public EventChoice fixYourself(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Fix it yourself", List.of(new ChoiceOutcome("good as new, your adventures will go further now", 20,Stat.PERCEPTION , 1),
                                                                                     new ChoiceOutcome("You find a piece of gold blocking the core", 20,Stat.GOLD , 10)),
                                                                             List.of(new ChoiceOutcome("You're no engineer, it blew up in your face", 20,Stat.PERCEPTION, 1),
                                                                                     new ChoiceOutcome("You just make it worse and buy a new one", 20,Stat.GOLD, 20)));
    }

    public EventChoice buyNew(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Buy a new one", List.of(new ChoiceOutcome("The merchant owes you a favour, you get it for free", 100,Stat.GOLD, 0)),
                                                                             List.of(new ChoiceOutcome("You purchase a cheap secondhand HyperDrive", 80,Stat.GOLD, 5),
                                                                                     new ChoiceOutcome("You buy the newest top of the line WarHyper40K", 20,Stat.GOLD, 30)));
    }

    public EventChoice findDrive(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Search for a new one", List.of(new ChoiceOutcome("One just appears out the blue", 30,Stat.GOLD, 20),
                                                                                          new ChoiceOutcome("You don't find a hyper drive, but there's lots of gold", 70,Stat.GOLD, 10)),
                                                                                  List.of(new ChoiceOutcome("You spend all day searching and find nothing", 50,Stat.STAMINA, 5),
                                                                                          new ChoiceOutcome("You don't find a hyper drive and lose your wallet", 50,Stat.GOLD, 10)));
    }

    public EventChoice overchargeSystems(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Overcharge Systems",
                List.of(
                        new ChoiceOutcome("It has no affect", 40, Stat.GOLD, 0),
                        new ChoiceOutcome("The surge stabilises and you gain a small advantage", 60, Stat.STAMINA, 3)
                ),
                List.of(
                        new ChoiceOutcome("The system backfires violently, damaging your ship", 60, Stat.STAMINA, 10),
                        new ChoiceOutcome("The reactor misfires and you lose valuable resources", 40, Stat.GOLD, 20)
                )
        );
    }

    public EventChoice hackSystem(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Hack the System",
                List.of(
                        new ChoiceOutcome("You gain control and extract valuable data", 80, Stat.GOLD, 15),
                        new ChoiceOutcome("You bypass security and steal essential resources", 20, Stat.GOLD, 25)
                ),
                List.of(
                        new ChoiceOutcome("Security trace damages your systems", 50, Stat.STAMINA, 6),
                        new ChoiceOutcome("You trigger an alarm and lose resources escaping", 50, Stat.GOLD, 10)
                )
        );
    }

    public EventChoice sacrifice(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Make a Sacrifice", List.of(
                        new ChoiceOutcome("The sacrifice appeases fate, granting you rare rewards", 50, Stat.GOLD, 25),
                        new ChoiceOutcome("Your grim decision strengthens resolve", 50, Stat.STAMINA, 5)
                ),
                List.of(
                        new ChoiceOutcome("The sacrifice was in vain and morale collapses", 50, Stat.STAMINA, 10),
                        new ChoiceOutcome("You lose resources and gain nothing", 50, Stat.GOLD, 15)
                )
        );
    }

    public EventChoice callReinforcements(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Call Reinforcements",
                List.of(
                        new ChoiceOutcome("A friendly fleet responds and supports you", 40, Stat.GOLD, 30),
                        new ChoiceOutcome("A lone ally arrives and helps you escape", 60, Stat.STAMINA, 5)
                ),
                List.of(
                        new ChoiceOutcome("No one answers your call", 60, Stat.STAMINA, 5),
                        new ChoiceOutcome("Your signal is intercepted, revealing your position", 40, Stat.GOLD, 10)
                )
        );
    }

    public EventChoice studyArtifact(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Study Artifact",
                List.of(
                        new ChoiceOutcome("You unlock ancient knowledge and gain profit", 50, Stat.GOLD, 20),
                        new ChoiceOutcome("The artifact enhances your stamina", 50, Stat.STAMINA, 1)
                ),
                List.of(
                        new ChoiceOutcome("The artifact corrupts nearby systems", 50, Stat.STAMINA, 7),
                        new ChoiceOutcome("You trigger a defensive mechanism", 50, Stat.GOLD, 10)
                )
        );
    }

    public EventChoice negotiate(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Negotiate",
                List.of(
                        new ChoiceOutcome("The situation resolves peacefully and you are rewarded for diplomacy", 50, Stat.GOLD, 15),
                        new ChoiceOutcome("A stable agreement is reached and minor compensation is granted", 50, Stat.GOLD, 10)
                ),
                List.of(
                        new ChoiceOutcome("Tensions escalate and you are forced to withdraw", 50, Stat.STAMINA, 6),
                        new ChoiceOutcome("Negotiations break down and resources are lost in the process", 50, Stat.GOLD, 10)
                )
        );
    }

    public EventChoice investigate(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Investigate",
                List.of(
                        new ChoiceOutcome("You uncover useful salvage and recover valuable resources", 60, Stat.GOLD, 15),
                        new ChoiceOutcome("You identify a weak point in the situation and exploit it for profit", 40, Stat.GOLD, 20)
                ),
                List.of(
                        new ChoiceOutcome("The environment drains your stamina during exploration", 60, Stat.STAMINA, 5),
                        new ChoiceOutcome("You find nothing useful and waste resources in the process", 40, Stat.GOLD, 8)
                )
        );
    }

    public EventChoice forceThrough(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Force Your Way Through",
                List.of(
                        new ChoiceOutcome("You overpower resistance and gain valuable loot", 60, Stat.GOLD, 20),
                        new ChoiceOutcome("You break through and secure minor rewards", 40, Stat.GOLD, 10)
                ),
                List.of(
                        new ChoiceOutcome("The conflict drains your stamina significantly", 60, Stat.STAMINA, 8),
                        new ChoiceOutcome("You suffer losses while pushing through", 40, Stat.GOLD, 12)
                )
        );
    }

    public EventChoice attemptRepair(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Attempt Repair",
                List.of(
                        new ChoiceOutcome("You successfully stabilise the system and recover resources", 60, Stat.GOLD, 15),
                        new ChoiceOutcome("You improve functionality and gain minor rewards", 40, Stat.GOLD, 10)
                ),
                List.of(
                        new ChoiceOutcome("The repair attempt drains your stamina", 60, Stat.STAMINA, 6),
                        new ChoiceOutcome("You worsen the damage and incur extra costs", 40, Stat.GOLD, 15)
                )
        );
    }

    public EventChoice evade(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Evade",
                List.of(
                        new ChoiceOutcome("You escape cleanly and salvage minor rewards along the way", 60, Stat.GOLD, 10),
                        new ChoiceOutcome("You successfully disengage without further issue", 40, Stat.STAMINA, 2)
                ),
                List.of(
                        new ChoiceOutcome("The escape strains your body significantly", 60, Stat.STAMINA, 8),
                        new ChoiceOutcome("You lose valuable resources during the retreat", 40, Stat.GOLD, 10)
                )
        );
    }

    public EventChoice salvage(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Salvage",
                List.of(
                        new ChoiceOutcome("You recover valuable materials from the wreckage", 60, Stat.GOLD, 20),
                        new ChoiceOutcome("You extract useful resources with moderate profit", 40, Stat.GOLD, 10)
                ),
                List.of(
                        new ChoiceOutcome("The process exhausts you in harsh conditions", 60, Stat.STAMINA, 5),
                        new ChoiceOutcome("You find little of value and waste time", 40, Stat.GOLD, 8)
                )
        );
    }

    public EventChoice scout(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Scout Ahead",
                List.of(
                        new ChoiceOutcome("You find an opportunity and gain valuable resources", 60, Stat.GOLD, 15),
                        new ChoiceOutcome("Your scouting reveals profitable conditions", 40, Stat.GOLD, 10)
                ),
                List.of(
                        new ChoiceOutcome("The scouting effort drains your stamina", 60, Stat.STAMINA, 6),
                        new ChoiceOutcome("You gain no useful information and lose time/resources", 40, Stat.GOLD, 8)
                )
        );
    }

    public EventChoice scanSurface(int chanceOfSuccess) {
        return new EventChoice(
                chanceOfSuccess,
                "Scan Surface",
                List.of(
                        new ChoiceOutcome("Your scans reveal valuable resource deposits", 60, Stat.GOLD, 15),
                        new ChoiceOutcome("You identify safe zones and useful terrain data", 40, Stat.GOLD, 10)
                ),
                List.of(
                        new ChoiceOutcome("Interference drains your systems during scanning", 60, Stat.STAMINA, 5),
                        new ChoiceOutcome("False readings waste valuable time and resources", 40, Stat.GOLD, 8)
                )
        );
    }

    public EventChoice exploreHazard(int chanceOfSuccess) {
        return new EventChoice(
                chanceOfSuccess,
                "Explore Hazard Zone",
                List.of(
                        new ChoiceOutcome("You navigate safely and find valuable salvage", 60, Stat.GOLD, 20),
                        new ChoiceOutcome("You endure harsh conditions but gain rewards", 40, Stat.GOLD, 10)
                ),
                List.of(
                        new ChoiceOutcome("The environment heavily drains your stamina", 60, Stat.STAMINA, 8),
                        new ChoiceOutcome("You suffer losses while exploring dangerous terrain", 40, Stat.GOLD, 10)
                )
        );
    }

    public EventChoice investigateCrater(int chanceOfSuccess) {
        return new EventChoice(
                chanceOfSuccess,
                "Investigate Crater",
                List.of(
                        new ChoiceOutcome("You uncover hidden resources buried beneath debris", 60, Stat.GOLD, 15),
                        new ChoiceOutcome("You discover useful remnants of past activity", 40, Stat.GOLD, 10)
                ),
                List.of(
                        new ChoiceOutcome("The excavation effort drains your stamina", 60, Stat.STAMINA, 6),
                        new ChoiceOutcome("Unstable ground causes resource loss", 40, Stat.GOLD, 8)
                )
        );
    }

    public EventChoice lowGravityTraverse(int chanceOfSuccess) {
        return new EventChoice(
                chanceOfSuccess,
                "Traverse Low Gravity",
                List.of(
                        new ChoiceOutcome("You adapt quickly and move efficiently, finding resources", 60, Stat.GOLD, 15),
                        new ChoiceOutcome("You glide through terrain and recover valuable items", 40, Stat.GOLD, 10)
                ),
                List.of(
                        new ChoiceOutcome("You misjudge movement and strain yourself", 60, Stat.STAMINA, 7),
                        new ChoiceOutcome("You lose control and drop valuable equipment", 40, Stat.GOLD, 10)
                )
        );
    }

    public EventChoice mineCrystalVeins(int chanceOfSuccess) {
        return new EventChoice(
                chanceOfSuccess,
                "Mine Crystal Veins",
                List.of(
                        new ChoiceOutcome("You uncover a massive crystal deposit worth a fortune", 30, Stat.GOLD, 40),
                        new ChoiceOutcome("You extract several valuable crystal clusters", 50, Stat.GOLD, 25),
                        new ChoiceOutcome("You recover a small amount of usable material", 20, Stat.GOLD, 10)
                ),
                List.of(
                        new ChoiceOutcome("Toxic fumes exhaust your crew during mining", 50, Stat.STAMINA, 8),
                        new ChoiceOutcome("A cave collapse injures everyone involved", 30, Stat.STAMINA, 15),
                        new ChoiceOutcome("Your equipment is damaged during excavation", 20, Stat.GOLD, 10)
                )
        );
    }

    public EventChoice descendIntoCaverns(int chanceOfSuccess) {
        return new EventChoice(
                chanceOfSuccess,
                "Descend Into Caverns",
                List.of(
                        new ChoiceOutcome("Deep underground you discover rare alien minerals", 40, Stat.GOLD, 35),
                        new ChoiceOutcome("You recover valuable salvage from ancient tunnels", 60, Stat.GOLD, 20)
                ),
                List.of(
                        new ChoiceOutcome("The harsh environment drains your stamina", 60, Stat.STAMINA, 10),
                        new ChoiceOutcome("You become trapped for hours trying to escape", 40, Stat.STAMINA, 18)
                )
        );
    }

    public EventChoice harvestVolatileGas(int chanceOfSuccess) {
        return new EventChoice(
                chanceOfSuccess,
                "Harvest Volatile Gas",
                List.of(
                        new ChoiceOutcome("You safely contain highly valuable gases", 50, Stat.GOLD, 30),
                        new ChoiceOutcome("The harvest exceeds expectations and sells for huge profit", 20, Stat.GOLD, 45),
                        new ChoiceOutcome("You recover enough gas to make the trip worthwhile", 30, Stat.GOLD, 15)
                ),
                List.of(
                        new ChoiceOutcome("Gas exposure weakens your crew", 70, Stat.STAMINA, 9),
                        new ChoiceOutcome("A containment failure destroys collected materials", 30, Stat.GOLD, 15)
                )
        );
    }

    public EventChoice crossLavaFields(int chanceOfSuccess) {
        return new EventChoice(
                chanceOfSuccess,
                "Cross Lava Fields",
                List.of(
                        new ChoiceOutcome("You discover rare minerals near the lava flows", 60, Stat.GOLD, 25),
                        new ChoiceOutcome("You locate an untouched mineral cache", 40, Stat.GOLD, 35)
                ),
                List.of(
                        new ChoiceOutcome("Extreme heat leaves the crew exhausted", 60, Stat.STAMINA, 12),
                        new ChoiceOutcome("Molten debris damages your supplies", 40, Stat.GOLD, 10)
                )
        );
    }

    public EventChoice raidAncientVault(int chanceOfSuccess) {
        return new EventChoice(
                chanceOfSuccess,
                "Raid Ancient Vault",
                List.of(
                        new ChoiceOutcome("You crack open the vault and recover priceless artifacts", 25, Stat.GOLD, 50),
                        new ChoiceOutcome("You loot valuable technology from inside", 50, Stat.GOLD, 30),
                        new ChoiceOutcome("You escape with a modest haul", 25, Stat.GOLD, 15)
                ),
                List.of(
                        new ChoiceOutcome("Ancient defenses severely drain your stamina", 50, Stat.STAMINA, 14),
                        new ChoiceOutcome("A collapsing structure forces a costly retreat", 30, Stat.STAMINA, 20),
                        new ChoiceOutcome("Security systems destroy part of your equipment", 20, Stat.GOLD, 15)
                )
        );
    }

    public EventChoice stripMineSurface(int chanceOfSuccess) {
        return new EventChoice(
                chanceOfSuccess,
                "Strip Mine Surface",
                List.of(
                        new ChoiceOutcome("The operation yields enormous profits", 40, Stat.GOLD, 40),
                        new ChoiceOutcome("You recover large quantities of rare ore", 60, Stat.GOLD, 25)
                ),
                List.of(
                        new ChoiceOutcome("The intense labour exhausts everyone involved", 70, Stat.STAMINA, 10),
                        new ChoiceOutcome("Heavy machinery failures slow the operation", 30, Stat.GOLD, 12)
                )
        );
    }

    public EventChoice searchMeteorImpact(int chanceOfSuccess) {
        return new EventChoice(
                chanceOfSuccess,
                "Search Meteor Impact",
                List.of(
                        new ChoiceOutcome("The crater contains valuable exotic metals", 50, Stat.GOLD, 30),
                        new ChoiceOutcome("You discover a dense concentration of rare resources", 50, Stat.GOLD, 20)
                ),
                List.of(
                        new ChoiceOutcome("Radiation exposure weakens your crew", 60, Stat.STAMINA, 11),
                        new ChoiceOutcome("Unstable terrain causes injuries during exploration", 40, Stat.STAMINA, 7)
                )
        );
    }
    public EventChoice reroutePower(int chanceOfSuccess) {
        return new EventChoice(
                chanceOfSuccess,
                "Reroute Power",
                List.of(
                        new ChoiceOutcome("You stabilise the reactor and restore efficiency", 50, Stat.GOLD, 15),
                        new ChoiceOutcome("Hidden reserve systems activate unexpectedly", 30, Stat.GOLD, 25),
                        new ChoiceOutcome("The process improves your understanding of ship systems", 20, Stat.PERCEPTION, 1)
                ),
                List.of(
                        new ChoiceOutcome("The reroute drains power and exhausts the crew", 55, Stat.STAMINA, 5),
                        new ChoiceOutcome("A surge damages critical components", 30, Stat.GOLD, 10),
                        new ChoiceOutcome("The chaotic overload leaves your systems harder to interpret", 15, Stat.PERCEPTION, 1)
                )
        );
    }
    public EventChoice calibrateSensors(int chanceOfSuccess) {
        return new EventChoice(
                chanceOfSuccess,
                "Calibrate Sensors",
                List.of(
                        new ChoiceOutcome("Your sensors identify valuable nearby materials", 60, Stat.GOLD, 15),
                        new ChoiceOutcome("The recalibration uncovers hidden navigation data", 25, Stat.GOLD, 20),
                        new ChoiceOutcome("Your scanning precision noticeably improves", 15, Stat.PERCEPTION, 1)
                ),
                List.of(
                        new ChoiceOutcome("The sensor feedback leaves the crew exhausted", 60, Stat.STAMINA, 4),
                        new ChoiceOutcome("You burn out several delicate sensor components", 25, Stat.GOLD, 8),
                        new ChoiceOutcome("Faulty readings reduce your situational awareness", 15, Stat.PERCEPTION, 1)
                )
        );
    }
    public EventChoice dockAtOutpost(int chanceOfSuccess) {
        return new EventChoice(
                chanceOfSuccess,
                "Dock at Outpost",
                List.of(
                        new ChoiceOutcome("Local traders offer highly profitable deals", 50, Stat.GOLD, 20),
                        new ChoiceOutcome("You acquire useful supplies and spare parts", 35, Stat.GOLD, 10),
                        new ChoiceOutcome("An experienced captain shares valuable advice", 15, Stat.PERCEPTION, 1)
                ),
                List.of(
                        new ChoiceOutcome("The station visit drains your remaining energy", 50, Stat.STAMINA, 5),
                        new ChoiceOutcome("Dishonest merchants scam you out of resources", 35, Stat.GOLD, 10),
                        new ChoiceOutcome("Conflicting information leaves you second-guessing yourself", 15, Stat.PERCEPTION, 1)
                )
        );
    }
    public EventChoice repairHull(int chanceOfSuccess) {
        return new EventChoice(
                chanceOfSuccess,
                "Repair Hull",
                List.of(
                        new ChoiceOutcome("You successfully repair the damaged hull", 55, Stat.GOLD, 10),
                        new ChoiceOutcome("You salvage valuable materials during repairs", 30, Stat.GOLD, 20),
                        new ChoiceOutcome("The work improves your engineering instincts", 10, Stat.PERCEPTION, 1),
                        new ChoiceOutcome("You complete the repairs flawlessly", 5, Stat.GOLD, 30)
                ),
                List.of(
                        new ChoiceOutcome("The repairs physically exhaust the crew", 60, Stat.STAMINA, 5),
                        new ChoiceOutcome("You worsen the structural damage", 25, Stat.GOLD, 12),
                        new ChoiceOutcome("A critical mistake damages internal systems", 10, Stat.STAMINA, 9),
                        new ChoiceOutcome("The failed repairs leave you doubting your technical judgement", 5, Stat.PERCEPTION, 1)
                )
        );
    }
    public EventChoice chartNewCourse(int chanceOfSuccess) {
        return new EventChoice(
                chanceOfSuccess,
                "Chart New Course",
                List.of(
                        new ChoiceOutcome("You discover a profitable trade route", 55, Stat.GOLD, 20),
                        new ChoiceOutcome("Your shortcut conserves valuable resources", 25, Stat.GOLD, 10),
                        new ChoiceOutcome("You uncover a hidden sector rich with salvage", 10, Stat.GOLD, 30),
                        new ChoiceOutcome("Your navigation skills noticeably improve", 10, Stat.PERCEPTION, 1)
                ),
                List.of(
                        new ChoiceOutcome("The difficult route drains your stamina", 55, Stat.STAMINA, 4),
                        new ChoiceOutcome("You waste resources correcting course", 30, Stat.GOLD, 10),
                        new ChoiceOutcome("Navigation errors leave the crew exhausted", 10, Stat.STAMINA, 8),
                        new ChoiceOutcome("You become disoriented after conflicting readings", 5, Stat.PERCEPTION, 1)
                )
        );
    }
    public EventChoice scanDerelict(int chanceOfSuccess) {
        return new EventChoice(
                chanceOfSuccess,
                "Scan Derelict",
                List.of(
                        new ChoiceOutcome("Your scans reveal valuable salvage locations", 55, Stat.GOLD, 15),
                        new ChoiceOutcome("You uncover hidden cargo coordinates", 25, Stat.GOLD, 25),
                        new ChoiceOutcome("You detect an untouched cache aboard the wreck", 10, Stat.GOLD, 35),
                        new ChoiceOutcome("You improve your scanning awareness", 10, Stat.PERCEPTION, 1)
                ),
                List.of(
                        new ChoiceOutcome("Radiation exposure weakens the crew", 55, Stat.STAMINA, 5),
                        new ChoiceOutcome("A system detonation damages your ship", 25, Stat.GOLD, 10),
                        new ChoiceOutcome("The wreck emits signals that interfere with concentration", 15, Stat.PERCEPTION, 1),
                        new ChoiceOutcome("Debris impacts strain your ship systems", 5, Stat.STAMINA, 10)
                )
        );
    }


}
