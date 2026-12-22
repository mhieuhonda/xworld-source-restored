package androidx.compose.foundation.lazy.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface c {

    public static final class a {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5608a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f5609b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Object f5610c;

        public a(int i10, int i11, Object obj) {
            this.f5608a = i10;
            this.f5609b = i11;
            this.f5610c = obj;
            if (i10 < 0) {
                throw new IllegalArgumentException(("startIndex should be >= 0, but was " + i10).toString());
            }
            if (i11 > 0) {
                return;
            }
            throw new IllegalArgumentException(("size should be >0, but was " + i11).toString());
        }

        public final int getSize() {
            return this.f5609b;
        }

        public final int getStartIndex() {
            return this.f5608a;
        }

        public final Object getValue() {
            return this.f5610c;
        }
    }

    void forEach(int i10, int i11, @NotNull Function1<? super a, Unit> function1);

    @NotNull
    a get(int i10);

    int getSize();
}
