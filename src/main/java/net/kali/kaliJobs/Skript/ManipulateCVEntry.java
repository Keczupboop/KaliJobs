package net.kali.kaliJobs.Skript;

import ch.njol.skript.Skript;
import ch.njol.skript.lang.Effect;
import ch.njol.skript.lang.Expression;
import ch.njol.skript.lang.Literal;
import ch.njol.skript.lang.SkriptParser;
import ch.njol.util.Kleenean;
import net.kali.kaliJobs.Managers.CVManager;
import org.bukkit.OfflinePlayer;
import org.bukkit.event.Event;
import org.jetbrains.annotations.Nullable;
import org.skriptlang.skript.registration.SyntaxInfo;
import org.skriptlang.skript.registration.SyntaxRegistry;

import java.util.UUID;

public class ManipulateCVEntry extends Effect {

    public static void register(SyntaxRegistry registry) {
        registry.register(
                SyntaxRegistry.EFFECT,
                SyntaxInfo.builder(ManipulateCVEntry.class)
                        .addPattern("kalijobs cv increase %string% by %number% for %offlineplayer%") //matchedPattern = 0
                        .addPattern("kalijobs cv decrease %string% by %number% for %offlineplayer%") //matchedPattern = 1
                        .addPattern("kalijobs cv set %string% to %number% for %offlineplayer%") //matchedPattern = 2
                        .supplier(ManipulateCVEntry::new)
                        .build()
        );
    }

    private Expression<String> keyExpr;
    private Expression<Number> valueExpr;
    private Expression<OfflinePlayer> targetPlayerExpr;
    private int action;

    @Override
    protected void execute(Event event) {
        String key = keyExpr.getSingle(event);
        Number num = valueExpr.getSingle(event);
        OfflinePlayer player = targetPlayerExpr.getSingle(event);

        if (key == null || num == null || player == null) {
            return;
        }

        UUID uuid = player.getUniqueId();
        int value = num.intValue();

        switch (action) {
            case 0 -> {
                CVManager.increase(key, value, uuid);
                break;
            }
            case 1 -> {
                CVManager.decrease(key, value, uuid);
                break;
            }
            case 2 -> {
                CVManager.set(key, value, uuid);
                break;
            }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean init(Expression<?>[] exprs, int matchedPattern, Kleenean isDelayed, SkriptParser.ParseResult parseResult) {
        keyExpr = (Expression<String>) exprs[0];
        valueExpr = (Expression<Number>) exprs[1];
        targetPlayerExpr = (Expression<OfflinePlayer>) exprs[2];
        action = matchedPattern;

        if (keyExpr instanceof Literal<?> literal) {
            String key = ((Literal<String>) literal).getSingle();
            if (!CVManager.keyExists(key)) {
                Skript.error("Nieznany key w jobs increase: '" + key + "'");
                return false;
            }
        }

        return true;
    }

    @Override
    public String toString(@Nullable Event event, boolean debug) {
        String prefix = switch (action) {
            case 0 -> "increase " + keyExpr.toString(event, debug) + " by ";
            case 1 -> "decrease " + keyExpr.toString(event, debug) + " by ";
            default -> "set " + keyExpr.toString(event, debug) + " to ";
        };
        return "kalijobs cv " + prefix + valueExpr.toString(event, debug)
                + " for " + targetPlayerExpr.toString(event, debug);
    }
}
