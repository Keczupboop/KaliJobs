package net.kali.kaliJobs.Skript;

import ch.njol.skript.lang.Expression;
import ch.njol.skript.lang.SkriptParser;
import ch.njol.skript.lang.util.SimpleExpression;
import ch.njol.util.Kleenean;
import net.kali.kaliJobs.Managers.CVManager;
import org.bukkit.OfflinePlayer;
import org.bukkit.event.Event;
import org.jetbrains.annotations.Nullable;
import org.skriptlang.skript.registration.SyntaxInfo;
import org.skriptlang.skript.registration.SyntaxRegistry;
import org.skriptlang.skript.util.Priority;

import java.util.UUID;

public class GetCVValue extends SimpleExpression<Integer> {
    public static void register(SyntaxRegistry registry) {
        registry.register(
                SyntaxRegistry.EXPRESSION,
                SyntaxInfo.Expression.builder(GetCVValue.class, Integer.class)
                        .addPattern("kalijobs cv get %string% of %offlineplayer%")
                        .supplier(GetCVValue::new)
                        .priority(Priority.base())
                        .build()
        );
    }

    private Expression<String> keyExpr;
    private Expression<OfflinePlayer> targetPlayerExpr;

    @Override
    protected Integer @Nullable [] get(Event event) {
        String key = keyExpr.getSingle(event);
        OfflinePlayer player = targetPlayerExpr.getSingle(event);

        if (key == null || player == null) {
            return new Integer[0];
        }

        UUID uuid = player.getUniqueId();

        int value = CVManager.get(uuid, key);

        return new Integer[]{value};
    }

    @Override
    public boolean isSingle() {
        return true;
    }

    @Override
    public Class<? extends Integer> getReturnType() {
        return Integer.class;
    }

    @Override
    public String toString(@Nullable Event event, boolean debug) {
        return "kalijobs cv get " + keyExpr.toString(event, debug) + " of " + targetPlayerExpr.toString(event, debug);
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean init(Expression<?>[] exprs, int matchedPattern, Kleenean isDelayed, SkriptParser.ParseResult parseResult) {
        keyExpr = (Expression<String>) exprs[0];
        targetPlayerExpr = (Expression<OfflinePlayer>) exprs[1];
        return true;
    }
}
