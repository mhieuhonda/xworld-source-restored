package androidx.compose.foundation.text2.input;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface q {

    @NotNull
    public static final a Companion = a.f6640a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f6640a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final q f6641b;

        static {
            int i10 = 0;
            f6641b = new b(i10, i10, 3, null);
        }

        @NotNull
        public final q getDefault() {
            return f6641b;
        }
    }

    public static final class b implements q {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f6643b;

        /* JADX WARN: Illegal instructions before constructor call */
        public b() {
            int i10 = 0;
            this(i10, i10, 3, null);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return this.f6642a == bVar.f6642a && this.f6643b == bVar.f6643b;
        }

        public final int getMaxHeightInLines() {
            return this.f6643b;
        }

        public final int getMinHeightInLines() {
            return this.f6642a;
        }

        public int hashCode() {
            return (this.f6642a * 31) + this.f6643b;
        }

        @NotNull
        public String toString() {
            return "MultiLine(minHeightInLines=" + this.f6642a + ", maxHeightInLines=" + this.f6643b + ')';
        }

        public b(int i10, int i11) {
            this.f6642a = i10;
            this.f6643b = i11;
            if (1 > i10 || i10 > i11) {
                throw new IllegalArgumentException(("Expected 1 ≤ minHeightInLines ≤ maxHeightInLines, were " + i10 + ", " + i11).toString());
            }
        }

        public /* synthetic */ b(int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this((i12 & 1) != 0 ? 1 : i10, (i12 & 2) != 0 ? Integer.MAX_VALUE : i11);
        }
    }

    public static final class c implements q {
        public static final int $stable = 0;

        @NotNull
        public static final c INSTANCE = new c();
    }
}
