package Content.Blocks;

import Content.*;

import arc.struct.Seq;

import mindustry.type.*;
import mindustry.world.blocks.payloads.*;
import mindustry.world.blocks.units.*;

import static Content.Blocks.Walls.*;
import static Content.Blocks.Drills.*;

public class Units {

    // Грузовые конвейеры | Payload conveyors
    public static PayloadConveyor
        inertialFreightConveyor;

    public static PayloadRouter
        inertialFreightRouter;

    // Сборщики и фабрики | Constructors and factories
    public static Constructor
        basicComponentConstructor,
        basicCargoConstructor;
    public static Reconstructor
        basicUnitAmplifier, groundReconstructor,
        spiderReconstructor, advancedReconstructor;
    public static UnitFactory
        groundConstructor, spiderConstructor;

    public static void load() {

        // Грузовые конвейеры | Payload conveyors
        inertialFreightConveyor = new PayloadConveyor("inertial-freight-conveyor") {{
            requirements(Category.units, ItemStack.with(DelivaricaItems.chromium, 10));
            canOverdrive = false;
            size = 3;
            moveTime = 45f;
            payloadLimit = 3f;
        }};

        inertialFreightRouter = new PayloadRouter("inertial-freight-router") {{
            requirements(Category.units, ItemStack.with(DelivaricaItems.chromium, 15));
            canOverdrive = false;
            size = 3;
            moveTime = 45f;
            payloadLimit = 3f;
        }};

        // Сборщики и фабрики | Constructors and factories
        basicComponentConstructor = new Constructor("basic-component-constructor") {{
            requirements(Category.units, ItemStack.with(DelivaricaItems.chromium, 40));
            hasPower = true;
            consumePower(1.5f);
            size = 3;
            maxBlockSize = 2;
            buildSpeed = 0.6f;
            filter = Seq.with(chromiumWall, chromiumWallBig);
        }

        @Override
        public void load() {
            super.load();
            inRegion = arc.Core.atlas.find("delivarica-mod-unit-un");
            outRegion = arc.Core.atlas.find("delivarica-mod-unit-out");
        }};

        basicCargoConstructor = new Constructor("basic-cargo-constructor") {{
            requirements(Category.units, ItemStack.with(DelivaricaItems.chromium, 80));
            hasPower = true;
            consumePower(3f);
            size = 3;
            maxBlockSize = 3;
            buildSpeed = 0.35f;
            filter = Seq.with(mechanicalDrill);
        }

        @Override
        public void load() {
            super.load();
            inRegion = arc.Core.atlas.find("delivarica-mod-unit-un");
            outRegion = arc.Core.atlas.find("delivarica-mod-unit-out");
        }};

        basicUnitAmplifier = new Reconstructor("basic-unit-amplifier") {{
            requirements(Category.units, ItemStack.with(DelivaricaItems.chromium, 80));
            size = 3;
            consumePower(2f);
            consumeItems(ItemStack.with(DelivaricaItems.ramtanium, 20));
            constructTime = 60f * 10f;

            upgrades.addAll(
                new UnitType[]{DelivaricaUnits.photon, DelivaricaUnits.photonArmored},
                new UnitType[]{DelivaricaUnits.bunch, DelivaricaUnits.bunchArmored}
            );
        }

        @Override
        public void load() {
            super.load();
            inRegion = arc.Core.atlas.find("delivarica-mod-unit-un");
            outRegion = arc.Core.atlas.find("delivarica-mod-unit-out");
        }};

        groundConstructor = new UnitFactory("ground-constructor") {{
            requirements(Category.units, ItemStack.with(
                DelivaricaItems.chromium, 80,
                DelivaricaItems.nickel, 60
            ));
            size = 3;
            consumePower(1.5f);

            plans = Seq.with(
                new UnitPlan(
                    DelivaricaUnits.photon,
                    60f * 30f,
                    ItemStack.with(DelivaricaItems.chromium, 40, DelivaricaItems.nickel, 35)
                )
            );
        }

        @Override
        public void load() {
            super.load();
            inRegion = arc.Core.atlas.find("delivarica-mod-unit-un");
            outRegion = arc.Core.atlas.find("delivarica-mod-unit-out");
        }};

        spiderConstructor = new UnitFactory("spider-constructor") {{
            requirements(Category.units, ItemStack.with(
                DelivaricaItems.chromium, 120,
                DelivaricaItems.nickel, 80,
                DelivaricaItems.lustrite, 20
            ));
            size = 3;
            consumePower(2f);

            plans = Seq.with(
                new UnitPlan(
                    DelivaricaUnits.scrape,
                    60f * 30f,
                    ItemStack.with(DelivaricaItems.lustrite, 10, DelivaricaItems.nickel, 40)
                )
            );
        }

        @Override
        public void load() {
            super.load();
            outRegion = arc.Core.atlas.find("delivarica-mod-unit-out");
        }};

        groundReconstructor = new Reconstructor("ground-reconstructor") {{
            requirements(Category.units, ItemStack.with(
                DelivaricaItems.chromium, 120,
                DelivaricaItems.nickel, 80
            ));
            size = 3;
            consumePower(2.5f);
            consumeItems(ItemStack.with(
                DelivaricaItems.sulfur, 30,
                DelivaricaItems.nickel, 45
            ));
            constructTime = 60f * 30f;

            upgrades.addAll(
                new UnitType[]{DelivaricaUnits.photon, DelivaricaUnits.bunch}
            );
        }

        @Override
        public void load() {
            super.load();
            outRegion = arc.Core.atlas.find("delivarica-mod-unit-out");
        }};

        spiderReconstructor = new Reconstructor("spider-reconstructor") {{
            requirements(Category.units, ItemStack.with(
                DelivaricaItems.ramtanium, 40,
                DelivaricaItems.nickel, 80,
                DelivaricaItems.lustrite, 30
            ));
            size = 3;
            consumePower(3f);
            consumeItems(ItemStack.with(
                DelivaricaItems.sulfur, 30,
                DelivaricaItems.nickel, 45
            ));
            constructTime = 60f * 30f;

            upgrades.addAll(
                new UnitType[]{DelivaricaUnits.scrape, DelivaricaUnits.dent}
            );
        }

        @Override
        public void load() {
            super.load();
            inRegion = arc.Core.atlas.find("delivarica-mod-unit-un");
            outRegion = arc.Core.atlas.find("delivarica-mod-unit-out");
        }};

        advancedReconstructor = new Reconstructor("advanced-reconstructor") {{
            requirements(Category.units, ItemStack.with(
                DelivaricaItems.chromium, 300,
                DelivaricaItems.ramtanium, 150,
                DelivaricaItems.lustrite, 80
            ));
            size = 5;
            consumePower(5f);
            consumeItems(ItemStack.with(
                DelivaricaItems.ramtanium, 60,
                DelivaricaItems.lustrite, 40
            ));
            constructTime = 60f * 25f;
        }};
    }
}