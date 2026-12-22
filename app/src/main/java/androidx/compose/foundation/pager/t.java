package androidx.compose.foundation.pager;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface t {

    @NotNull
    public static final a Companion = a.f5964a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f5964a = new a();

        @NotNull
        public final t atMost(int i10) {
            if (i10 >= 0) {
                return new u(i10);
            }
            throw new IllegalArgumentException(("pages should be greater than or equal to 0. You have used " + i10 + he.e.EXTENSION_SEPARATOR).toString());
        }
    }

    int calculateTargetPage(int i10, int i11, float f10, int i12, int i13);
}
