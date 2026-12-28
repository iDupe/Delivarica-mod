package MainMod.Main.Blocks.CustomBlocks;

    import mindustry.world.blocks.distribution.*;

// Кастомный маршрутизатор каналов | Custom duct router
public class InertialDuctRouter extends DuctRouter {
    public InertialDuctRouter() {
        super("inertial-router");
    }

    @Override
    public void load() {
        super.load();
        topRegion = region;
    }
}
