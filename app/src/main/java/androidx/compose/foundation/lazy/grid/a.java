package androidx.compose.foundation.lazy.grid;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface a {

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.grid.a$a, reason: collision with other inner class name */
    public static final class C0062a implements a {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5462a;

        public C0062a(int i10) {
            this.f5462a = i10;
            if (i10 > 0) {
                return;
            }
            throw new IllegalArgumentException(("Provided count " + i10 + " should be larger than zero").toString());
        }

        @Override // androidx.compose.foundation.lazy.grid.a
        @NotNull
        public List<Integer> calculateCrossAxisCellSizes(@NotNull o4.e eVar, int i10, int i11) {
            return LazyGridDslKt.a(i10, this.f5462a, i11);
        }

        public boolean equals(Object obj) {
            return (obj instanceof C0062a) && this.f5462a == ((C0062a) obj).f5462a;
        }

        public int hashCode() {
            return -this.f5462a;
        }
    }

    @NotNull
    List<Integer> calculateCrossAxisCellSizes(@NotNull o4.e eVar, int i10, int i11);
}
