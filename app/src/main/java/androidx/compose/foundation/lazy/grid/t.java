package androidx.compose.foundation.lazy.grid;

import androidx.compose.ui.layout.h1;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class t {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f5527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.layout.s f5528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5529c;

    public t(@NotNull l lVar, @NotNull androidx.compose.foundation.lazy.layout.s sVar, int i10) {
        this.f5527a = lVar;
        this.f5528b = sVar;
        this.f5529c = i10;
    }

    /* JADX INFO: renamed from: getAndMeasure-3p2s80s$default, reason: not valid java name */
    public static /* synthetic */ s m710getAndMeasure3p2s80s$default(t tVar, int i10, int i11, long j10, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAndMeasure-3p2s80s");
        }
        if ((i12 & 2) != 0) {
            i11 = tVar.f5529c;
        }
        return tVar.m711getAndMeasure3p2s80s(i10, i11, j10);
    }

    @NotNull
    public abstract s createItem(int i10, @NotNull Object obj, Object obj2, int i11, int i12, @NotNull List<? extends h1> list);

    @NotNull
    /* JADX INFO: renamed from: getAndMeasure-3p2s80s, reason: not valid java name */
    public final s m711getAndMeasure3p2s80s(int i10, int i11, long j10) {
        int iM5583getMinHeightimpl;
        Object key = this.f5527a.getKey(i10);
        Object contentType = this.f5527a.getContentType(i10);
        List<h1> listMo743measure0kLqBqw = this.f5528b.mo743measure0kLqBqw(i10, j10);
        if (o4.b.m5580getHasFixedWidthimpl(j10)) {
            iM5583getMinHeightimpl = o4.b.m5584getMinWidthimpl(j10);
        } else {
            if (!o4.b.m5579getHasFixedHeightimpl(j10)) {
                throw new IllegalArgumentException("does not have fixed height");
            }
            iM5583getMinHeightimpl = o4.b.m5583getMinHeightimpl(j10);
        }
        return createItem(i10, key, contentType, iM5583getMinHeightimpl, i11, listMo743measure0kLqBqw);
    }

    @NotNull
    public final androidx.compose.foundation.lazy.layout.q getKeyIndexMap() {
        return this.f5527a.getKeyIndexMap();
    }
}
