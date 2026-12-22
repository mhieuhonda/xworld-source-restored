package g7;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static JsonReader.a f25134a = JsonReader.a.of("nm", "ind", "ks", "hd");

    public static e7.l a(JsonReader jsonReader, com.airbnb.lottie.h hVar) throws IOException {
        String strNextString = null;
        int iNextInt = 0;
        boolean zNextBoolean = false;
        d7.h hVarI = null;
        while (jsonReader.hasNext()) {
            int iSelectName = jsonReader.selectName(f25134a);
            if (iSelectName == 0) {
                strNextString = jsonReader.nextString();
            } else if (iSelectName == 1) {
                iNextInt = jsonReader.nextInt();
            } else if (iSelectName == 2) {
                hVarI = d.i(jsonReader, hVar);
            } else if (iSelectName != 3) {
                jsonReader.skipValue();
            } else {
                zNextBoolean = jsonReader.nextBoolean();
            }
        }
        return new e7.l(strNextString, iNextInt, hVarI, zNextBoolean);
    }
}
