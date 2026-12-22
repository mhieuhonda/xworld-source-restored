package androidx.compose.ui.text.input;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class p0 implements g1 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f10566a;

    public p0() {
        this((char) 0, 1, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p0) && this.f10566a == ((p0) obj).f10566a;
    }

    @Override // androidx.compose.ui.text.input.g1
    @NotNull
    public e1 filter(@NotNull androidx.compose.ui.text.c cVar) {
        return new e1(new androidx.compose.ui.text.c(kotlin.text.z.repeat(String.valueOf(this.f10566a), cVar.getText().length()), null, null, 6, null), n0.Companion.getIdentity());
    }

    public final char getMask() {
        return this.f10566a;
    }

    public int hashCode() {
        return this.f10566a;
    }

    public p0(char c10) {
        this.f10566a = c10;
    }

    public /* synthetic */ p0(char c10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? (char) 8226 : c10);
    }
}
