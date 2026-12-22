package y8;

import com.reown.sign.common.model.vo.clientsync.session.payload.SessionRequestVO;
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
public final class b extends JsonAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JsonReader.Options f47860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JsonAdapter f47861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final JsonAdapter f47862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JsonAdapter f47863d;

    public b(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("method", "params", "expiryTimestamp");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(...)");
        this.f47860a = optionsOf;
        JsonAdapter jsonAdapterAdapter = moshi.adapter(String.class, m1.emptySet(), "method");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        this.f47861b = jsonAdapterAdapter;
        JsonAdapter jsonAdapterAdapter2 = moshi.adapter(Object.class, m1.emptySet(), "params");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "adapter(...)");
        this.f47862c = jsonAdapterAdapter2;
        JsonAdapter jsonAdapterAdapter3 = moshi.adapter(Long.TYPE, m1.emptySet(), "expiryTimestamp");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "adapter(...)");
        this.f47863d = jsonAdapterAdapter3;
    }

    private final JSONArray b(JSONArray jSONArray, List list) {
        for (Object obj : list) {
            if (obj instanceof List) {
                jSONArray.put(b(new JSONArray(), (List) obj));
            } else if (obj instanceof Map) {
                jSONArray.put(a(new JSONObject(), (Map) obj));
            } else if (obj instanceof String) {
                try {
                    Object objFromJson = this.f47862c.fromJson((String) obj);
                    if (objFromJson instanceof List) {
                        jSONArray.put(b(new JSONArray(), (List) objFromJson));
                    } else if (objFromJson instanceof Map) {
                        jSONArray.put(a(new JSONObject(), (Map) objFromJson));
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

    public final JSONObject a(JSONObject jSONObject, Map map) throws JSONException {
        Intrinsics.checkNotNull(map, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof List) {
                value = b(new JSONArray(), (List) value);
            } else if (value instanceof Map) {
                value = a(new JSONObject(), (Map) value);
            } else if (value instanceof Number) {
                Number number = (Number) value;
                value = number.doubleValue() % ((double) 1) == androidx.camera.video.b.AUDIO_AMPLITUDE_NONE ? Long.valueOf(number.longValue()) : Double.valueOf(number.doubleValue());
            } else if (value == null) {
                value = JSONObject.NULL;
            }
            jSONObject.putOpt(str, value);
        }
        return jSONObject;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(38);
        sb2.append("GeneratedJsonAdapter(");
        sb2.append("SessionRequestVO");
        sb2.append(')');
        return sb2.toString();
    }

    @Override // com.squareup.moshi.JsonAdapter
    @NotNull
    public SessionRequestVO fromJson(@NotNull JsonReader reader) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        String str = null;
        String string = null;
        Long l10 = null;
        while (reader.hasNext()) {
            int iSelectName = reader.selectName(this.f47860a);
            if (iSelectName == -1) {
                reader.skipName();
                reader.skipValue();
            } else if (iSelectName == 0) {
                str = (String) this.f47861b.fromJson(reader);
                if (str == null) {
                    throw Util.unexpectedNull("method", "method", reader);
                }
            } else if (iSelectName == 1) {
                Object objFromJson = this.f47862c.fromJson(reader);
                if (objFromJson == null) {
                    throw Util.unexpectedNull("params", "params", reader);
                }
                string = objFromJson instanceof List ? b(new JSONArray(), (List) objFromJson).toString() : a(new JSONObject(), (Map) objFromJson).toString();
            } else if (iSelectName == 2 && (l10 = (Long) this.f47863d.fromJson(reader)) == null) {
                throw Util.unexpectedNull("expiryTimestamp", "expiryTimestamp", reader);
            }
        }
        reader.endObject();
        if (str == null) {
            throw Util.missingProperty("method", "method", reader);
        }
        if (string != null) {
            return new SessionRequestVO(str, string, l10);
        }
        throw Util.missingProperty("params", "params", reader);
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, SessionRequestVO sessionRequestVO) throws IllegalAccessException, IOException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (sessionRequestVO == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("method");
        this.f47861b.toJson(writer, sessionRequestVO.getMethod());
        writer.name("params");
        e eVarValueSink = writer.valueSink();
        try {
            String json = this.f47862c.toJson(sessionRequestVO.getParams());
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            eVarValueSink.writeUtf8(z.replace$default(z.replace$default(e0.removeSurrounding(json, (CharSequence) "\""), "\\\"", "\"", false, 4, (Object) null), "\\\\\"", "\\\"", false, 4, (Object) null));
            kotlin.io.b.closeFinally(eVarValueSink, null);
            if (sessionRequestVO.getExpiryTimestamp() != null) {
                writer.name("expiryTimestamp");
                this.f47863d.toJson(writer, sessionRequestVO.getExpiryTimestamp());
            }
            writer.endObject();
        } finally {
        }
    }
}
