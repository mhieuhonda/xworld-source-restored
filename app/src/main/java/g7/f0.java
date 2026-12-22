package g7;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JsonReader.a f25116a = JsonReader.a.of("nm", "r", "hd");

    public static e7.h a(JsonReader jsonReader, com.airbnb.lottie.h hVar) throws IOException {
        boolean zNextBoolean = false;
        String strNextString = null;
        d7.b bVar = null;
        while (jsonReader.hasNext()) {
            int iSelectName = jsonReader.selectName(f25116a);
            if (iSelectName == 0) {
                strNextString = jsonReader.nextString();
            } else if (iSelectName == 1) {
                bVar = d.parseFloat(jsonReader, hVar, true);
            } else if (iSelectName != 2) {
                jsonReader.skipValue();
            } else {
                zNextBoolean = jsonReader.nextBoolean();
            }
        }
        if (zNextBoolean) {
            return null;
        }
        return new e7.h(strNextString, bVar);
    }
}
