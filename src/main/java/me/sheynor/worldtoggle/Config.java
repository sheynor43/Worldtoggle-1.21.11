package me.sheynor.worldtoggle;

import net.neoforged.neoforge.common.ModConfigSpec;

/** config/worldtoggle-server.toml */
public final class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.ConfigValue<String> LANGUAGE = BUILDER
            .comment("Message language: ru or en")
            .define("language", "ru", v -> "ru".equals(v) || "en".equals(v));
    public static final ModConfigSpec.BooleanValue NETHER_ENABLED_BY_DEFAULT = BUILDER
            .comment("Is the Nether enabled in a new world (until /worldtoggle changes it)")
            .define("netherEnabledByDefault", false);
    public static final ModConfigSpec.BooleanValue END_ENABLED_BY_DEFAULT = BUILDER
            .comment("Is the End enabled in a new world (until /worldtoggle changes it)")
            .define("endEnabledByDefault", false);
    public static final ModConfigSpec.BooleanValue CREATIVE_BYPASS = BUILDER
            .comment("Players in creative mode can use portals to disabled dimensions")
            .define("creativeBypass", true);
    public static final ModConfigSpec.BooleanValue NO_ELYTRA_IN_END = BUILDER
            .comment("Take elytra off players in the End (moved to inventory or dropped)")
            .define("noElytraInEnd", true);

    static final ModConfigSpec SPEC = BUILDER.build();

    private Config() {}

    static boolean english() {
        return "en".equals(LANGUAGE.get());
    }
}
