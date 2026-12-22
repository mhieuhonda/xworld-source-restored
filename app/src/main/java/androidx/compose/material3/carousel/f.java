package androidx.compose.material3.carousel;

import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.f0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class f implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f7387b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f7389d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7386a = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7388c = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f7390e = new ArrayList();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f7391a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f7392b;

        public a(float f10, boolean z10) {
            this.f7391a = f10;
            this.f7392b = z10;
        }

        public static /* synthetic */ a copy$default(a aVar, float f10, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = aVar.f7391a;
            }
            if ((i10 & 2) != 0) {
                z10 = aVar.f7392b;
            }
            return aVar.copy(f10, z10);
        }

        public final float component1() {
            return this.f7391a;
        }

        public final boolean component2() {
            return this.f7392b;
        }

        @NotNull
        public final a copy(float f10, boolean z10) {
            return new a(f10, z10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Float.compare(this.f7391a, aVar.f7391a) == 0 && this.f7392b == aVar.f7392b;
        }

        public final float getSize() {
            return this.f7391a;
        }

        public int hashCode() {
            return (Float.floatToIntBits(this.f7391a) * 31) + androidx.compose.animation.f.a(this.f7392b);
        }

        public final boolean isAnchor() {
            return this.f7392b;
        }

        @NotNull
        public String toString() {
            return "TmpKeyline(size=" + this.f7391a + ", isAnchor=" + this.f7392b + ')';
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CarouselAlignment.values().length];
            try {
                iArr[CarouselAlignment.Start.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CarouselAlignment.Center.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CarouselAlignment.End.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List a(int r28, float r29, int r30, int r31, float r32, float r33, java.util.List r34) {
        /*
            Method dump skipped, instruction units count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.carousel.f.a(int, float, int, int, float, float, java.util.List):java.util.List");
    }

    @Override // androidx.compose.material3.carousel.e
    public void add(float f10, boolean z10) {
        this.f7390e.add(new a(f10, z10));
        if (f10 > this.f7387b) {
            this.f7386a = f0.getLastIndex(this.f7390e);
            this.f7387b = f10;
        }
    }

    public final int b() {
        int i10 = this.f7386a;
        while (i10 < f0.getLastIndex(this.f7390e)) {
            int i11 = i10 + 1;
            if (((a) this.f7390e.get(i11)).getSize() != this.f7387b) {
                break;
            }
            i10 = i11;
        }
        return i10;
    }

    public final boolean c(float f10, float f11) {
        float f12 = f10 / 2;
        return f11 - f12 < 0.0f && f11 + f12 > 0.0f;
    }

    @NotNull
    public final c createWithAlignment(float f10, @NotNull CarouselAlignment carouselAlignment) {
        float f11;
        int iB = b();
        int i10 = this.f7386a;
        int i11 = iB - i10;
        this.f7388c = i10;
        int i12 = b.$EnumSwitchMapping$0[carouselAlignment.ordinal()];
        if (i12 == 1) {
            f11 = this.f7387b / 2;
        } else if (i12 == 2) {
            float f12 = 2;
            f11 = (f10 / f12) - ((this.f7387b / f12) * i11);
        } else {
            if (i12 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            f11 = f10 - (this.f7387b / 2);
        }
        float f13 = f11;
        this.f7389d = f13;
        return new c(a(this.f7388c, f13, this.f7386a, iB, this.f7387b, f10, this.f7390e));
    }

    @NotNull
    public final c createWithPivot(float f10, int i10, float f11) {
        return new c(a(i10, f11, this.f7386a, b(), this.f7387b, f10, this.f7390e));
    }

    public final boolean d(float f10, float f11, float f12) {
        float f13 = f10 / 2;
        return f11 - f13 < f12 && f11 + f13 > f12;
    }
}
