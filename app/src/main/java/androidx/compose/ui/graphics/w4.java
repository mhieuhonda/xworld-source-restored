package androidx.compose.ui.graphics;

import android.graphics.RenderEffect;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class w4 extends n5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n5 f9092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9093c;

    public /* synthetic */ w4(n5 n5Var, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(n5Var, j10);
    }

    @Override // androidx.compose.ui.graphics.n5
    @NotNull
    public RenderEffect createRenderEffect() {
        return t5.INSTANCE.m2725createOffsetEffectUv8p0NA(this.f9092b, this.f9093c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w4)) {
            return false;
        }
        w4 w4Var = (w4) obj;
        return Intrinsics.areEqual(this.f9092b, w4Var.f9092b) && z3.f.m6844equalsimpl0(this.f9093c, w4Var.f9093c);
    }

    public int hashCode() {
        n5 n5Var = this.f9092b;
        return ((n5Var != null ? n5Var.hashCode() : 0) * 31) + z3.f.m6849hashCodeimpl(this.f9093c);
    }

    @NotNull
    public String toString() {
        return "OffsetEffect(renderEffect=" + this.f9092b + ", offset=" + ((Object) z3.f.m6855toStringimpl(this.f9093c)) + ')';
    }

    public w4(n5 n5Var, long j10) {
        super(null);
        this.f9092b = n5Var;
        this.f9093c = j10;
    }
}
