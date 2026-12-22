package androidx.compose.ui.text;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class x {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f10761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f10762b;

    public /* synthetic */ x(int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return Intrinsics.areEqual(this.f10762b, xVar.f10762b) && Intrinsics.areEqual(this.f10761a, xVar.f10761a);
    }

    public final u getParagraphStyle() {
        return this.f10762b;
    }

    public final v getSpanStyle() {
        return this.f10761a;
    }

    public int hashCode() {
        v vVar = this.f10761a;
        int iHashCode = (vVar != null ? vVar.hashCode() : 0) * 31;
        u uVar = this.f10762b;
        return iHashCode + (uVar != null ? uVar.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlatformTextStyle(spanStyle=" + this.f10761a + ", paragraphSyle=" + this.f10762b + ')';
    }

    public x(v vVar, u uVar) {
        this.f10761a = vVar;
        this.f10762b = uVar;
    }

    public /* synthetic */ x(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10);
    }

    public x(boolean z10) {
        this((v) null, new u(z10));
    }

    public x(int i10) {
        this((v) null, new u(i10, (DefaultConstructorMarker) null));
    }
}
