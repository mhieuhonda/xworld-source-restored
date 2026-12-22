package androidx.compose.foundation.layout;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c0 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5235d;

    public c0(int i10, int i11, int i12, int i13) {
        this.f5232a = i10;
        this.f5233b = i11;
        this.f5234c = i12;
        this.f5235d = i13;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.f5232a == c0Var.f5232a && this.f5233b == c0Var.f5233b && this.f5234c == c0Var.f5234c && this.f5235d == c0Var.f5235d;
    }

    public final int getBottom() {
        return this.f5235d;
    }

    public final int getLeft() {
        return this.f5232a;
    }

    public final int getRight() {
        return this.f5234c;
    }

    public final int getTop() {
        return this.f5233b;
    }

    public int hashCode() {
        return (((((this.f5232a * 31) + this.f5233b) * 31) + this.f5234c) * 31) + this.f5235d;
    }

    @NotNull
    public String toString() {
        return "InsetsValues(left=" + this.f5232a + ", top=" + this.f5233b + ", right=" + this.f5234c + ", bottom=" + this.f5235d + ')';
    }
}
