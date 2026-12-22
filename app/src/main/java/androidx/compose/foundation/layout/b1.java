package androidx.compose.foundation.layout;

import androidx.compose.runtime.j3;
import androidx.compose.runtime.s1;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b1 implements d1 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s1 f5228b;

    public b1(@NotNull c0 c0Var, @NotNull String str) {
        this.f5227a = str;
        this.f5228b = j3.mutableStateOf$default(c0Var, null, 2, null);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b1) {
            return Intrinsics.areEqual(getValue$foundation_layout_release(), ((b1) obj).getValue$foundation_layout_release());
        }
        return false;
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getBottom(@NotNull o4.e eVar) {
        return getValue$foundation_layout_release().getBottom();
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getLeft(@NotNull o4.e eVar, @NotNull LayoutDirection layoutDirection) {
        return getValue$foundation_layout_release().getLeft();
    }

    @NotNull
    public final String getName() {
        return this.f5227a;
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getRight(@NotNull o4.e eVar, @NotNull LayoutDirection layoutDirection) {
        return getValue$foundation_layout_release().getRight();
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getTop(@NotNull o4.e eVar) {
        return getValue$foundation_layout_release().getTop();
    }

    @NotNull
    public final c0 getValue$foundation_layout_release() {
        return (c0) this.f5228b.getValue();
    }

    public int hashCode() {
        return this.f5227a.hashCode();
    }

    public final void setValue$foundation_layout_release(@NotNull c0 c0Var) {
        this.f5228b.setValue(c0Var);
    }

    @NotNull
    public String toString() {
        return this.f5227a + "(left=" + getValue$foundation_layout_release().getLeft() + ", top=" + getValue$foundation_layout_release().getTop() + ", right=" + getValue$foundation_layout_release().getRight() + ", bottom=" + getValue$foundation_layout_release().getBottom() + ')';
    }
}
