package androidx.compose.foundation.layout;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class t implements androidx.compose.ui.input.nestedscroll.b {

    @NotNull
    public static final t INSTANCE = new t();

    @Override // androidx.compose.ui.input.nestedscroll.b
    /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
    public /* bridge */ /* synthetic */ Object mo439onPostFlingRZ2iAVY(long j10, long j11, @NotNull kotlin.coroutines.e eVar) {
        return androidx.compose.ui.input.nestedscroll.a.a(this, j10, j11, eVar);
    }

    @Override // androidx.compose.ui.input.nestedscroll.b
    /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
    public /* bridge */ /* synthetic */ long mo440onPostScrollDzOQY0M(long j10, long j11, int i10) {
        return androidx.compose.ui.input.nestedscroll.a.b(this, j10, j11, i10);
    }

    @Override // androidx.compose.ui.input.nestedscroll.b
    /* JADX INFO: renamed from: onPreFling-QWom1Mo */
    public /* bridge */ /* synthetic */ Object mo441onPreFlingQWom1Mo(long j10, @NotNull kotlin.coroutines.e eVar) {
        return androidx.compose.ui.input.nestedscroll.a.c(this, j10, eVar);
    }

    @Override // androidx.compose.ui.input.nestedscroll.b
    /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
    public /* bridge */ /* synthetic */ long mo442onPreScrollOzD1aCk(long j10, int i10) {
        return androidx.compose.ui.input.nestedscroll.a.d(this, j10, i10);
    }
}
