package androidx.compose.foundation.pager;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface e {
    int calculateMainAxisPageSize(@NotNull o4.e eVar, int i10, int i11);

    public static final class a implements e {
        public static final int $stable = 0;

        @NotNull
        public static final a INSTANCE = new a();

        @Override // androidx.compose.foundation.pager.e
        public int calculateMainAxisPageSize(@NotNull o4.e eVar, int i10, int i11) {
            return i10;
        }
    }
}
