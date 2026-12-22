package g7;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    public static List a(JsonReader jsonReader, float f10, com.airbnb.lottie.h hVar, n0 n0Var) {
        return u.a(jsonReader, hVar, f10, n0Var, false);
    }

    public static List b(JsonReader jsonReader, com.airbnb.lottie.h hVar, n0 n0Var) {
        return u.a(jsonReader, hVar, 1.0f, n0Var, false);
    }

    public static d7.a c(JsonReader jsonReader, com.airbnb.lottie.h hVar) {
        return new d7.a(b(jsonReader, hVar, g.INSTANCE));
    }

    public static d7.j d(JsonReader jsonReader, com.airbnb.lottie.h hVar) {
        return new d7.j(a(jsonReader, com.airbnb.lottie.utils.o.dpScale(), hVar, i.INSTANCE));
    }

    public static d7.c e(JsonReader jsonReader, com.airbnb.lottie.h hVar, int i10) {
        return new d7.c(b(jsonReader, hVar, new o(i10)));
    }

    public static d7.d f(JsonReader jsonReader, com.airbnb.lottie.h hVar) {
        return new d7.d(b(jsonReader, hVar, r.INSTANCE));
    }

    public static d7.f g(JsonReader jsonReader, com.airbnb.lottie.h hVar) {
        return new d7.f(u.a(jsonReader, hVar, com.airbnb.lottie.utils.o.dpScale(), b0.INSTANCE, true));
    }

    public static d7.g h(JsonReader jsonReader, com.airbnb.lottie.h hVar) {
        return new d7.g((List<com.airbnb.lottie.value.a>) b(jsonReader, hVar, g0.INSTANCE));
    }

    public static d7.h i(JsonReader jsonReader, com.airbnb.lottie.h hVar) {
        return new d7.h(a(jsonReader, com.airbnb.lottie.utils.o.dpScale(), hVar, h0.INSTANCE));
    }

    public static d7.b parseFloat(JsonReader jsonReader, com.airbnb.lottie.h hVar) throws IOException {
        return parseFloat(jsonReader, hVar, true);
    }

    public static d7.b parseFloat(JsonReader jsonReader, com.airbnb.lottie.h hVar, boolean z10) throws IOException {
        return new d7.b(a(jsonReader, z10 ? com.airbnb.lottie.utils.o.dpScale() : 1.0f, hVar, l.INSTANCE));
    }
}
