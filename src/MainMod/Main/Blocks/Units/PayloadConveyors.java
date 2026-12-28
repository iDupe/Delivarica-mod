package MainMod.Main.Blocks.Units;

    import mindustry.type.*;
    import mindustry.world.blocks.payloads.*;
    import MainMod.Main.*;

public class PayloadConveyors {

    // Грузовые конвейеры | Payload conveyors
    public static PayloadConveyor 
        inertialFreightConveyor;

    public static PayloadRouter 
        inertialFreightRouter;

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
    }
}
