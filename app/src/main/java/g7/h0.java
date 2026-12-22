package g7;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class h0 implements n0 {
    public static final h0 INSTANCE = new h0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JsonReader.a f25118a = JsonReader.a.of("c", "v", "i", "o");

    @Override // g7.n0
    public e7.i parse(JsonReader jsonReader, float f10) throws IOException {
        if (jsonReader.peek() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.beginArray();
        }
        jsonReader.beginObject();
        List listF = null;
        List listF2 = null;
        List listF3 = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            int iSelectName = jsonReader.selectName(f25118a);
            if (iSelectName == 0) {
                zNextBoolean = jsonReader.nextBoolean();
            } else if (iSelectName == 1) {
                listF = s.f(jsonReader, f10);
            } else if (iSelectName == 2) {
                listF2 = s.f(jsonReader, f10);
            } else if (iSelectName != 3) {
                jsonReader.skipName();
                jsonReader.skipValue();
            } else {
                listF3 = s.f(jsonReader, f10);
            }
        }
        jsonReader.endObject();
        if (jsonReader.peek() == JsonReader.Token.END_ARRAY) {
            jsonReader.endArray();
        }
        if (listF == null || listF2 == null || listF3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (listF.isEmpty()) {
            return new e7.i(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = listF.size();
        PointF pointF = (PointF) listF.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 1; i10 < size; i10++) {
            PointF pointF2 = (PointF) listF.get(i10);
            int i11 = i10 - 1;
            arrayList.add(new c7.a(com.airbnb.lottie.utils.l.addPoints((PointF) listF.get(i11), (PointF) listF3.get(i11)), com.airbnb.lottie.utils.l.addPoints(pointF2, (PointF) listF2.get(i10)), pointF2));
        }
        if (zNextBoolean) {
            PointF pointF3 = (PointF) listF.get(0);
            int i12 = size - 1;
            arrayList.add(new c7.a(com.airbnb.lottie.utils.l.addPoints((PointF) listF.get(i12), (PointF) listF3.get(i12)), com.airbnb.lottie.utils.l.addPoints(pointF3, (PointF) listF2.get(0)), pointF3));
        }
        return new e7.i(pointF, zNextBoolean, arrayList);
    }
}
