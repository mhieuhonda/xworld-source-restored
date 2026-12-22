package cd;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f16583e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long[] f16584f = new long[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ad.f f16585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function2 f16586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f16587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f16588d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public e0(@NotNull ad.f descriptor, @NotNull Function2<? super ad.f, ? super Integer, Boolean> readIfAbsent) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(readIfAbsent, "readIfAbsent");
        this.f16585a = descriptor;
        this.f16586b = readIfAbsent;
        int elementsCount = descriptor.getElementsCount();
        if (elementsCount <= 64) {
            this.f16587c = elementsCount != 64 ? (-1) << elementsCount : 0L;
            this.f16588d = f16584f;
        } else {
            this.f16587c = 0L;
            this.f16588d = c(elementsCount);
        }
    }

    public final void a(int i10) {
        int i11 = (i10 >>> 6) - 1;
        long[] jArr = this.f16588d;
        jArr[i11] = jArr[i11] | (1 << (i10 & 63));
    }

    public final int b() {
        int length = this.f16588d.length;
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 1;
            int i12 = i11 * 64;
            long j10 = this.f16588d[i10];
            while (j10 != -1) {
                int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j10);
                j10 |= 1 << iNumberOfTrailingZeros;
                int i13 = iNumberOfTrailingZeros + i12;
                if (((Boolean) this.f16586b.invoke(this.f16585a, Integer.valueOf(i13))).booleanValue()) {
                    this.f16588d[i10] = j10;
                    return i13;
                }
            }
            this.f16588d[i10] = j10;
            i10 = i11;
        }
        return -1;
    }

    public final long[] c(int i10) {
        long[] jArr = new long[(i10 - 1) >>> 6];
        if ((i10 & 63) != 0) {
            jArr[kotlin.collections.z.getLastIndex(jArr)] = (-1) << i10;
        }
        return jArr;
    }

    public final void mark(int i10) {
        if (i10 < 64) {
            this.f16587c |= 1 << i10;
        } else {
            a(i10);
        }
    }

    public final int nextUnmarkedIndex() {
        int iNumberOfTrailingZeros;
        int elementsCount = this.f16585a.getElementsCount();
        do {
            long j10 = this.f16587c;
            if (j10 == -1) {
                if (elementsCount > 64) {
                    return b();
                }
                return -1;
            }
            iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j10);
            this.f16587c |= 1 << iNumberOfTrailingZeros;
        } while (!((Boolean) this.f16586b.invoke(this.f16585a, Integer.valueOf(iNumberOfTrailingZeros))).booleanValue());
        return iNumberOfTrailingZeros;
    }
}
