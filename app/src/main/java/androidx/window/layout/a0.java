package androidx.window.layout;

import java.util.List;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f15685a;

    public a0(@NotNull List<? extends m> displayFeatures) {
        Intrinsics.checkNotNullParameter(displayFeatures, "displayFeatures");
        this.f15685a = displayFeatures;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(a0.class, obj.getClass())) {
            return false;
        }
        return Intrinsics.areEqual(this.f15685a, ((a0) obj).f15685a);
    }

    @NotNull
    public final List<m> getDisplayFeatures() {
        return this.f15685a;
    }

    public int hashCode() {
        return this.f15685a.hashCode();
    }

    @NotNull
    public String toString() {
        return p0.joinToString$default(this.f15685a, ", ", "WindowLayoutInfo{ DisplayFeatures[", "] }", 0, null, null, 56, null);
    }
}
