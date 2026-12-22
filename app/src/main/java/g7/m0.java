package g7;

import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JsonReader.a f25139a = JsonReader.a.of("s", "e", "o", "nm", "m", "hd");

    public static ShapeTrimPath a(JsonReader jsonReader, com.airbnb.lottie.h hVar) throws IOException {
        String strNextString = null;
        ShapeTrimPath.Type typeForId = null;
        d7.b bVar = null;
        d7.b bVar2 = null;
        d7.b bVar3 = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            int iSelectName = jsonReader.selectName(f25139a);
            if (iSelectName == 0) {
                bVar = d.parseFloat(jsonReader, hVar, false);
            } else if (iSelectName == 1) {
                bVar2 = d.parseFloat(jsonReader, hVar, false);
            } else if (iSelectName == 2) {
                bVar3 = d.parseFloat(jsonReader, hVar, false);
            } else if (iSelectName == 3) {
                strNextString = jsonReader.nextString();
            } else if (iSelectName == 4) {
                typeForId = ShapeTrimPath.Type.forId(jsonReader.nextInt());
            } else if (iSelectName != 5) {
                jsonReader.skipValue();
            } else {
                zNextBoolean = jsonReader.nextBoolean();
            }
        }
        return new ShapeTrimPath(strNextString, typeForId, bVar, bVar2, bVar3, zNextBoolean);
    }
}
