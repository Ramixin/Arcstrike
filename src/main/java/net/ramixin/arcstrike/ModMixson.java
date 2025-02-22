package net.ramixin.arcstrike;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.ramixin.arcstrike.items.DaggerItem;
import net.ramixin.mixson.atp.annotations.events.MixsonEvent;
import net.ramixin.mixson.inline.EventContext;
import org.jetbrains.annotations.NotNull;

@SuppressWarnings("unused")
public class ModMixson {

    @MixsonEvent("items/crossbow")
    private static void arcstrike$modifyCrossbowItemJson(EventContext<JsonElement> context) {
        JsonElement elem = context.getFile();
        JsonObject daggerCase = new JsonObject();
        daggerCase.addProperty("when", "dagger");
        JsonObject model = getDaggerModel();
        daggerCase.add("model", model);
        elem.getAsJsonObject().getAsJsonObject("model").getAsJsonObject("on_false").getAsJsonArray("cases").add(daggerCase);
    }

    private static @NotNull JsonObject getDaggerModel() {
        JsonObject model = new JsonObject();
        model.addProperty("type", "minecraft:select");
        JsonArray daggerCases = getDaggerModelCases();
        model.add("cases", daggerCases);
        JsonObject fallback = new JsonObject();
        fallback.addProperty("type", "minecraft:model");
        fallback.addProperty("model", "minecraft:item/crossbow");
        model.add("fallback", fallback);
        model.addProperty("property", "arcstrike:dagger_type");
        return model;
    }

    private static @NotNull JsonArray getDaggerModelCases() {
        JsonArray daggerCases = new JsonArray();
        for(DaggerItem.DaggerType type : DaggerItem.DaggerType.values()) {
            JsonObject specificCase = new JsonObject();
            specificCase.addProperty("when", type.asString());
            JsonObject modelInCase = new JsonObject();
            modelInCase.addProperty("type", "minecraft:model");
            modelInCase.addProperty("model", "arcstrike:item/crossbow_"+type.asString()+"_dagger");
            specificCase.add("model", modelInCase);
            daggerCases.add(specificCase);
        }
        return daggerCases;
    }

}
