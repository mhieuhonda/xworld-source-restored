package androidx.compose.ui.graphics;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class u4 {

    @NotNull
    public static final a Companion = new a(null);
    public static final int Perspective0 = 3;
    public static final int Perspective1 = 7;
    public static final int Perspective2 = 15;
    public static final int ScaleX = 0;
    public static final int ScaleY = 5;
    public static final int ScaleZ = 10;
    public static final int SkewX = 4;
    public static final int SkewY = 1;
    public static final int TranslateX = 12;
    public static final int TranslateY = 13;
    public static final int TranslateZ = 14;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f8865a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public /* synthetic */ u4(float[] fArr) {
        this.f8865a = fArr;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ u4 m2732boximpl(float[] fArr) {
        return new u4(fArr);
    }

    @NotNull
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static float[] m2733constructorimpl(@NotNull float[] fArr) {
        return fArr;
    }

    /* JADX INFO: renamed from: constructor-impl$default, reason: not valid java name */
    public static /* synthetic */ float[] m2734constructorimpl$default(float[] fArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 1) != 0) {
            fArr = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        }
        return m2733constructorimpl(fArr);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2735equalsimpl(float[] fArr, Object obj) {
        return (obj instanceof u4) && Intrinsics.areEqual(fArr, ((u4) obj).m2755unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2736equalsimpl0(float[] fArr, float[] fArr2) {
        return Intrinsics.areEqual(fArr, fArr2);
    }

    /* JADX INFO: renamed from: get-impl, reason: not valid java name */
    public static final float m2737getimpl(float[] fArr, int i10, int i11) {
        return fArr[(i10 * 4) + i11];
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2738hashCodeimpl(float[] fArr) {
        return Arrays.hashCode(fArr);
    }

    /* JADX INFO: renamed from: invert-impl, reason: not valid java name */
    public static final void m2739invertimpl(float[] fArr) {
        float f10 = fArr[0];
        float f11 = fArr[1];
        float f12 = fArr[2];
        float f13 = fArr[3];
        float f14 = fArr[4];
        float f15 = fArr[5];
        float f16 = fArr[6];
        float f17 = fArr[7];
        float f18 = fArr[8];
        float f19 = fArr[9];
        float f20 = fArr[10];
        float f21 = fArr[11];
        float f22 = fArr[12];
        float f23 = fArr[13];
        float f24 = fArr[14];
        float f25 = fArr[15];
        float f26 = (f10 * f15) - (f11 * f14);
        float f27 = (f10 * f16) - (f12 * f14);
        float f28 = (f10 * f17) - (f13 * f14);
        float f29 = (f11 * f16) - (f12 * f15);
        float f30 = (f11 * f17) - (f13 * f15);
        float f31 = (f12 * f17) - (f13 * f16);
        float f32 = (f18 * f23) - (f19 * f22);
        float f33 = (f18 * f24) - (f20 * f22);
        float f34 = (f18 * f25) - (f21 * f22);
        float f35 = (f19 * f24) - (f20 * f23);
        float f36 = (f19 * f25) - (f21 * f23);
        float f37 = (f20 * f25) - (f21 * f24);
        float f38 = (((((f26 * f37) - (f27 * f36)) + (f28 * f35)) + (f29 * f34)) - (f30 * f33)) + (f31 * f32);
        if (f38 == 0.0f) {
            return;
        }
        float f39 = 1.0f / f38;
        fArr[0] = (((f15 * f37) - (f16 * f36)) + (f17 * f35)) * f39;
        fArr[1] = ((((-f11) * f37) + (f12 * f36)) - (f13 * f35)) * f39;
        fArr[2] = (((f23 * f31) - (f24 * f30)) + (f25 * f29)) * f39;
        fArr[3] = ((((-f19) * f31) + (f20 * f30)) - (f21 * f29)) * f39;
        float f40 = -f14;
        fArr[4] = (((f40 * f37) + (f16 * f34)) - (f17 * f33)) * f39;
        fArr[5] = (((f37 * f10) - (f12 * f34)) + (f13 * f33)) * f39;
        float f41 = -f22;
        fArr[6] = (((f41 * f31) + (f24 * f28)) - (f25 * f27)) * f39;
        fArr[7] = (((f31 * f18) - (f20 * f28)) + (f21 * f27)) * f39;
        fArr[8] = (((f14 * f36) - (f15 * f34)) + (f17 * f32)) * f39;
        fArr[9] = ((((-f10) * f36) + (f34 * f11)) - (f13 * f32)) * f39;
        fArr[10] = (((f22 * f30) - (f23 * f28)) + (f25 * f26)) * f39;
        fArr[11] = ((((-f18) * f30) + (f28 * f19)) - (f21 * f26)) * f39;
        fArr[12] = (((f40 * f35) + (f15 * f33)) - (f16 * f32)) * f39;
        fArr[13] = (((f10 * f35) - (f11 * f33)) + (f12 * f32)) * f39;
        fArr[14] = (((f41 * f29) + (f23 * f27)) - (f24 * f26)) * f39;
        fArr[15] = (((f18 * f29) - (f19 * f27)) + (f20 * f26)) * f39;
    }

    /* JADX INFO: renamed from: map-MK-Hz9U, reason: not valid java name */
    public static final long m2740mapMKHz9U(float[] fArr, long j10) {
        float fM6847getXimpl = z3.f.m6847getXimpl(j10);
        float fM6848getYimpl = z3.f.m6848getYimpl(j10);
        float f10 = 1 / (((fArr[3] * fM6847getXimpl) + (fArr[7] * fM6848getYimpl)) + fArr[15]);
        if (Float.isInfinite(f10) || Float.isNaN(f10)) {
            f10 = 0.0f;
        }
        return z3.g.Offset(((fArr[0] * fM6847getXimpl) + (fArr[4] * fM6848getYimpl) + fArr[12]) * f10, f10 * ((fArr[1] * fM6847getXimpl) + (fArr[5] * fM6848getYimpl) + fArr[13]));
    }

    @NotNull
    /* JADX INFO: renamed from: map-impl, reason: not valid java name */
    public static final z3.h m2741mapimpl(float[] fArr, @NotNull z3.h hVar) {
        long jM2740mapMKHz9U = m2740mapMKHz9U(fArr, z3.g.Offset(hVar.getLeft(), hVar.getTop()));
        long jM2740mapMKHz9U2 = m2740mapMKHz9U(fArr, z3.g.Offset(hVar.getLeft(), hVar.getBottom()));
        long jM2740mapMKHz9U3 = m2740mapMKHz9U(fArr, z3.g.Offset(hVar.getRight(), hVar.getTop()));
        long jM2740mapMKHz9U4 = m2740mapMKHz9U(fArr, z3.g.Offset(hVar.getRight(), hVar.getBottom()));
        return new z3.h(Math.min(Math.min(z3.f.m6847getXimpl(jM2740mapMKHz9U), z3.f.m6847getXimpl(jM2740mapMKHz9U2)), Math.min(z3.f.m6847getXimpl(jM2740mapMKHz9U3), z3.f.m6847getXimpl(jM2740mapMKHz9U4))), Math.min(Math.min(z3.f.m6848getYimpl(jM2740mapMKHz9U), z3.f.m6848getYimpl(jM2740mapMKHz9U2)), Math.min(z3.f.m6848getYimpl(jM2740mapMKHz9U3), z3.f.m6848getYimpl(jM2740mapMKHz9U4))), Math.max(Math.max(z3.f.m6847getXimpl(jM2740mapMKHz9U), z3.f.m6847getXimpl(jM2740mapMKHz9U2)), Math.max(z3.f.m6847getXimpl(jM2740mapMKHz9U3), z3.f.m6847getXimpl(jM2740mapMKHz9U4))), Math.max(Math.max(z3.f.m6848getYimpl(jM2740mapMKHz9U), z3.f.m6848getYimpl(jM2740mapMKHz9U2)), Math.max(z3.f.m6848getYimpl(jM2740mapMKHz9U3), z3.f.m6848getYimpl(jM2740mapMKHz9U4))));
    }

    /* JADX INFO: renamed from: reset-impl, reason: not valid java name */
    public static final void m2743resetimpl(float[] fArr) {
        int i10 = 0;
        while (i10 < 4) {
            int i11 = 0;
            while (i11 < 4) {
                fArr[(i11 * 4) + i10] = i10 == i11 ? 1.0f : 0.0f;
                i11++;
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: rotateX-impl, reason: not valid java name */
    public static final void m2744rotateXimpl(float[] fArr, float f10) {
        double d10 = (((double) f10) * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(d10);
        float fSin = (float) Math.sin(d10);
        float f11 = fArr[1];
        float f12 = fArr[2];
        float f13 = fArr[5];
        float f14 = fArr[6];
        float f15 = fArr[9];
        float f16 = fArr[10];
        float f17 = fArr[13];
        float f18 = fArr[14];
        fArr[1] = (f11 * fCos) - (f12 * fSin);
        fArr[2] = (f11 * fSin) + (f12 * fCos);
        fArr[5] = (f13 * fCos) - (f14 * fSin);
        fArr[6] = (f13 * fSin) + (f14 * fCos);
        fArr[9] = (f15 * fCos) - (f16 * fSin);
        fArr[10] = (f15 * fSin) + (f16 * fCos);
        fArr[13] = (f17 * fCos) - (f18 * fSin);
        fArr[14] = (f17 * fSin) + (f18 * fCos);
    }

    /* JADX INFO: renamed from: rotateY-impl, reason: not valid java name */
    public static final void m2745rotateYimpl(float[] fArr, float f10) {
        double d10 = (((double) f10) * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(d10);
        float fSin = (float) Math.sin(d10);
        float f11 = fArr[0];
        float f12 = fArr[2];
        float f13 = fArr[4];
        float f14 = fArr[6];
        float f15 = fArr[8];
        float f16 = fArr[10];
        float f17 = fArr[12];
        float f18 = fArr[14];
        fArr[0] = (f11 * fCos) + (f12 * fSin);
        fArr[2] = ((-f11) * fSin) + (f12 * fCos);
        fArr[4] = (f13 * fCos) + (f14 * fSin);
        fArr[6] = ((-f13) * fSin) + (f14 * fCos);
        fArr[8] = (f15 * fCos) + (f16 * fSin);
        fArr[10] = ((-f15) * fSin) + (f16 * fCos);
        fArr[12] = (f17 * fCos) + (f18 * fSin);
        fArr[14] = ((-f17) * fSin) + (f18 * fCos);
    }

    /* JADX INFO: renamed from: rotateZ-impl, reason: not valid java name */
    public static final void m2746rotateZimpl(float[] fArr, float f10) {
        double d10 = (((double) f10) * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(d10);
        float fSin = (float) Math.sin(d10);
        float f11 = fArr[0];
        float f12 = fArr[4];
        float f13 = (fCos * f11) + (fSin * f12);
        float f14 = -fSin;
        float f15 = fArr[1];
        float f16 = fArr[5];
        float f17 = (fCos * f15) + (fSin * f16);
        float f18 = fArr[2];
        float f19 = fArr[6];
        float f20 = (fCos * f18) + (fSin * f19);
        float f21 = fArr[3];
        float f22 = fArr[7];
        fArr[0] = f13;
        fArr[1] = f17;
        fArr[2] = f20;
        fArr[3] = (fCos * f21) + (fSin * f22);
        fArr[4] = (f11 * f14) + (f12 * fCos);
        fArr[5] = (f15 * f14) + (f16 * fCos);
        fArr[6] = (f18 * f14) + (f19 * fCos);
        fArr[7] = (f14 * f21) + (fCos * f22);
    }

    /* JADX INFO: renamed from: scale-impl, reason: not valid java name */
    public static final void m2747scaleimpl(float[] fArr, float f10, float f11, float f12) {
        fArr[0] = fArr[0] * f10;
        fArr[1] = fArr[1] * f10;
        fArr[2] = fArr[2] * f10;
        fArr[3] = fArr[3] * f10;
        fArr[4] = fArr[4] * f11;
        fArr[5] = fArr[5] * f11;
        fArr[6] = fArr[6] * f11;
        fArr[7] = fArr[7] * f11;
        fArr[8] = fArr[8] * f12;
        fArr[9] = fArr[9] * f12;
        fArr[10] = fArr[10] * f12;
        fArr[11] = fArr[11] * f12;
    }

    /* JADX INFO: renamed from: scale-impl$default, reason: not valid java name */
    public static /* synthetic */ void m2748scaleimpl$default(float[] fArr, float f10, float f11, float f12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 1.0f;
        }
        if ((i10 & 2) != 0) {
            f11 = 1.0f;
        }
        if ((i10 & 4) != 0) {
            f12 = 1.0f;
        }
        m2747scaleimpl(fArr, f10, f11, f12);
    }

    /* JADX INFO: renamed from: set-impl, reason: not valid java name */
    public static final void m2749setimpl(float[] fArr, int i10, int i11, float f10) {
        fArr[(i10 * 4) + i11] = f10;
    }

    /* JADX INFO: renamed from: setFrom-58bKbWc, reason: not valid java name */
    public static final void m2750setFrom58bKbWc(float[] fArr, @NotNull float[] fArr2) {
        for (int i10 = 0; i10 < 16; i10++) {
            fArr[i10] = fArr2[i10];
        }
    }

    /* JADX INFO: renamed from: timesAssign-58bKbWc, reason: not valid java name */
    public static final void m2751timesAssign58bKbWc(float[] fArr, @NotNull float[] fArr2) {
        float fA = v4.a(fArr, 0, fArr2, 0);
        float fA2 = v4.a(fArr, 0, fArr2, 1);
        float fA3 = v4.a(fArr, 0, fArr2, 2);
        float fA4 = v4.a(fArr, 0, fArr2, 3);
        float fA5 = v4.a(fArr, 1, fArr2, 0);
        float fA6 = v4.a(fArr, 1, fArr2, 1);
        float fA7 = v4.a(fArr, 1, fArr2, 2);
        float fA8 = v4.a(fArr, 1, fArr2, 3);
        float fA9 = v4.a(fArr, 2, fArr2, 0);
        float fA10 = v4.a(fArr, 2, fArr2, 1);
        float fA11 = v4.a(fArr, 2, fArr2, 2);
        float fA12 = v4.a(fArr, 2, fArr2, 3);
        float fA13 = v4.a(fArr, 3, fArr2, 0);
        float fA14 = v4.a(fArr, 3, fArr2, 1);
        float fA15 = v4.a(fArr, 3, fArr2, 2);
        float fA16 = v4.a(fArr, 3, fArr2, 3);
        fArr[0] = fA;
        fArr[1] = fA2;
        fArr[2] = fA3;
        fArr[3] = fA4;
        fArr[4] = fA5;
        fArr[5] = fA6;
        fArr[6] = fA7;
        fArr[7] = fA8;
        fArr[8] = fA9;
        fArr[9] = fA10;
        fArr[10] = fA11;
        fArr[11] = fA12;
        fArr[12] = fA13;
        fArr[13] = fA14;
        fArr[14] = fA15;
        fArr[15] = fA16;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2752toStringimpl(float[] fArr) {
        return kotlin.text.s.trimIndent("\n            |" + fArr[0] + org.apache.http.message.r.SP + fArr[1] + org.apache.http.message.r.SP + fArr[2] + org.apache.http.message.r.SP + fArr[3] + "|\n            |" + fArr[4] + org.apache.http.message.r.SP + fArr[5] + org.apache.http.message.r.SP + fArr[6] + org.apache.http.message.r.SP + fArr[7] + "|\n            |" + fArr[8] + org.apache.http.message.r.SP + fArr[9] + org.apache.http.message.r.SP + fArr[10] + org.apache.http.message.r.SP + fArr[11] + "|\n            |" + fArr[12] + org.apache.http.message.r.SP + fArr[13] + org.apache.http.message.r.SP + fArr[14] + org.apache.http.message.r.SP + fArr[15] + "|\n        ");
    }

    /* JADX INFO: renamed from: translate-impl, reason: not valid java name */
    public static final void m2753translateimpl(float[] fArr, float f10, float f11, float f12) {
        float f13 = (fArr[0] * f10) + (fArr[4] * f11) + (fArr[8] * f12) + fArr[12];
        float f14 = (fArr[1] * f10) + (fArr[5] * f11) + (fArr[9] * f12) + fArr[13];
        float f15 = (fArr[2] * f10) + (fArr[6] * f11) + (fArr[10] * f12) + fArr[14];
        float f16 = (fArr[3] * f10) + (fArr[7] * f11) + (fArr[11] * f12) + fArr[15];
        fArr[12] = f13;
        fArr[13] = f14;
        fArr[14] = f15;
        fArr[15] = f16;
    }

    /* JADX INFO: renamed from: translate-impl$default, reason: not valid java name */
    public static /* synthetic */ void m2754translateimpl$default(float[] fArr, float f10, float f11, float f12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 0.0f;
        }
        if ((i10 & 2) != 0) {
            f11 = 0.0f;
        }
        if ((i10 & 4) != 0) {
            f12 = 0.0f;
        }
        m2753translateimpl(fArr, f10, f11, f12);
    }

    public boolean equals(Object obj) {
        return m2735equalsimpl(this.f8865a, obj);
    }

    @NotNull
    public final float[] getValues() {
        return this.f8865a;
    }

    public int hashCode() {
        return m2738hashCodeimpl(this.f8865a);
    }

    @NotNull
    public String toString() {
        return m2752toStringimpl(this.f8865a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ float[] m2755unboximpl() {
        return this.f8865a;
    }

    /* JADX INFO: renamed from: map-impl, reason: not valid java name */
    public static final void m2742mapimpl(float[] fArr, @NotNull z3.d dVar) {
        long jM2740mapMKHz9U = m2740mapMKHz9U(fArr, z3.g.Offset(dVar.getLeft(), dVar.getTop()));
        long jM2740mapMKHz9U2 = m2740mapMKHz9U(fArr, z3.g.Offset(dVar.getLeft(), dVar.getBottom()));
        long jM2740mapMKHz9U3 = m2740mapMKHz9U(fArr, z3.g.Offset(dVar.getRight(), dVar.getTop()));
        long jM2740mapMKHz9U4 = m2740mapMKHz9U(fArr, z3.g.Offset(dVar.getRight(), dVar.getBottom()));
        dVar.setLeft(Math.min(Math.min(z3.f.m6847getXimpl(jM2740mapMKHz9U), z3.f.m6847getXimpl(jM2740mapMKHz9U2)), Math.min(z3.f.m6847getXimpl(jM2740mapMKHz9U3), z3.f.m6847getXimpl(jM2740mapMKHz9U4))));
        dVar.setTop(Math.min(Math.min(z3.f.m6848getYimpl(jM2740mapMKHz9U), z3.f.m6848getYimpl(jM2740mapMKHz9U2)), Math.min(z3.f.m6848getYimpl(jM2740mapMKHz9U3), z3.f.m6848getYimpl(jM2740mapMKHz9U4))));
        dVar.setRight(Math.max(Math.max(z3.f.m6847getXimpl(jM2740mapMKHz9U), z3.f.m6847getXimpl(jM2740mapMKHz9U2)), Math.max(z3.f.m6847getXimpl(jM2740mapMKHz9U3), z3.f.m6847getXimpl(jM2740mapMKHz9U4))));
        dVar.setBottom(Math.max(Math.max(z3.f.m6848getYimpl(jM2740mapMKHz9U), z3.f.m6848getYimpl(jM2740mapMKHz9U2)), Math.max(z3.f.m6848getYimpl(jM2740mapMKHz9U3), z3.f.m6848getYimpl(jM2740mapMKHz9U4))));
    }
}
