package MainMod.Main;

    import arc.struct.Seq;

    import mindustry.game.Objectives.*;
    import mindustry.type.*;
    
    import static mindustry.content.TechTree.*;

import MainMod.Main.Blocks.CustomBlocks.XNodeBlock;

import static MainMod.Main.Blocks.Walls.*;
    import static MainMod.Main.Blocks.Turrets.*;
    import static MainMod.Main.Blocks.Core.Cores.*;
    import static MainMod.Main.Blocks.Production.Drills.*;
    import static MainMod.Main.Blocks.Production.Crafting.*;
    import static MainMod.Main.Blocks.Power.Power.*;
    import static MainMod.Main.Blocks.Distribution.ItemDistribution.*;
    import static MainMod.Main.Blocks.Units.Constructors.*;
    import static MainMod.Main.Blocks.Units.PayloadConveyors.*;
    import static MainMod.Main.DelivaricaItems.*;
    import static MainMod.Main.DelivaricaUnits.*;
    import static MainMod.Planet.Delivia.*;

public class DelivaricaTechTree {

    public static void load() {
        // Стартовое ядро — coreOff | Starting core — coreOff
        Delivarica.delivia.techTree = nodeRoot("delivia", coreOff, () -> {

            // 1. Логистика (сначала перекрёсток, затем роутер) | Distribution (junction first, then router)
            node(inertialDuct, () -> {
                // Ветка 1: перекрёсток -> одновременно шлюз и затвор | Branch 1
                node(inertialJunction, () -> {
                    node(inertialOverflowGate);
                    node(inertialUnderflowGate);
                });

                // Ветка 2: маршрутизатор -> мост и грузовые конвейеры | Branch 2
                node(inertialRouter, () -> {
                    node(inertialBridge);

                    node(inertialFreightConveyor, Seq.with(new Research(groundConstructor)), () -> {
                        node(inertialFreightRouter);
                    });
                });
            });

            // 2. Добыча | Drills
            node(mechanicalDrill);

            // 3. Производство | Crafting
            node(ramtaniumSmelter, () -> {
                node(lustriteMixer);
            });

            // 4. Энергетика (турбина -> узел) | Power (turbine -> node)
            node(mawTurbine, () -> {
                node(XNodeBlock.xNode);
            });

            // 5. Оборона: отдельно стены, отдельно турели | Defense: walls and turrets separated
            node(chromiumWall, () -> {
                node(chromiumWallBig);
            });

            node(range, () -> {
                node(hawk);
                node(concussion, Seq.with(new Research(sulfur)), () -> {});
            });

            // 6. Улучшенное ядро (дорогое исследование) | Upgraded core (high research cost)
            node(coreReset, ItemStack.with(
                chromium, 5000,
                nickel, 3500,
                ramtanium, 1500,
                lustrite, 800
            ), () -> {});

            // 7. Юниты и конструкторы | Units and constructors
            node(basicCargoConstructor, () -> {
                node(basicComponentConstructor, () -> {
                    // Ветка апгрейдеров брони | Armor upgraders branch
                    node(basicUnitAmplifier, Seq.with(new Produce(ramtanium)), () -> {});

                    // Ветка реконструкторов тира юнитов | Tier reconstructors branch
                    node(groundReconstructor, () -> {
                        node(advancedReconstructor);
                    });

                    // Ветви конструкторов юнитов (наземный; позже — пауковый и летучий) | Unit factories (ground; spider & air later)
                    node(groundConstructor, () -> {
                        node(photon, () -> {
                            node(bunch, Seq.with(
                                new SectorComplete(impact0039),
                                new Research(groundReconstructor)
                            ), () -> {});
                        });

                        node(scrape);
                    });
                });
            });

            // 8. Сектора | Sectors
            node(impact0039);

            // 9. Ресурсы и сплавы | Resources and alloys
            nodeProduce(chromium, () -> {
                nodeProduce(nickel, () -> {
                    nodeProduce(ramtanium, () -> {
                        nodeProduce(lustrite, () -> {});
                    });
                });

                nodeProduce(sulfur, () -> {});
                nodeProduce(tantalum, () -> {});
                nodeProduce(phosphore, () -> {});
            });
        });
    }
}