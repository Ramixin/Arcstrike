package net.ramixin.arcstrike;

import com.chocohead.mm.api.ClassTinkerers;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.MappingResolver;

public class ArcstrikeEarlyLoader implements Runnable {

    @Override
    public void run() {

        Arcstrike.LOGGER.info("Initializing Arcstrike (1/2)");
        MappingResolver remapper = FabricLoader.getInstance().getMappingResolver();
        String clickEventAction = remapper.mapClassName("intermediary", "net.minecraft.class_1764$class_10393");
        ClassTinkerers.enumBuilder(clickEventAction, String.class).addEnum("DAGGER", "dagger").build();

    }
}
