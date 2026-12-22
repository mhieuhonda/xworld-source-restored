package y8;

import com.reown.sign.common.model.vo.clientsync.session.payload.SessionEventVO;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.internal.Util;
import fe.e;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Map;
import kotlin.collections.m1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.e0;
import kotlin.text.z;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends JsonAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JsonReader.Options f47857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JsonAdapter f47858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final JsonAdapter f47859c;

    public a(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("name", "data");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(...)");
        this.f47857a = optionsOf;
        JsonAdapter jsonAdapterAdapter = moshi.adapter(String.class, m1.emptySet(), "name");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        this.f47858b = jsonAdapterAdapter;
        JsonAdapter jsonAdapterAdapter2 = moshi.adapter(Object.class, m1.emptySet(), "data");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "adapter(...)");
        this.f47859c = jsonAdapterAdapter2;
    }

    public final JSONArray a(JSONArray jSONArray, List list) {
        for (Object obj : list) {
            if (obj instanceof List) {
                jSONArray.put(a(new JSONArray(), (List) obj));
            } else if (obj instanceof Map) {
                jSONArray.put(b(new JSONObject(), (Map) obj));
            } else if (obj instanceof String) {
                try {
                    Object objFromJson = this.f47859c.fromJson((String) obj);
                    if (objFromJson instanceof List) {
                        jSONArray.put(a(new JSONArray(), (List) objFromJson));
                    } else if (objFromJson instanceof Map) {
                        jSONArray.put(b(new JSONObject(), (Map) objFromJson));
                    } else {
                        if (!(objFromJson instanceof Number)) {
                            throw new IllegalArgumentException("Failed Deserializing Unknown Type " + obj);
                        }
                        jSONArray.put(((String) obj).toString());
                    }
                } catch (Exception unused) {
                    jSONArray.put(obj);
                }
            } else if (obj instanceof Number) {
                Number number = (Number) obj;
                jSONArray.put(number.doubleValue() % ((double) 1) == androidx.camera.video.b.AUDIO_AMPLITUDE_NONE ? Long.valueOf(number.longValue()) : Double.valueOf(number.doubleValue()));
            } else {
                if (obj == null) {
                    obj = JSONObject.NULL;
                }
                jSONArray.put(obj);
            }
        }
        return jSONArray;
    }

    public final JSONObject b(JSONObject jSONObject, Map map) throws JSONException {
        Intrinsics.checkNotNull(map, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof List) {
                jSONObject.putOpt(str, a(new JSONArray(), (List) value));
            } else if (value instanceof Map) {
                jSONObject.putOpt(str, b(new JSONObject(), (Map) value));
            } else if (value instanceof Number) {
                Number number = (Number) value;
                jSONObject.put(str, number.doubleValue() % ((double) 1) == androidx.camera.video.b.AUDIO_AMPLITUDE_NONE ? Long.valueOf(number.longValue()) : Double.valueOf(number.doubleValue()));
            } else {
                if (value == null) {
                    value = JSONObject.NULL;
                }
                jSONObject.putOpt(str, value);
            }
        }
        return jSONObject;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(38);
        sb2.append("GeneratedJsonAdapter(");
        sb2.append("SessionEventVO");
        sb2.append(')');
        return sb2.toString();
    }

    @Override // com.squareup.moshi.JsonAdapter
    @NotNull
    public SessionEventVO fromJson(@NotNull JsonReader reader) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        String str = null;
        String string = null;
        while (reader.hasNext()) {
            int iSelectName = reader.selectName(this.f47857a);
            if (iSelectName == -1) {
                reader.skipName();
                reader.skipValue();
            } else if (iSelectName == 0) {
                str = (String) this.f47858b.fromJson(reader);
                if (str == null) {
                    throw Util.unexpectedNull("name", "name", reader);
                }
            } else if (iSelectName == 1) {
                Object objFromJson = this.f47859c.fromJson(reader);
                if (objFromJson == null) {
                    throw Util.unexpectedNull("data", "data", reader);
                }
                if (objFromJson instanceof List) {
                    string = a(new JSONArray(), (List) objFromJson).toString();
                } else if (objFromJson instanceof Map) {
                    string = b(new JSONObject(), (Map) objFromJson).toString();
                } else if (objFromJson instanceof Number) {
                    Number number = (Number) objFromJson;
                    string = (number.doubleValue() % ((double) 1) == androidx.camera.video.b.AUDIO_AMPLITUDE_NONE ? Long.valueOf(number.longValue()) : Double.valueOf(number.doubleValue())).toString();
                } else {
                    string = objFromJson.toString();
                }
            } else {
                continue;
            }
        }
        reader.endObject();
        if (str == null) {
            throw Util.missingProperty("name", "name", reader);
        }
        if (string != null) {
            return new SessionEventVO(str, string);
        }
        throw Util.missingProperty("data", "data", reader);
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, SessionEventVO sessionEventVO) throws IllegalAccessException, IOException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (sessionEventVO == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("name");
        this.f47858b.toJson(writer, sessionEventVO.getName());
        writer.name("data");
        e eVarValueSink = writer.valueSink();
        try {
            String json = this.f47859c.toJson(sessionEventVO.getData());
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            eVarValueSink.writeUtf8(z.replace$default(z.replace$default(e0.removeSurrounding(json, (CharSequence) "\""), "\\\"", "\"", false, 4, (Object) null), "\\\\\"", "\\\"", false, 4, (Object) null));
            kotlin.io.b.closeFinally(eVarValueSink, null);
            writer.endObject();
        } finally {
        }
    }
}
