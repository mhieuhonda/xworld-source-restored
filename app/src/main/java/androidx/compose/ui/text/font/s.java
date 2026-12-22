package androidx.compose.ui.text.font;

import androidx.compose.ui.text.font.a0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class s {
    @NotNull
    /* JADX INFO: renamed from: Font-F3nL8kk, reason: not valid java name */
    public static final l m3410FontF3nL8kk(int i10, @NotNull b0 b0Var, int i11, int i12, @NotNull a0.e eVar) {
        return new o0(i10, b0Var, i11, eVar, i12, null);
    }

    /* JADX INFO: renamed from: Font-F3nL8kk$default, reason: not valid java name */
    public static /* synthetic */ l m3411FontF3nL8kk$default(int i10, b0 b0Var, int i11, int i12, a0.e eVar, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            b0Var = b0.Companion.getNormal();
        }
        if ((i13 & 4) != 0) {
            i11 = x.Companion.m3444getNormal_LCdwA();
        }
        if ((i13 & 8) != 0) {
            i12 = v.Companion.m3429getBlockingPKNRLFQ();
        }
        if ((i13 & 16) != 0) {
            eVar = a0.INSTANCE.m3394Settings6EWAqTQ(b0Var, i11, new a0.a[0]);
        }
        return m3410FontF3nL8kk(i10, b0Var, i11, i12, eVar);
    }

    /* JADX INFO: renamed from: Font-RetOiIg, reason: not valid java name */
    public static final /* synthetic */ l m3412FontRetOiIg(int i10, b0 b0Var, int i11) {
        return new o0(i10, b0Var, i11, null, v.Companion.m3429getBlockingPKNRLFQ(), 8, null);
    }

    /* JADX INFO: renamed from: Font-RetOiIg$default, reason: not valid java name */
    public static /* synthetic */ l m3413FontRetOiIg$default(int i10, b0 b0Var, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            b0Var = b0.Companion.getNormal();
        }
        if ((i12 & 4) != 0) {
            i11 = x.Companion.m3444getNormal_LCdwA();
        }
        return m3412FontRetOiIg(i10, b0Var, i11);
    }

    @NotNull
    /* JADX INFO: renamed from: Font-YpTlLL0, reason: not valid java name */
    public static final l m3414FontYpTlLL0(int i10, @NotNull b0 b0Var, int i11, int i12) {
        return new o0(i10, b0Var, i11, new a0.e(new a0.a[0]), i12, null);
    }

    /* JADX INFO: renamed from: Font-YpTlLL0$default, reason: not valid java name */
    public static /* synthetic */ l m3415FontYpTlLL0$default(int i10, b0 b0Var, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            b0Var = b0.Companion.getNormal();
        }
        if ((i13 & 4) != 0) {
            i11 = x.Companion.m3444getNormal_LCdwA();
        }
        if ((i13 & 8) != 0) {
            i12 = v.Companion.m3429getBlockingPKNRLFQ();
        }
        return m3414FontYpTlLL0(i10, b0Var, i11, i12);
    }

    @NotNull
    public static final m toFontFamily(@NotNull l lVar) {
        return o.FontFamily(lVar);
    }
}
