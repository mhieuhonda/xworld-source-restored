package org.komputing.kbip44;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f36389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36391c;

    public a(boolean z10, int i10) {
        this.f36389a = z10;
        this.f36390b = i10;
        this.f36391c = z10 ? i10 | Integer.MIN_VALUE : i10;
    }

    public static /* synthetic */ a copy$default(a aVar, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = aVar.f36389a;
        }
        if ((i11 & 2) != 0) {
            i10 = aVar.f36390b;
        }
        return aVar.copy(z10, i10);
    }

    public final boolean component1() {
        return this.f36389a;
    }

    public final int component2() {
        return this.f36390b;
    }

    @NotNull
    public final a copy(boolean z10, int i10) {
        return new a(z10, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f36389a == aVar.f36389a && this.f36390b == aVar.f36390b;
    }

    public final boolean getHardened() {
        return this.f36389a;
    }

    public final int getNumber() {
        return this.f36390b;
    }

    public final int getNumberWithHardeningFlag() {
        return this.f36391c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z10 = this.f36389a;
        ?? r02 = z10;
        if (z10) {
            r02 = 1;
        }
        return (r02 * 31) + this.f36390b;
    }

    @NotNull
    public String toString() {
        return "BIP44Element(hardened=" + this.f36389a + ", number=" + this.f36390b + ')';
    }
}
