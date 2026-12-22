package androidx.compose.foundation.text.selection;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class e implements androidx.compose.ui.window.i {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HandleReferencePoint f6353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f6354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f6355c = z3.f.Companion.m6863getZeroF1C5BW0();

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HandleReferencePoint.values().length];
            try {
                iArr[HandleReferencePoint.TopLeft.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HandleReferencePoint.TopMiddle.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HandleReferencePoint.TopRight.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public e(@NotNull HandleReferencePoint handleReferencePoint, @NotNull i iVar) {
        this.f6353a = handleReferencePoint;
        this.f6354b = iVar;
    }

    @Override // androidx.compose.ui.window.i
    /* JADX INFO: renamed from: calculatePosition-llwVHH4, reason: not valid java name */
    public long mo995calculatePositionllwVHH4(@NotNull o4.s sVar, long j10, @NotNull LayoutDirection layoutDirection, long j11) {
        int iM5762getWidthimpl;
        long jMo818provideF1C5BW0 = this.f6354b.mo818provideF1C5BW0();
        if (!z3.g.m6866isSpecifiedk4lQ0M(jMo818provideF1C5BW0)) {
            jMo818provideF1C5BW0 = this.f6355c;
        }
        this.f6355c = jMo818provideF1C5BW0;
        int i10 = a.$EnumSwitchMapping$0[this.f6353a.ordinal()];
        if (i10 == 1) {
            iM5762getWidthimpl = 0;
        } else if (i10 == 2) {
            iM5762getWidthimpl = o4.u.m5762getWidthimpl(j11) / 2;
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            iM5762getWidthimpl = o4.u.m5762getWidthimpl(j11);
        }
        long jIntOffset = o4.r.IntOffset(vb.d.roundToInt(z3.f.m6847getXimpl(jMo818provideF1C5BW0)), vb.d.roundToInt(z3.f.m6848getYimpl(jMo818provideF1C5BW0)));
        return o4.r.IntOffset((sVar.getLeft() + o4.q.m5720getXimpl(jIntOffset)) - iM5762getWidthimpl, sVar.getTop() + o4.q.m5721getYimpl(jIntOffset));
    }
}
