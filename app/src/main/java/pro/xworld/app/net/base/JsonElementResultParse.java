package pro.xworld.app.net.base;

import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;

/* JADX INFO: loaded from: classes7.dex */
public class JsonElementResultParse implements ResultParse<JsonElement> {
    private String[] keys;

    public JsonElementResultParse() {
        this(new String[0]);
    }

    public JsonElementResultParse(String... strArr) {
        this.keys = strArr;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // pro.xworld.app.net.base.ResultParse
    public JsonElement parse(JsonElement jsonElement) throws JsonParseException {
        String[] strArr = this.keys;
        if (strArr != null && strArr.length > 0) {
            for (String str : strArr) {
                jsonElement = jsonElement.getAsJsonObject().get(str);
            }
        }
        return jsonElement;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // pro.xworld.app.net.base.ResultParse
    public JsonElement parse(String str) throws JsonParseException {
        return parse(new JsonParser().parse(str));
    }
}
