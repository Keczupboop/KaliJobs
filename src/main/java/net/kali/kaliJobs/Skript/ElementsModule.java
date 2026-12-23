package net.kali.kaliJobs.Skript;

import org.skriptlang.skript.addon.AddonModule;
import org.skriptlang.skript.addon.SkriptAddon;
import org.skriptlang.skript.registration.SyntaxRegistry;

public class ElementsModule implements AddonModule {
    @Override
    public String name() {
        return "elements";
    }

    @Override
    public void load(SkriptAddon addon) {
        SyntaxRegistry registry = moduleRegistry(addon);
        ManipulateCVEntry.register(registry);
        GetCVValue.register(registry);
    }
}
