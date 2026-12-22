package androidx.compose.ui.graphics;

import android.graphics.ColorFilter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class j1 extends c2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8794c;

    public /* synthetic */ j1(long j10, int i10, ColorFilter colorFilter, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, i10, colorFilter);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) obj;
        return b2.m2314equalsimpl0(this.f8793b, j1Var.f8793b) && i1.m2529equalsimpl0(this.f8794c, j1Var.f8794c);
    }

    /* JADX INFO: renamed from: getBlendMode-0nO6VwU, reason: not valid java name */
    public final int m2574getBlendMode0nO6VwU() {
        return this.f8794c;
    }

    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m2575getColor0d7_KjU() {
        return this.f8793b;
    }

    public int hashCode() {
        return (b2.m2320hashCodeimpl(this.f8793b) * 31) + i1.m2530hashCodeimpl(this.f8794c);
    }

    @NotNull
    public String toString() {
        return "BlendModeColorFilter(color=" + ((Object) b2.m2321toStringimpl(this.f8793b)) + ", blendMode=" + ((Object) i1.m2531toStringimpl(this.f8794c)) + ')';
    }

    public /* synthetic */ j1(long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, i10);
    }

    public j1(long j10, int i10, ColorFilter colorFilter) {
        super(colorFilter);
        this.f8793b = j10;
        this.f8794c = i10;
    }

    public j1(long j10, int i10) {
        this(j10, i10, m0.m2651actualTintColorFilterxETnrds(j10, i10), null);
    }
}
