package pro.xworld.app.net.base;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;

/* JADX INFO: loaded from: classes7.dex */
public class GsonResultParse<T> implements ResultParse<T> {
    public static Gson gson = new GsonBuilder().setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES).create();
    private final Class<T> clazz;
    private final String[] keys;

    public GsonResultParse(Class<T> cls) {
        this(cls, new String[0]);
    }

    @Override // pro.xworld.app.net.base.ResultParse
    public T parse(JsonElement jsonElement) throws JsonParseException {
        String[] strArr = this.keys;
        if (strArr != null && strArr.length > 0) {
            for (String str : strArr) {
                jsonElement = jsonElement.getAsJsonObject().get(str);
            }
        }
        try {
            return (T) gson.fromJson(jsonElement, (Class) this.clazz);
        } catch (Exception e10) {
            throw new JsonParseException(e10.getMessage());
        }
    }

    public GsonResultParse(Class<T> cls, String... strArr) {
        this.clazz = cls;
        this.keys = strArr;
    }

    @Override // pro.xworld.app.net.base.ResultParse
    public T parse(String str) throws JsonParseException {
        return parse(new JsonParser().parse(str));
    }
}
