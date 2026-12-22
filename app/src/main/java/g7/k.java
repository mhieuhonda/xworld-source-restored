package g7;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final JsonReader.a f25127f = JsonReader.a.of("ef");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final JsonReader.a f25128g = JsonReader.a.of("nm", "v");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d7.a f25129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d7.b f25130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d7.b f25131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d7.b f25132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d7.b f25133e;

    public final void a(JsonReader jsonReader, com.airbnb.lottie.h hVar) throws IOException {
        jsonReader.beginObject();
        String strNextString = "";
        while (jsonReader.hasNext()) {
            int iSelectName = jsonReader.selectName(f25128g);
            if (iSelectName != 0) {
                if (iSelectName == 1) {
                    strNextString.getClass();
                    switch (strNextString) {
                        case "Distance":
                            this.f25132d = d.parseFloat(jsonReader, hVar);
                            break;
                        case "Opacity":
                            this.f25130b = d.parseFloat(jsonReader, hVar, false);
                            break;
                        case "Direction":
                            this.f25131c = d.parseFloat(jsonReader, hVar, false);
                            break;
                        case "Shadow Color":
                            this.f25129a = d.c(jsonReader, hVar);
                            break;
                        case "Softness":
                            this.f25133e = d.parseFloat(jsonReader, hVar);
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                } else {
                    jsonReader.skipName();
                    jsonReader.skipValue();
                }
            } else {
                strNextString = jsonReader.nextString();
            }
        }
        jsonReader.endObject();
    }

    public j b(JsonReader jsonReader, com.airbnb.lottie.h hVar) throws IOException {
        d7.b bVar;
        d7.b bVar2;
        d7.b bVar3;
        d7.b bVar4;
        while (jsonReader.hasNext()) {
            if (jsonReader.selectName(f25127f) != 0) {
                jsonReader.skipName();
                jsonReader.skipValue();
            } else {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    a(jsonReader, hVar);
                }
                jsonReader.endArray();
            }
        }
        d7.a aVar = this.f25129a;
        if (aVar == null || (bVar = this.f25130b) == null || (bVar2 = this.f25131c) == null || (bVar3 = this.f25132d) == null || (bVar4 = this.f25133e) == null) {
            return null;
        }
        return new j(aVar, bVar, bVar2, bVar3, bVar4);
    }
}
