package androidx.compose.ui.text.font;

import androidx.compose.ui.text.font.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements g0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l.b f10446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10447b = new Object();

    public h(@NotNull l.b bVar) {
        this.f10446a = bVar;
    }

    @Override // androidx.compose.ui.text.font.g0
    public Object awaitLoad(@NotNull l lVar, @NotNull kotlin.coroutines.e<Object> eVar) {
        return this.f10446a.load(lVar);
    }

    @Override // androidx.compose.ui.text.font.g0
    @NotNull
    public Object getCacheKey() {
        return this.f10447b;
    }

    @NotNull
    public final l.b getLoader$ui_text_release() {
        return this.f10446a;
    }

    @Override // androidx.compose.ui.text.font.g0
    @NotNull
    public Object loadBlocking(@NotNull l lVar) {
        return this.f10446a.load(lVar);
    }
}
