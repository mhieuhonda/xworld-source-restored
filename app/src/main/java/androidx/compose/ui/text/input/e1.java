package androidx.compose.ui.text.input;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class e1 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.c f10550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n0 f10551b;

    public e1(@NotNull androidx.compose.ui.text.c cVar, @NotNull n0 n0Var) {
        this.f10550a = cVar;
        this.f10551b = n0Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e1)) {
            return false;
        }
        e1 e1Var = (e1) obj;
        return Intrinsics.areEqual(this.f10550a, e1Var.f10550a) && Intrinsics.areEqual(this.f10551b, e1Var.f10551b);
    }

    @NotNull
    public final n0 getOffsetMapping() {
        return this.f10551b;
    }

    @NotNull
    public final androidx.compose.ui.text.c getText() {
        return this.f10550a;
    }

    public int hashCode() {
        return (this.f10550a.hashCode() * 31) + this.f10551b.hashCode();
    }

    @NotNull
    public String toString() {
        return "TransformedText(text=" + ((Object) this.f10550a) + ", offsetMapping=" + this.f10551b + ')';
    }
}
