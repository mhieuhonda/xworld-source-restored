package androidx.compose.ui.input.pointer.util;

import e4.c;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.p;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class VelocityTracker1D {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Strategy f9239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e4.a[] f9241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9242e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f9243f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f9244g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f9245h;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/input/pointer/util/VelocityTracker1D$Strategy;", "", "(Ljava/lang/String;I)V", "Lsq2", "Impulse", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum Strategy {
        Lsq2,
        Impulse
    }

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Strategy.values().length];
            try {
                iArr[Strategy.Impulse.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Strategy.Lsq2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VelocityTracker1D() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public final float a(float[] fArr, float[] fArr2, int i10) {
        try {
            return c.polyFitLeastSquares(fArr2, fArr, i10, 2, this.f9245h)[1];
        } catch (IllegalArgumentException unused) {
            return 0.0f;
        }
    }

    public final void addDataPoint(long j10, float f10) {
        int i10 = (this.f9242e + 1) % 20;
        this.f9242e = i10;
        c.e(this.f9241d, i10, j10, f10);
    }

    public final float calculateVelocity() {
        float fC;
        float[] fArr = this.f9243f;
        float[] fArr2 = this.f9244g;
        int i10 = this.f9242e;
        e4.a aVar = this.f9241d[i10];
        if (aVar == null) {
            return 0.0f;
        }
        int i11 = 0;
        e4.a aVar2 = aVar;
        while (true) {
            e4.a aVar3 = this.f9241d[i10];
            if (aVar3 == null) {
                break;
            }
            float time = aVar.getTime() - aVar3.getTime();
            float fAbs = Math.abs(aVar3.getTime() - aVar2.getTime());
            if (time > 100.0f || fAbs > 40.0f) {
                break;
            }
            fArr[i11] = aVar3.getDataPoint();
            fArr2[i11] = -time;
            if (i10 == 0) {
                i10 = 20;
            }
            i10--;
            i11++;
            if (i11 >= 20) {
                break;
            }
            aVar2 = aVar3;
        }
        if (i11 < this.f9240c) {
            return 0.0f;
        }
        int i12 = a.$EnumSwitchMapping$0[this.f9239b.ordinal()];
        if (i12 == 1) {
            fC = c.c(fArr, fArr2, i11, this.f9238a);
        } else {
            if (i12 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            fC = a(fArr, fArr2, i11);
        }
        return fC * 1000;
    }

    public final boolean isDataDifferential() {
        return this.f9238a;
    }

    public final void resetTracking() {
        p.fill$default(this.f9241d, (Object) null, 0, 0, 6, (Object) null);
        this.f9242e = 0;
    }

    public VelocityTracker1D(boolean z10, @NotNull Strategy strategy) {
        this.f9238a = z10;
        this.f9239b = strategy;
        if (z10 && strategy.equals(Strategy.Lsq2)) {
            throw new IllegalStateException("Lsq2 not (yet) supported for differential axes");
        }
        int i10 = a.$EnumSwitchMapping$0[strategy.ordinal()];
        int i11 = 2;
        if (i10 != 1) {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i11 = 3;
        }
        this.f9240c = i11;
        this.f9241d = new e4.a[20];
        this.f9243f = new float[20];
        this.f9244g = new float[20];
        this.f9245h = new float[3];
    }

    public /* synthetic */ VelocityTracker1D(boolean z10, Strategy strategy, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? Strategy.Lsq2 : strategy);
    }

    public final float calculateVelocity(float f10) {
        if (f10 > 0.0f) {
            float fCalculateVelocity = calculateVelocity();
            if (fCalculateVelocity == 0.0f) {
                return 0.0f;
            }
            if (fCalculateVelocity > 0.0f) {
                return f.coerceAtMost(fCalculateVelocity, f10);
            }
            return f.coerceAtLeast(fCalculateVelocity, -f10);
        }
        throw new IllegalStateException(("maximumVelocity should be a positive value. You specified=" + f10).toString());
    }

    public VelocityTracker1D(boolean z10) {
        this(z10, Strategy.Impulse);
    }
}
