package androidx.compose.ui.graphics;

import android.graphics.ColorFilter;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class f2 extends c2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f8733b;

    public /* synthetic */ f2(float[] fArr, ColorFilter colorFilter, DefaultConstructorMarker defaultConstructorMarker) {
        this(fArr, colorFilter);
    }

    /* JADX INFO: renamed from: copyColorMatrix-gBh15pI$default, reason: not valid java name */
    public static /* synthetic */ float[] m2471copyColorMatrixgBh15pI$default(f2 f2Var, float[] fArr, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            fArr = e2.m2440constructorimpl$default(null, 1, null);
        }
        return f2Var.m2472copyColorMatrixgBh15pI(fArr);
    }

    public final float[] a() {
        float[] fArr = this.f8733b;
        if (fArr != null) {
            return fArr;
        }
        float[] fArrActualColorMatrixFromFilter = m0.actualColorMatrixFromFilter(getNativeColorFilter$ui_graphics_release());
        this.f8733b = fArrActualColorMatrixFromFilter;
        return fArrActualColorMatrixFromFilter;
    }

    @NotNull
    /* JADX INFO: renamed from: copyColorMatrix-gBh15pI, reason: not valid java name */
    public final float[] m2472copyColorMatrixgBh15pI(@NotNull float[] fArr) {
        kotlin.collections.p.copyInto$default(a(), fArr, 0, 0, 0, 14, (Object) null);
        return fArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f2) && Arrays.equals(a(), ((f2) obj).a());
    }

    public int hashCode() {
        float[] fArr = this.f8733b;
        if (fArr != null) {
            return e2.m2446hashCodeimpl(fArr);
        }
        return 0;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ColorMatrixColorFilter(colorMatrix=");
        float[] fArr = this.f8733b;
        sb2.append((Object) (fArr == null ? kotlinx.serialization.json.internal.b.NULL : e2.m2456toStringimpl(fArr)));
        sb2.append(')');
        return sb2.toString();
    }

    public /* synthetic */ f2(float[] fArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(fArr);
    }

    public f2(float[] fArr, ColorFilter colorFilter) {
        super(colorFilter);
        this.f8733b = fArr;
    }

    public f2(float[] fArr) {
        this(fArr, m0.m2649actualColorMatrixColorFilterjHGOpc(fArr), null);
    }
}
