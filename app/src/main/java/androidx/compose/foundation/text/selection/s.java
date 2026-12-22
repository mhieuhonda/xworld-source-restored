package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class s {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handle f6379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SelectionHandleAnchor f6381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f6382d;

    public /* synthetic */ s(Handle handle, long j10, SelectionHandleAnchor selectionHandleAnchor, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(handle, j10, selectionHandleAnchor, z10);
    }

    /* JADX INFO: renamed from: copy-ubNVwUQ$default, reason: not valid java name */
    public static /* synthetic */ s m1000copyubNVwUQ$default(s sVar, Handle handle, long j10, SelectionHandleAnchor selectionHandleAnchor, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            handle = sVar.f6379a;
        }
        if ((i10 & 2) != 0) {
            j10 = sVar.f6380b;
        }
        if ((i10 & 4) != 0) {
            selectionHandleAnchor = sVar.f6381c;
        }
        if ((i10 & 8) != 0) {
            z10 = sVar.f6382d;
        }
        return sVar.m1002copyubNVwUQ(handle, j10, selectionHandleAnchor, z10);
    }

    @NotNull
    public final Handle component1() {
        return this.f6379a;
    }

    /* JADX INFO: renamed from: component2-F1C5BW0, reason: not valid java name */
    public final long m1001component2F1C5BW0() {
        return this.f6380b;
    }

    @NotNull
    public final SelectionHandleAnchor component3() {
        return this.f6381c;
    }

    public final boolean component4() {
        return this.f6382d;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-ubNVwUQ, reason: not valid java name */
    public final s m1002copyubNVwUQ(@NotNull Handle handle, long j10, @NotNull SelectionHandleAnchor selectionHandleAnchor, boolean z10) {
        return new s(handle, j10, selectionHandleAnchor, z10, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f6379a == sVar.f6379a && z3.f.m6844equalsimpl0(this.f6380b, sVar.f6380b) && this.f6381c == sVar.f6381c && this.f6382d == sVar.f6382d;
    }

    @NotNull
    public final SelectionHandleAnchor getAnchor() {
        return this.f6381c;
    }

    @NotNull
    public final Handle getHandle() {
        return this.f6379a;
    }

    /* JADX INFO: renamed from: getPosition-F1C5BW0, reason: not valid java name */
    public final long m1003getPositionF1C5BW0() {
        return this.f6380b;
    }

    public final boolean getVisible() {
        return this.f6382d;
    }

    public int hashCode() {
        return (((((this.f6379a.hashCode() * 31) + z3.f.m6849hashCodeimpl(this.f6380b)) * 31) + this.f6381c.hashCode()) * 31) + androidx.compose.animation.f.a(this.f6382d);
    }

    @NotNull
    public String toString() {
        return "SelectionHandleInfo(handle=" + this.f6379a + ", position=" + ((Object) z3.f.m6855toStringimpl(this.f6380b)) + ", anchor=" + this.f6381c + ", visible=" + this.f6382d + ')';
    }

    public s(Handle handle, long j10, SelectionHandleAnchor selectionHandleAnchor, boolean z10) {
        this.f6379a = handle;
        this.f6380b = j10;
        this.f6381c = selectionHandleAnchor;
        this.f6382d = z10;
    }
}
