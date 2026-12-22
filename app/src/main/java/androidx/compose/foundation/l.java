package androidx.compose.foundation;

import androidx.compose.ui.graphics.q1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class l {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q1 f5043b;

    public /* synthetic */ l(float f10, q1 q1Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, q1Var);
    }

    /* JADX INFO: renamed from: copy-D5KLDUw$default, reason: not valid java name */
    public static /* synthetic */ l m484copyD5KLDUw$default(l lVar, float f10, q1 q1Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = lVar.f5042a;
        }
        if ((i10 & 2) != 0) {
            q1Var = lVar.f5043b;
        }
        return lVar.m485copyD5KLDUw(f10, q1Var);
    }

    @NotNull
    /* JADX INFO: renamed from: copy-D5KLDUw, reason: not valid java name */
    public final l m485copyD5KLDUw(float f10, @NotNull q1 q1Var) {
        return new l(f10, q1Var, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return o4.i.m5607equalsimpl0(this.f5042a, lVar.f5042a) && Intrinsics.areEqual(this.f5043b, lVar.f5043b);
    }

    @NotNull
    public final q1 getBrush() {
        return this.f5043b;
    }

    /* JADX INFO: renamed from: getWidth-D9Ej5fM, reason: not valid java name */
    public final float m486getWidthD9Ej5fM() {
        return this.f5042a;
    }

    public int hashCode() {
        return (o4.i.m5608hashCodeimpl(this.f5042a) * 31) + this.f5043b.hashCode();
    }

    @NotNull
    public String toString() {
        return "BorderStroke(width=" + ((Object) o4.i.m5613toStringimpl(this.f5042a)) + ", brush=" + this.f5043b + ')';
    }

    public l(float f10, q1 q1Var) {
        this.f5042a = f10;
        this.f5043b = q1Var;
    }
}
