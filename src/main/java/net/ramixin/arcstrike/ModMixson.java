package net.ramixin.arcstrike;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.resources.Identifier;
import net.ramixin.mixson.EventContext;
import net.ramixin.mixson.Mixson;
import net.ramixin.mixson.enums.ErrorPolicy;
import net.ramixin.mixson.enums.Lifetime;

public class ModMixson {

    public static void onInitialize() {
        ErrorPolicy policy = getPolicy();

        Mixson.registerEvent(
                Mixson.DEFAULT_PRIORITY,
                Lifetime.PERSISTENT,
                policy,
                "arcstrike - change loyalty tag - minecraft:enchantment/loyalty",
                idx -> idx.id().equals(Identifier.parse("enchantment/loyalty")),
                ModMixson::changeLoyaltyTag
        );
    }

    private static void changeLoyaltyTag(EventContext<JsonElement> ctx) {
        JsonObject root = ctx.getFile().getAsJsonObject();
        root.addProperty("supported_items", "#arcstrike:enchantable/accepts_loyalty");
    }

    public static ErrorPolicy getPolicy() {
        return Arcstrike.medium().isDevEnv() ? ErrorPolicy.THROW : ErrorPolicy.LOG;
    }
}
