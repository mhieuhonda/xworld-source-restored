package d7;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class c extends p {
    public c(List<com.airbnb.lottie.value.a> list) {
        super(b(list));
    }

    public static com.airbnb.lottie.value.a a(com.airbnb.lottie.value.a aVar) {
        e7.d dVar = (e7.d) aVar.startValue;
        e7.d dVar2 = (e7.d) aVar.endValue;
        if (dVar == null || dVar2 == null || dVar.getPositions().length == dVar2.getPositions().length) {
            return aVar;
        }
        float[] fArrC = c(dVar.getPositions(), dVar2.getPositions());
        return aVar.copyWith(dVar.copyWithPositions(fArrC), dVar2.copyWithPositions(fArrC));
    }

    public static List b(List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            list.set(i10, a((com.airbnb.lottie.value.a) list.get(i10)));
        }
        return list;
    }

    public static float[] c(float[] fArr, float[] fArr2) {
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
        Arrays.sort(fArr3);
        float f10 = Float.NaN;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            float f11 = fArr3[i11];
            if (f11 != f10) {
                fArr3[i10] = f11;
                i10++;
                f10 = fArr3[i11];
            }
        }
        return Arrays.copyOfRange(fArr3, 0, i10);
    }

    @Override // d7.p, d7.o
    public com.airbnb.lottie.animation.keyframe.a createAnimation() {
        return new com.airbnb.lottie.animation.keyframe.e(this.f24049a);
    }

    @Override // d7.p, d7.o
    public /* bridge */ /* synthetic */ List getKeyframes() {
        return super.getKeyframes();
    }

    @Override // d7.p, d7.o
    public /* bridge */ /* synthetic */ boolean isStatic() {
        return super.isStatic();
    }

    @Override // d7.p
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
