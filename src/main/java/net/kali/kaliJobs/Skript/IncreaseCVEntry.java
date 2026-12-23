package net.kali.kaliJobs.Skript;

import ch.njol.skript.Skript;
import ch.njol.skript.lang.Effect;
import ch.njol.skript.lang.Expression;
import ch.njol.skript.lang.Literal;
import ch.njol.skript.lang.SkriptParser;
import ch.njol.util.Kleenean;
import net.kali.kaliJobs.Configs.CVConfigManager;
import net.kali.kaliJobs.Managers.CVManager;
import org.bukkit.OfflinePlayer;
import org.bukkit.event.Event;
import org.jetbrains.annotations.Nullable;
import org.skriptlang.skript.registration.SyntaxInfo;
import org.skriptlang.skript.registration.SyntaxRegistry;

import java.util.UUID;

public class IncreaseCVEntry extends Effect {

    public static void register(SyntaxRegistry registry) {
        registry.register(
                SyntaxRegistry.EFFECT,
                SyntaxInfo.builder(IncreaseCVEntry.class)
                        .addPattern("jobs increase %string% by %number% for %offlineplayer%")
                        .supplier(IncreaseCVEntry::new)
                        .build()
        );
    }

    private Expression<String> entryName;
    private Expression<Number> amount;
    private Expression<OfflinePlayer> targetPlayer;

    @Override
    protected void execute(Event event) {
        String name = entryName.getSingle(event);
        Number num = amount.getSingle(event);
        OfflinePlayer player = targetPlayer.getSingle(event);

        if (name == null || num == null || player == null) {
            return;
        }

        UUID uuid = player.getUniqueId();
        int value = num.intValue();

        CVManager.increase(name, value, uuid);
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean init(Expression<?>[] exprs, int matchedPattern, Kleenean isDelayed, SkriptParser.ParseResult parseResult) {
        entryName = (Expression<String>) exprs[0];
        amount = (Expression<Number>) exprs[1];
        targetPlayer = (Expression<OfflinePlayer>) exprs[2];

        if (entryName instanceof Literal<?> literal) {
            String entry = ((Literal<String>) literal).getSingle();
            if (!CVManager.entryExists(entry)) {
                Skript.error("Nieznane entry w jobs increase: '" + entry + "'");
                return false;
            }
        }

        return true;
    }

    @Override
    public String toString(@Nullable Event event, boolean debug) {
        return "jobs increase " + entryName.toString(event, debug)
                + " by " + amount.toString(event, debug)
                + " for " + targetPlayer.toString(event, debug);
    }
}
