package pro.xworld.app.net.base;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B/\u0012\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004\u0012\u0016\u0010\u0005\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u0006\"\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0002\u0010\u0017J\u0015\u0010\u0014\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0015\u001a\u00020\u0007¢\u0006\u0002\u0010\u0018R\u0019\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0005\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0019\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lpro/xworld/app/net/base/JsonResponseParser;", o5.a.GPS_DIRECTION_TRUE, "", "clazz", "Ljava/lang/Class;", UserMetadata.KEYDATA_FILENAME, "", "", "<init>", "(Ljava/lang/Class;[Ljava/lang/String;)V", "getClazz", "()Ljava/lang/Class;", "getKeys", "()[Ljava/lang/String;", "[Ljava/lang/String;", "gson", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "getGson", "()Lcom/google/gson/Gson;", "parse", "response", "Lcom/google/gson/JsonElement;", "(Lcom/google/gson/JsonElement;)Ljava/lang/Object;", "(Ljava/lang/String;)Ljava/lang/Object;", "net_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class JsonResponseParser<T> {
    private final Class<T> clazz;
    private final Gson gson;

    @NotNull
    private final String[] keys;

    public JsonResponseParser(Class<T> cls, @NotNull String... keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        this.clazz = cls;
        this.keys = keys;
        this.gson = new GsonBuilder().setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES).create();
    }

    public final Class<T> getClazz() {
        return this.clazz;
    }

    public final Gson getGson() {
        return this.gson;
    }

    @NotNull
    public final String[] getKeys() {
        return this.keys;
    }

    public final T parse(@NotNull JsonElement response) throws JsonParseException {
        Intrinsics.checkNotNullParameter(response, "response");
        String[] strArr = this.keys;
        if (!(strArr.length == 0)) {
            for (String str : strArr) {
                response = response.getAsJsonObject().get(str);
                Intrinsics.checkNotNullExpressionValue(response, "get(...)");
            }
        }
        try {
            return (T) this.gson.fromJson(response, (Class) this.clazz);
        } catch (Exception e10) {
            e10.printStackTrace();
            throw new JsonParseException(e10.getMessage());
        }
    }

    public final T parse(@NotNull String response) throws Exception {
        Intrinsics.checkNotNullParameter(response, "response");
        JsonElement string = JsonParser.parseString(response);
        Intrinsics.checkNotNull(string);
        return parse(string);
    }
}
