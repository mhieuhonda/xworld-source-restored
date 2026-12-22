package androidx.compose.ui.text.font;

import android.content.Context;
import androidx.compose.ui.text.font.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements g0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l.b f10443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f10444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f10445c = new Object();

    public g(@NotNull l.b bVar, @NotNull Context context) {
        this.f10443a = bVar;
        this.f10444b = context;
    }

    @Override // androidx.compose.ui.text.font.g0
    public Object awaitLoad(@NotNull l lVar, @NotNull kotlin.coroutines.e<Object> eVar) {
        if (!(lVar instanceof a)) {
            return this.f10443a.load(lVar);
        }
        ((a) lVar).getTypefaceLoader();
        throw null;
    }

    @Override // androidx.compose.ui.text.font.g0
    @NotNull
    public Object getCacheKey() {
        return this.f10445c;
    }

    @NotNull
    public final l.b getLoader$ui_text_release() {
        return this.f10443a;
    }

    @Override // androidx.compose.ui.text.font.g0
    public Object loadBlocking(@NotNull l lVar) {
        if (!(lVar instanceof a)) {
            return this.f10443a.load(lVar);
        }
        ((a) lVar).getTypefaceLoader();
        throw null;
    }
}
