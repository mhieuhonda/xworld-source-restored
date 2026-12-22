package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements Iterator, KMappedMarker {

    @Deprecated
    public static final int EXHAUSTED = 2;

    @Deprecated
    public static final int HAS_NEXT = 1;

    @Deprecated
    public static final int UNKNOWN = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f32544f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f32545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32549e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public h(@NotNull CharSequence string) {
        Intrinsics.checkNotNullParameter(string, "string");
        this.f32545a = string;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i10;
        int i11;
        int i12 = this.f32546b;
        if (i12 != 0) {
            return i12 == 1;
        }
        if (this.f32549e < 0) {
            this.f32546b = 2;
            return false;
        }
        int length = this.f32545a.length();
        int length2 = this.f32545a.length();
        for (int i13 = this.f32547c; i13 < length2; i13++) {
            char cCharAt = this.f32545a.charAt(i13);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i10 = (cCharAt == '\r' && (i11 = i13 + 1) < this.f32545a.length() && this.f32545a.charAt(i11) == '\n') ? 2 : 1;
                length = i13;
                this.f32546b = 1;
                this.f32549e = i10;
                this.f32548d = length;
                return true;
            }
        }
        i10 = -1;
        this.f32546b = 1;
        this.f32549e = i10;
        this.f32548d = length;
        return true;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    @NotNull
    public String next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f32546b = 0;
        int i10 = this.f32548d;
        int i11 = this.f32547c;
        this.f32547c = this.f32549e + i10;
        return this.f32545a.subSequence(i11, i10).toString();
    }
}
