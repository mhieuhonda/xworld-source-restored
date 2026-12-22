package p4;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements p4.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f37449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f37450b;

    @NotNull
    public static final a Companion = new a(null);
    public static final int $stable = 8;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final float a(float f10, float[] fArr, float[] fArr2) {
            float f11;
            float f12;
            float f13;
            float fConstrainedMap;
            float fAbs = Math.abs(f10);
            float fSignum = Math.signum(f10);
            int iBinarySearch = Arrays.binarySearch(fArr, fAbs);
            if (iBinarySearch >= 0) {
                fConstrainedMap = fArr2[iBinarySearch];
            } else {
                int i10 = -(iBinarySearch + 1);
                int i11 = i10 - 1;
                float f14 = 0.0f;
                if (i11 >= fArr.length - 1) {
                    float f15 = fArr[fArr.length - 1];
                    float f16 = fArr2[fArr.length - 1];
                    if (f15 == 0.0f) {
                        return 0.0f;
                    }
                    return f10 * (f16 / f15);
                }
                if (i11 == -1) {
                    f11 = fArr[0];
                    f13 = fArr2[0];
                    f12 = 0.0f;
                } else {
                    f14 = fArr[i11];
                    f11 = fArr[i10];
                    f12 = fArr2[i11];
                    f13 = fArr2[i10];
                }
                fConstrainedMap = d.INSTANCE.constrainedMap(f12, f13, f14, f11, fAbs);
            }
            return fSignum * fConstrainedMap;
        }

        public a() {
        }
    }

    public c(@NotNull float[] fArr, @NotNull float[] fArr2) {
        if (fArr.length != fArr2.length || fArr.length == 0) {
            throw new IllegalArgumentException("Array lengths must match and be nonzero");
        }
        this.f37449a = fArr;
        this.f37450b = fArr2;
    }

    @Override // p4.a
    public float convertDpToSp(float f10) {
        return Companion.a(f10, this.f37450b, this.f37449a);
    }

    @Override // p4.a
    public float convertSpToDp(float f10) {
        return Companion.a(f10, this.f37449a, this.f37450b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Arrays.equals(this.f37449a, cVar.f37449a) && Arrays.equals(this.f37450b, cVar.f37450b);
    }

    @NotNull
    public final float[] getMFromSpValues() {
        return this.f37449a;
    }

    @NotNull
    public final float[] getMToDpValues() {
        return this.f37450b;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f37449a) * 31) + Arrays.hashCode(this.f37450b);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FontScaleConverter{fromSpValues=");
        String string = Arrays.toString(this.f37449a);
        Intrinsics.checkNotNullExpressionValue(string, "toString(this)");
        sb2.append(string);
        sb2.append(", toDpValues=");
        String string2 = Arrays.toString(this.f37450b);
        Intrinsics.checkNotNullExpressionValue(string2, "toString(this)");
        sb2.append(string2);
        sb2.append(kotlinx.serialization.json.internal.b.END_OBJ);
        return sb2.toString();
    }

    public static /* synthetic */ void getMFromSpValues$annotations() {
    }

    public static /* synthetic */ void getMToDpValues$annotations() {
    }
}
