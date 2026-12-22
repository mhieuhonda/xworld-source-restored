package androidx.compose.ui.input.pointer;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c implements u {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9164a;

    public c(int i10) {
        this.f9164a = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(c.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.AndroidPointerIconType");
        return this.f9164a == ((c) obj).f9164a;
    }

    public final int getType() {
        return this.f9164a;
    }

    public int hashCode() {
        return this.f9164a;
    }

    @NotNull
    public String toString() {
        return "AndroidPointerIcon(type=" + this.f9164a + ')';
    }
}
