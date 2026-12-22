package androidx.compose.foundation;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.ui.graphics.b2;
import androidx.compose.ui.graphics.d2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class k0 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.foundation.layout.i0 f5041b;

    public /* synthetic */ k0(long j10, androidx.compose.foundation.layout.i0 i0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, i0Var);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(k0.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.foundation.OverscrollConfiguration");
        k0 k0Var = (k0) obj;
        return b2.m2314equalsimpl0(this.f5040a, k0Var.f5040a) && Intrinsics.areEqual(this.f5041b, k0Var.f5041b);
    }

    @NotNull
    public final androidx.compose.foundation.layout.i0 getDrawPadding() {
        return this.f5041b;
    }

    /* JADX INFO: renamed from: getGlowColor-0d7_KjU, reason: not valid java name */
    public final long m483getGlowColor0d7_KjU() {
        return this.f5040a;
    }

    public int hashCode() {
        return (b2.m2320hashCodeimpl(this.f5040a) * 31) + this.f5041b.hashCode();
    }

    @NotNull
    public String toString() {
        return "OverscrollConfiguration(glowColor=" + ((Object) b2.m2321toStringimpl(this.f5040a)) + ", drawPadding=" + this.f5041b + ')';
    }

    public k0(long j10, androidx.compose.foundation.layout.i0 i0Var) {
        this.f5040a = j10;
        this.f5041b = i0Var;
    }

    public /* synthetic */ k0(long j10, androidx.compose.foundation.layout.i0 i0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? d2.Color(4284900966L) : j10, (i10 & 2) != 0 ? PaddingKt.m534PaddingValuesYgX7TsA$default(0.0f, 0.0f, 3, null) : i0Var, null);
    }
}
