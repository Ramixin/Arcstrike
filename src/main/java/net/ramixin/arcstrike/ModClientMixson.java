package net.ramixin.arcstrike;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.resources.Identifier;
import net.ramixin.mixson.EventContext;
import net.ramixin.mixson.Mixson;
import net.ramixin.mixson.MixsonCodecs;
import net.ramixin.mixson.enums.DebugOption;
import net.ramixin.mixson.enums.ErrorPolicy;
import net.ramixin.mixson.enums.Lifetime;
import net.ramixin.mixson.util.Index;
import org.apache.commons.lang3.mutable.Mutable;

import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;
import java.util.List;

public class ModClientMixson {

    public static void onInitialize() {
        if(Arcstrike.medium().isDevEnv())
            Mixson.enableDebugOption(DebugOption.EXPORT_PATCHED_FILE);
        ErrorPolicy policy = ModMixson.getPolicy();

        Mixson.registerEvent(
                Mixson.DEFAULT_PRIORITY,
                Lifetime.PERSISTENT,
                policy,
                "arcstrike - add dagger model cases - minecraft:items/crossbow.json",
                idx -> idx.id().toString().equals("minecraft:items/crossbow"),
                ModClientMixson::crossbowItem
        );

        Mixson.registerEvent(
                Mixson.DEFAULT_PRIORITY,
                Lifetime.PERSISTENT,
                policy,
                "arcstrike - generate crossbow models - arcstrike:models/generated/arcstrike/crossbow_missingno",
                idx -> idx.id().equals(Arcstrike.id("models/generated/arcstrike/crossbow_missingno")),
                ModClientMixson::crossbowDaggerModels
        );

        Mixson.registerEvent(
                MixsonCodecs.PNG,
                Mixson.DEFAULT_PRIORITY,
                Lifetime.PERSISTENT,
                policy,
                "arcstrike - generated flipped textures - arcstrike:textures/item/missingno_dagger",
                idx -> idx.id().equals(Arcstrike.id("textures/item/missingno_dagger")),
                ModClientMixson::flippedDaggerTextures
        );
    }

    private static void crossbowItem(EventContext<JsonElement> ctx) {
        JsonObject model = ctx.getFile().getAsJsonObject().getAsJsonObject("model");
        JsonArray modelCases = model.getAsJsonArray("cases");

        JsonObject daggerModelCase = new JsonObject();
        daggerModelCase.addProperty("when", "arcstrike:dagger");
        JsonObject outerModel = new JsonObject();

        outerModel.addProperty("type", "minecraft:select");
        outerModel.addProperty("property", "arcstrike:dagger");
        JsonObject fallback = new JsonObject();

        fallback.addProperty("type", "minecraft:model");
        fallback.addProperty("model", getModelId(Arcstrike.id("missingno"), false).toString());

        outerModel.add("fallback", fallback);
        JsonArray daggerCases = new JsonArray();

        for(Identifier daggerId : Arcstrike.viewDaggerEntries()) {
            JsonObject daggerCase = new JsonObject();
            daggerCase.addProperty("when", daggerId.toString());

            JsonObject daggerModel = new JsonObject();
            daggerModel.addProperty("type", "minecraft:model");
            daggerModel.addProperty("model", getModelId(daggerId, false).toString());

            daggerCase.add("model", daggerModel);
            daggerCases.add(daggerCase);
        }
        outerModel.add("cases", daggerCases);

        daggerModelCase.add("model", outerModel);
        modelCases.add(daggerModelCase);
    }

    private static void crossbowDaggerModels(EventContext<JsonElement> ctx) {
        for(Identifier daggerId : Arcstrike.viewDaggerEntries()) {
            JsonObject model = new JsonObject();
            model.addProperty("parent", "arcstrike:item/crossbow_dagger_template");
            JsonObject textures = new JsonObject();
            textures.addProperty("dagger", getTextureId(daggerId, false).toString());
            model.add("textures", textures);

            ctx.createResource(new Index(getModelId(daggerId, true)), model);
        }
    }

    private static void flippedDaggerTextures(EventContext<BufferedImage> ctx) {
        for(Identifier daggerId : Arcstrike.viewDaggerEntries()) {
            List<Mutable<BufferedImage>> daggerTexture = ctx.captureFiles(new Index(daggerId.withPrefix("textures/item/")));
            if(daggerTexture.isEmpty()) continue;
            BufferedImage texture = daggerTexture.getFirst().get();
            BufferedImage flipped = flipHorizontally(texture);

            ctx.createResource(new Index(getTextureId(daggerId, true)), flipped);
        }
    }

    private static Identifier getModelId(Identifier daggerId, boolean full) {
        Identifier identifier = daggerId.withPrefix("generated/arcstrike/crossbow_");
        if(full) return identifier.withPrefix("models/");
        else return identifier;
    }

    private static Identifier getTextureId(Identifier daggerId, boolean full) {
        Identifier identifier = daggerId.withPrefix("item/generated/arcstrike/");
        if(full) return identifier.withPrefix("textures/");
        else return identifier;
    }

    private static BufferedImage flipHorizontally(BufferedImage image) {
        AffineTransform tx = AffineTransform.getScaleInstance(-1, 1);
        tx.translate(-image.getWidth(null), 0);
        AffineTransformOp op = new AffineTransformOp(tx, AffineTransformOp.TYPE_NEAREST_NEIGHBOR);
        return op.filter(image, null);
    }


}
