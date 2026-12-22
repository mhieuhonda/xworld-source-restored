package androidx.compose.material3;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class m0 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char f7597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7598c;

    public m0(@NotNull String str, char c10) {
        this.f7596a = str;
        this.f7597b = c10;
        this.f7598c = kotlin.text.z.replace$default(str, String.valueOf(c10), "", false, 4, (Object) null);
    }

    public static /* synthetic */ m0 copy$default(m0 m0Var, String str, char c10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = m0Var.f7596a;
        }
        if ((i10 & 2) != 0) {
            c10 = m0Var.f7597b;
        }
        return m0Var.copy(str, c10);
    }

    @NotNull
    public final String component1() {
        return this.f7596a;
    }

    public final char component2() {
        return this.f7597b;
    }

    @NotNull
    public final m0 copy(@NotNull String str, char c10) {
        return new m0(str, c10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return Intrinsics.areEqual(this.f7596a, m0Var.f7596a) && this.f7597b == m0Var.f7597b;
    }

    public final char getDelimiter() {
        return this.f7597b;
    }

    @NotNull
    public final String getPatternWithDelimiters() {
        return this.f7596a;
    }

    @NotNull
    public final String getPatternWithoutDelimiters() {
        return this.f7598c;
    }

    public int hashCode() {
        return (this.f7596a.hashCode() * 31) + this.f7597b;
    }

    @NotNull
    public String toString() {
        return "DateInputFormat(patternWithDelimiters=" + this.f7596a + ", delimiter=" + this.f7597b + ')';
    }
}
