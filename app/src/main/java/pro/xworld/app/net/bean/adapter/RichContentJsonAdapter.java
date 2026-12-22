package pro.xworld.app.net.bean.adapter;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import pro.xworld.app.net.bean.rich.RichContent;
import pro.xworld.app.net.bean.rich.RichGifContent;
import pro.xworld.app.net.bean.rich.RichImageContent;
import pro.xworld.app.net.bean.rich.RichOtherContent;
import pro.xworld.app.net.bean.rich.RichTextContent;
import pro.xworld.app.net.bean.rich.RichVideoContent;

/* JADX INFO: loaded from: classes7.dex */
public class RichContentJsonAdapter implements JsonSerializer<RichContent>, JsonDeserializer<RichContent> {
    @Override // com.google.gson.JsonDeserializer
    public RichContent deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        String asString = jsonElement.getAsJsonObject().get("t").getAsString();
        if (asString == null) {
            return null;
        }
        switch (asString) {
        }
        return null;
    }

    @Override // com.google.gson.JsonSerializer
    public JsonElement serialize(RichContent richContent, Type type, JsonSerializationContext jsonSerializationContext) {
        if (richContent instanceof RichTextContent) {
            JsonElement jsonElementSerialize = jsonSerializationContext.serialize(richContent, RichTextContent.class);
            if (jsonElementSerialize.isJsonObject()) {
                jsonElementSerialize.getAsJsonObject().addProperty("t", "text");
            }
            return jsonElementSerialize;
        }
        if (richContent instanceof RichImageContent) {
            JsonElement jsonElementSerialize2 = jsonSerializationContext.serialize(richContent, RichImageContent.class);
            if (jsonElementSerialize2.isJsonObject()) {
                jsonElementSerialize2.getAsJsonObject().addProperty("t", RichContent.RICH_TYPE_IMAGE);
            }
            return jsonElementSerialize2;
        }
        if (richContent instanceof RichVideoContent) {
            JsonElement jsonElementSerialize3 = jsonSerializationContext.serialize(richContent, RichVideoContent.class);
            if (jsonElementSerialize3.isJsonObject()) {
                jsonElementSerialize3.getAsJsonObject().addProperty("t", "video");
            }
            return jsonElementSerialize3;
        }
        if (richContent instanceof RichOtherContent) {
            JsonElement jsonElementSerialize4 = jsonSerializationContext.serialize(richContent, RichOtherContent.class);
            if (jsonElementSerialize4.isJsonObject()) {
                jsonElementSerialize4.getAsJsonObject().addProperty("t", "other");
            }
            return jsonElementSerialize4;
        }
        if (!(richContent instanceof RichGifContent)) {
            return null;
        }
        JsonElement jsonElementSerialize5 = jsonSerializationContext.serialize(richContent, RichGifContent.class);
        if (jsonElementSerialize5.isJsonObject()) {
            jsonElementSerialize5.getAsJsonObject().addProperty("t", RichContent.RICH_TYPE_GIF);
        }
        return jsonElementSerialize5;
    }
}
