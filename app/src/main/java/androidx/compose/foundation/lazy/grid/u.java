package androidx.compose.foundation.lazy.grid;

import java.util.List;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class u {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s[] f5531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y f5532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f5533d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5534e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5535f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5536g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f5537h;

    public u(int i10, @NotNull s[] sVarArr, @NotNull y yVar, @NotNull List<b> list, boolean z10, int i11) {
        this.f5530a = i10;
        this.f5531b = sVarArr;
        this.f5532c = yVar;
        this.f5533d = list;
        this.f5534e = z10;
        this.f5535f = i11;
        int iMax = 0;
        for (s sVar : sVarArr) {
            iMax = Math.max(iMax, sVar.getMainAxisSize());
        }
        this.f5536g = iMax;
        this.f5537h = kotlin.ranges.f.coerceAtLeast(iMax + this.f5535f, 0);
    }

    public final int getIndex() {
        return this.f5530a;
    }

    @NotNull
    public final s[] getItems() {
        return this.f5531b;
    }

    public final int getMainAxisSize() {
        return this.f5536g;
    }

    public final int getMainAxisSizeWithSpacings() {
        return this.f5537h;
    }

    public final boolean isEmpty() {
        return this.f5531b.length == 0;
    }

    @NotNull
    public final s[] position(int i10, int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        s[] sVarArr = this.f5531b;
        int length = sVarArr.length;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        while (i17 < length) {
            s sVar = sVarArr[i17];
            int i20 = i18 + 1;
            int iM702getCurrentLineSpanimpl = b.m702getCurrentLineSpanimpl(((b) this.f5533d.get(i18)).m705unboximpl());
            int i21 = this.f5532c.getPositions()[i19];
            boolean z10 = this.f5534e;
            int i22 = z10 ? this.f5530a : i19;
            if (z10) {
                i13 = i19;
                i16 = i10;
                i14 = i11;
                i15 = i12;
            } else {
                i13 = this.f5530a;
                i14 = i11;
                i15 = i12;
                i16 = i10;
            }
            sVar.position(i16, i21, i14, i15, i22, i13);
            Unit unit = Unit.INSTANCE;
            i19 += iM702getCurrentLineSpanimpl;
            i17++;
            i18 = i20;
        }
        return this.f5531b;
    }
}
