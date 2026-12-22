package g7;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static JsonReader.a f25153a = JsonReader.a.of("k");

    public static List a(JsonReader jsonReader, com.airbnb.lottie.h hVar, float f10, n0 n0Var, boolean z10) throws IOException {
        JsonReader jsonReader2;
        com.airbnb.lottie.h hVar2;
        float f11;
        n0 n0Var2;
        boolean z11;
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonReader.Token.STRING) {
            hVar.addWarning("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if (jsonReader.selectName(f25153a) != 0) {
                jsonReader.skipValue();
            } else if (jsonReader.peek() == JsonReader.Token.BEGIN_ARRAY) {
                jsonReader.beginArray();
                if (jsonReader.peek() == JsonReader.Token.NUMBER) {
                    JsonReader jsonReader3 = jsonReader;
                    com.airbnb.lottie.h hVar3 = hVar;
                    float f12 = f10;
                    n0 n0Var3 = n0Var;
                    boolean z12 = z10;
                    com.airbnb.lottie.value.a aVarC = t.c(jsonReader3, hVar3, f12, n0Var3, false, z12);
                    jsonReader2 = jsonReader3;
                    hVar2 = hVar3;
                    f11 = f12;
                    n0Var2 = n0Var3;
                    z11 = z12;
                    arrayList.add(aVarC);
                } else {
                    jsonReader2 = jsonReader;
                    hVar2 = hVar;
                    f11 = f10;
                    n0Var2 = n0Var;
                    z11 = z10;
                    while (jsonReader2.hasNext()) {
                        arrayList.add(t.c(jsonReader2, hVar2, f11, n0Var2, true, z11));
                    }
                }
                jsonReader2.endArray();
                jsonReader = jsonReader2;
                hVar = hVar2;
                f10 = f11;
                n0Var = n0Var2;
                z10 = z11;
            } else {
                JsonReader jsonReader4 = jsonReader;
                arrayList.add(t.c(jsonReader4, hVar, f10, n0Var, false, z10));
                jsonReader = jsonReader4;
            }
        }
        jsonReader.endObject();
        setEndFrames(arrayList);
        return arrayList;
    }

    public static <T> void setEndFrames(List<? extends com.airbnb.lottie.value.a> list) {
        int i10;
        Object obj;
        int size = list.size();
        int i11 = 0;
        while (true) {
            i10 = size - 1;
            if (i11 >= i10) {
                break;
            }
            com.airbnb.lottie.value.a aVar = list.get(i11);
            i11++;
            com.airbnb.lottie.value.a aVar2 = list.get(i11);
            aVar.endFrame = Float.valueOf(aVar2.startFrame);
            if (aVar.endValue == null && (obj = aVar2.startValue) != null) {
                aVar.endValue = obj;
                if (aVar instanceof com.airbnb.lottie.animation.keyframe.i) {
                    ((com.airbnb.lottie.animation.keyframe.i) aVar).createPath();
                }
            }
        }
        com.airbnb.lottie.value.a aVar3 = list.get(i10);
        if ((aVar3.startValue == null || aVar3.endValue == null) && list.size() > 1) {
            list.remove(aVar3);
        }
    }
}
