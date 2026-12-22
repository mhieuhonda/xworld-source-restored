package androidx.compose.foundation.lazy.layout;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final int $stable = androidx.compose.runtime.collection.b.$stable;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.collection.b f5618a = new androidx.compose.runtime.collection.b(new a[16], 0);

    public static final class a {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f5620b;

        public a(int i10, int i11) {
            this.f5619a = i10;
            this.f5620b = i11;
            if (i10 < 0) {
                throw new IllegalArgumentException("negative start index");
            }
            if (i11 < i10) {
                throw new IllegalArgumentException("end index greater than start");
            }
        }

        public static /* synthetic */ a copy$default(a aVar, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = aVar.f5619a;
            }
            if ((i12 & 2) != 0) {
                i11 = aVar.f5620b;
            }
            return aVar.copy(i10, i11);
        }

        public final int component1() {
            return this.f5619a;
        }

        public final int component2() {
            return this.f5620b;
        }

        @NotNull
        public final a copy(int i10, int i11) {
            return new a(i10, i11);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f5619a == aVar.f5619a && this.f5620b == aVar.f5620b;
        }

        public final int getEnd() {
            return this.f5620b;
        }

        public final int getStart() {
            return this.f5619a;
        }

        public int hashCode() {
            return (this.f5619a * 31) + this.f5620b;
        }

        @NotNull
        public String toString() {
            return "Interval(start=" + this.f5619a + ", end=" + this.f5620b + ')';
        }
    }

    @NotNull
    public final a addInterval(int i10, int i11) {
        a aVar = new a(i10, i11);
        this.f5618a.add(aVar);
        return aVar;
    }

    public final int getEnd() {
        int end = ((a) this.f5618a.first()).getEnd();
        androidx.compose.runtime.collection.b bVar = this.f5618a;
        int size = bVar.getSize();
        if (size > 0) {
            Object[] content = bVar.getContent();
            int i10 = 0;
            do {
                a aVar = (a) content[i10];
                if (aVar.getEnd() > end) {
                    end = aVar.getEnd();
                }
                i10++;
            } while (i10 < size);
        }
        return end;
    }

    public final int getStart() {
        int start = ((a) this.f5618a.first()).getStart();
        androidx.compose.runtime.collection.b bVar = this.f5618a;
        int size = bVar.getSize();
        if (size > 0) {
            Object[] content = bVar.getContent();
            int i10 = 0;
            do {
                a aVar = (a) content[i10];
                if (aVar.getStart() < start) {
                    start = aVar.getStart();
                }
                i10++;
            } while (i10 < size);
        }
        if (start >= 0) {
            return start;
        }
        throw new IllegalArgumentException("negative minIndex");
    }

    public final boolean hasIntervals() {
        return this.f5618a.isNotEmpty();
    }

    public final void removeInterval(@NotNull a aVar) {
        this.f5618a.remove(aVar);
    }
}
