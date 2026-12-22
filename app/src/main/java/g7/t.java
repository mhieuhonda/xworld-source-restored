package g7;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public abstract class t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static androidx.collection.m0 f25150b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Interpolator f25149a = new LinearInterpolator();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static JsonReader.a f25151c = JsonReader.a.of("t", "s", "e", "o", "i", "h", "to", "ti");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static JsonReader.a f25152d = JsonReader.a.of("x", "y");

    public static WeakReference a(int i10) {
        WeakReference weakReference;
        synchronized (t.class) {
            weakReference = (WeakReference) g().get(i10);
        }
        return weakReference;
    }

    public static Interpolator b(PointF pointF, PointF pointF2) {
        Interpolator interpolatorCreate;
        pointF.x = com.airbnb.lottie.utils.l.clamp(pointF.x, -1.0f, 1.0f);
        pointF.y = com.airbnb.lottie.utils.l.clamp(pointF.y, -100.0f, 100.0f);
        pointF2.x = com.airbnb.lottie.utils.l.clamp(pointF2.x, -1.0f, 1.0f);
        float fClamp = com.airbnb.lottie.utils.l.clamp(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fClamp;
        int iHashFor = com.airbnb.lottie.utils.o.hashFor(pointF.x, pointF.y, pointF2.x, fClamp);
        WeakReference weakReferenceA = com.airbnb.lottie.d.getDisablePathInterpolatorCache() ? null : a(iHashFor);
        Interpolator interpolator = weakReferenceA != null ? (Interpolator) weakReferenceA.get() : null;
        if (weakReferenceA != null && interpolator != null) {
            return interpolator;
        }
        try {
            interpolatorCreate = d5.a.create(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e10) {
            interpolatorCreate = "The Path cannot loop back on itself.".equals(e10.getMessage()) ? d5.a.create(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
        }
        if (!com.airbnb.lottie.d.getDisablePathInterpolatorCache()) {
            try {
                h(iHashFor, new WeakReference(interpolatorCreate));
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        return interpolatorCreate;
    }

    public static com.airbnb.lottie.value.a c(JsonReader jsonReader, com.airbnb.lottie.h hVar, float f10, n0 n0Var, boolean z10, boolean z11) {
        return (z10 && z11) ? e(hVar, jsonReader, f10, n0Var) : z10 ? d(hVar, jsonReader, f10, n0Var) : f(jsonReader, f10, n0Var);
    }

    public static com.airbnb.lottie.value.a d(com.airbnb.lottie.h hVar, JsonReader jsonReader, float f10, n0 n0Var) throws IOException {
        Interpolator interpolatorB;
        Object obj;
        jsonReader.beginObject();
        PointF pointFE = null;
        Object obj2 = null;
        Object obj3 = null;
        PointF pointFE2 = null;
        PointF pointFE3 = null;
        float fNextDouble = 0.0f;
        boolean z10 = false;
        PointF pointFE4 = null;
        while (jsonReader.hasNext()) {
            switch (jsonReader.selectName(f25151c)) {
                case 0:
                    fNextDouble = (float) jsonReader.nextDouble();
                    break;
                case 1:
                    obj3 = n0Var.parse(jsonReader, f10);
                    break;
                case 2:
                    obj2 = n0Var.parse(jsonReader, f10);
                    break;
                case 3:
                    pointFE = s.e(jsonReader, 1.0f);
                    break;
                case 4:
                    pointFE4 = s.e(jsonReader, 1.0f);
                    break;
                case 5:
                    z10 = jsonReader.nextInt() == 1;
                    break;
                case 6:
                    pointFE2 = s.e(jsonReader, f10);
                    break;
                case 7:
                    pointFE3 = s.e(jsonReader, f10);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (z10) {
            interpolatorB = f25149a;
            obj = obj3;
        } else {
            interpolatorB = (pointFE == null || pointFE4 == null) ? f25149a : b(pointFE, pointFE4);
            obj = obj2;
        }
        com.airbnb.lottie.value.a aVar = new com.airbnb.lottie.value.a(hVar, obj3, obj, interpolatorB, fNextDouble, null);
        aVar.pathCp1 = pointFE2;
        aVar.pathCp2 = pointFE3;
        return aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.airbnb.lottie.value.a e(com.airbnb.lottie.h r21, com.airbnb.lottie.parser.moshi.JsonReader r22, float r23, g7.n0 r24) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g7.t.e(com.airbnb.lottie.h, com.airbnb.lottie.parser.moshi.JsonReader, float, g7.n0):com.airbnb.lottie.value.a");
    }

    public static com.airbnb.lottie.value.a f(JsonReader jsonReader, float f10, n0 n0Var) {
        return new com.airbnb.lottie.value.a(n0Var.parse(jsonReader, f10));
    }

    public static androidx.collection.m0 g() {
        if (f25150b == null) {
            f25150b = new androidx.collection.m0();
        }
        return f25150b;
    }

    public static void h(int i10, WeakReference weakReference) {
        synchronized (t.class) {
            f25150b.put(i10, weakReference);
        }
    }
}
