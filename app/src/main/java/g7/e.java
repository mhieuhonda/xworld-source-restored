package g7;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JsonReader.a f25112a = JsonReader.a.of("ef");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final JsonReader.a f25113b = JsonReader.a.of("ty", "v");

    public static e7.a a(JsonReader jsonReader, com.airbnb.lottie.h hVar) throws IOException {
        jsonReader.beginObject();
        e7.a aVar = null;
        while (true) {
            boolean z10 = false;
            while (jsonReader.hasNext()) {
                int iSelectName = jsonReader.selectName(f25113b);
                if (iSelectName != 0) {
                    if (iSelectName != 1) {
                        jsonReader.skipName();
                        jsonReader.skipValue();
                    } else if (z10) {
                        aVar = new e7.a(d.parseFloat(jsonReader, hVar));
                    } else {
                        jsonReader.skipValue();
                    }
                } else if (jsonReader.nextInt() == 0) {
                    z10 = true;
                }
            }
            jsonReader.endObject();
            return aVar;
        }
    }

    public static e7.a b(JsonReader jsonReader, com.airbnb.lottie.h hVar) throws IOException {
        e7.a aVar = null;
        while (jsonReader.hasNext()) {
            if (jsonReader.selectName(f25112a) != 0) {
                jsonReader.skipName();
                jsonReader.skipValue();
            } else {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    e7.a aVarA = a(jsonReader, hVar);
                    if (aVarA != null) {
                        aVar = aVarA;
                    }
                }
                jsonReader.endArray();
            }
        }
        return aVar;
    }
}
