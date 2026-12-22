package androidx.compose.ui.text;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class l {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f10618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10620c;

    public l(@NotNull n nVar, int i10, int i11) {
        this.f10618a = nVar;
        this.f10619b = i10;
        this.f10620c = i11;
    }

    public static /* synthetic */ l copy$default(l lVar, n nVar, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            nVar = lVar.f10618a;
        }
        if ((i12 & 2) != 0) {
            i10 = lVar.f10619b;
        }
        if ((i12 & 4) != 0) {
            i11 = lVar.f10620c;
        }
        return lVar.copy(nVar, i10, i11);
    }

    @NotNull
    public final n component1() {
        return this.f10618a;
    }

    public final int component2() {
        return this.f10619b;
    }

    public final int component3() {
        return this.f10620c;
    }

    @NotNull
    public final l copy(@NotNull n nVar, int i10, int i11) {
        return new l(nVar, i10, i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.areEqual(this.f10618a, lVar.f10618a) && this.f10619b == lVar.f10619b && this.f10620c == lVar.f10620c;
    }

    public final int getEndIndex() {
        return this.f10620c;
    }

    @NotNull
    public final n getIntrinsics() {
        return this.f10618a;
    }

    public final int getStartIndex() {
        return this.f10619b;
    }

    public int hashCode() {
        return (((this.f10618a.hashCode() * 31) + this.f10619b) * 31) + this.f10620c;
    }

    @NotNull
    public String toString() {
        return "ParagraphIntrinsicInfo(intrinsics=" + this.f10618a + ", startIndex=" + this.f10619b + ", endIndex=" + this.f10620c + ')';
    }
}
