package androidx.compose.foundation.lazy.layout;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface q {

    @NotNull
    public static final a Empty = a.f5633a;

    public static final class a implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f5633a = new a();

        @Override // androidx.compose.foundation.lazy.layout.q
        public int getIndex(@NotNull Object obj) {
            return -1;
        }

        @Override // androidx.compose.foundation.lazy.layout.q
        public Void getKey(int i10) {
            return null;
        }
    }

    int getIndex(@NotNull Object obj);

    Object getKey(int i10);
}
