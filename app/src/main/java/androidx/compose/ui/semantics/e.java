package androidx.compose.ui.semantics;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function0 f10165b;

    public e(@NotNull String str, @NotNull Function0<Boolean> function0) {
        this.f10164a = str;
        this.f10165b = function0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.areEqual(this.f10164a, eVar.f10164a) && Intrinsics.areEqual(this.f10165b, eVar.f10165b);
    }

    @NotNull
    public final Function0<Boolean> getAction() {
        return this.f10165b;
    }

    @NotNull
    public final String getLabel() {
        return this.f10164a;
    }

    public int hashCode() {
        return (this.f10164a.hashCode() * 31) + this.f10165b.hashCode();
    }

    @NotNull
    public String toString() {
        return "CustomAccessibilityAction(label=" + this.f10164a + ", action=" + this.f10165b + ')';
    }
}
