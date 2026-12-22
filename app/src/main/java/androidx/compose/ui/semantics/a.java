package androidx.compose.ui.semantics;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.f f10154b;

    public a(String str, kotlin.f fVar) {
        this.f10153a = str;
        this.f10154b = fVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f10153a, aVar.f10153a) && Intrinsics.areEqual(this.f10154b, aVar.f10154b);
    }

    public final kotlin.f getAction() {
        return this.f10154b;
    }

    public final String getLabel() {
        return this.f10153a;
    }

    public int hashCode() {
        String str = this.f10153a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        kotlin.f fVar = this.f10154b;
        return iHashCode + (fVar != null ? fVar.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AccessibilityAction(label=" + this.f10153a + ", action=" + this.f10154b + ')';
    }
}
