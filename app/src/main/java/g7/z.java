package g7;

import com.airbnb.lottie.parser.moshi.JsonReader;

/* JADX INFO: loaded from: classes3.dex */
public abstract class z {
    public static com.airbnb.lottie.animation.keyframe.i a(JsonReader jsonReader, com.airbnb.lottie.h hVar) {
        return new com.airbnb.lottie.animation.keyframe.i(hVar, t.c(jsonReader, hVar, com.airbnb.lottie.utils.o.dpScale(), a0.INSTANCE, jsonReader.peek() == JsonReader.Token.BEGIN_OBJECT, false));
    }
}
