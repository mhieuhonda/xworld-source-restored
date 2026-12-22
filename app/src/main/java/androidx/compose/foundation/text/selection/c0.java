package androidx.compose.foundation.text.selection;

import androidx.compose.ui.graphics.b2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c0 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6349b;

    public /* synthetic */ c0(long j10, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return b2.m2314equalsimpl0(this.f6348a, c0Var.f6348a) && b2.m2314equalsimpl0(this.f6349b, c0Var.f6349b);
    }

    /* JADX INFO: renamed from: getBackgroundColor-0d7_KjU, reason: not valid java name */
    public final long m993getBackgroundColor0d7_KjU() {
        return this.f6349b;
    }

    /* JADX INFO: renamed from: getHandleColor-0d7_KjU, reason: not valid java name */
    public final long m994getHandleColor0d7_KjU() {
        return this.f6348a;
    }

    public int hashCode() {
        return (b2.m2320hashCodeimpl(this.f6348a) * 31) + b2.m2320hashCodeimpl(this.f6349b);
    }

    @NotNull
    public String toString() {
        return "SelectionColors(selectionHandleColor=" + ((Object) b2.m2321toStringimpl(this.f6348a)) + ", selectionBackgroundColor=" + ((Object) b2.m2321toStringimpl(this.f6349b)) + ')';
    }

    public c0(long j10, long j11) {
        this.f6348a = j10;
        this.f6349b = j11;
    }
}
