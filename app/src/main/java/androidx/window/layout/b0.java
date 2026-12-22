package androidx.window.layout;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.window.core.b f15686a;

    public b0(@NotNull androidx.window.core.b _bounds) {
        Intrinsics.checkNotNullParameter(_bounds, "_bounds");
        this.f15686a = _bounds;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(b0.class, obj.getClass())) {
            return false;
        }
        return Intrinsics.areEqual(this.f15686a, ((b0) obj).f15686a);
    }

    @NotNull
    public final Rect getBounds() {
        return this.f15686a.toRect();
    }

    public int hashCode() {
        return this.f15686a.hashCode();
    }

    @NotNull
    public String toString() {
        return "WindowMetrics { bounds: " + getBounds() + " }";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b0(@NotNull Rect bounds) {
        this(new androidx.window.core.b(bounds));
        Intrinsics.checkNotNullParameter(bounds, "bounds");
    }
}
