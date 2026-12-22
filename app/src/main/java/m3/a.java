package m3;

import androidx.compose.ui.graphics.x4;
import androidx.compose.ui.graphics.z5;
import androidx.compose.ui.unit.LayoutDirection;
import org.jetbrains.annotations.NotNull;
import z3.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements z5 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f33044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f33045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f33046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f33047d;

    public a(@NotNull b bVar, @NotNull b bVar2, @NotNull b bVar3, @NotNull b bVar4) {
        this.f33044a = bVar;
        this.f33045b = bVar2;
        this.f33046c = bVar3;
        this.f33047d = bVar4;
    }

    public static /* synthetic */ a copy$default(a aVar, b bVar, b bVar2, b bVar3, b bVar4, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i10 & 1) != 0) {
            bVar = aVar.f33044a;
        }
        if ((i10 & 2) != 0) {
            bVar2 = aVar.f33045b;
        }
        if ((i10 & 4) != 0) {
            bVar3 = aVar.f33046c;
        }
        if ((i10 & 8) != 0) {
            bVar4 = aVar.f33047d;
        }
        return aVar.copy(bVar, bVar2, bVar3, bVar4);
    }

    @NotNull
    public final a copy(@NotNull b bVar) {
        return copy(bVar, bVar, bVar, bVar);
    }

    @NotNull
    public abstract a copy(@NotNull b bVar, @NotNull b bVar2, @NotNull b bVar3, @NotNull b bVar4);

    @NotNull
    /* JADX INFO: renamed from: createOutline-LjSzlW0, reason: not valid java name */
    public abstract x4 mo5283createOutlineLjSzlW0(long j10, float f10, float f11, float f12, float f13, @NotNull LayoutDirection layoutDirection);

    @Override // androidx.compose.ui.graphics.z5
    @NotNull
    /* JADX INFO: renamed from: createOutline-Pq9zytI */
    public final x4 mo803createOutlinePq9zytI(long j10, @NotNull LayoutDirection layoutDirection, @NotNull o4.e eVar) {
        float fMo5284toPxTmRCtEA = this.f33044a.mo5284toPxTmRCtEA(j10, eVar);
        float fMo5284toPxTmRCtEA2 = this.f33045b.mo5284toPxTmRCtEA(j10, eVar);
        float fMo5284toPxTmRCtEA3 = this.f33046c.mo5284toPxTmRCtEA(j10, eVar);
        float fMo5284toPxTmRCtEA4 = this.f33047d.mo5284toPxTmRCtEA(j10, eVar);
        float fM6915getMinDimensionimpl = l.m6915getMinDimensionimpl(j10);
        float f10 = fMo5284toPxTmRCtEA + fMo5284toPxTmRCtEA4;
        if (f10 > fM6915getMinDimensionimpl) {
            float f11 = fM6915getMinDimensionimpl / f10;
            fMo5284toPxTmRCtEA *= f11;
            fMo5284toPxTmRCtEA4 *= f11;
        }
        float f12 = fMo5284toPxTmRCtEA2 + fMo5284toPxTmRCtEA3;
        if (f12 > fM6915getMinDimensionimpl) {
            float f13 = fM6915getMinDimensionimpl / f12;
            fMo5284toPxTmRCtEA2 *= f13;
            fMo5284toPxTmRCtEA3 *= f13;
        }
        if (fMo5284toPxTmRCtEA >= 0.0f && fMo5284toPxTmRCtEA2 >= 0.0f && fMo5284toPxTmRCtEA3 >= 0.0f && fMo5284toPxTmRCtEA4 >= 0.0f) {
            return mo5283createOutlineLjSzlW0(j10, fMo5284toPxTmRCtEA, fMo5284toPxTmRCtEA2, fMo5284toPxTmRCtEA3, fMo5284toPxTmRCtEA4, layoutDirection);
        }
        throw new IllegalArgumentException(("Corner size in Px can't be negative(topStart = " + fMo5284toPxTmRCtEA + ", topEnd = " + fMo5284toPxTmRCtEA2 + ", bottomEnd = " + fMo5284toPxTmRCtEA3 + ", bottomStart = " + fMo5284toPxTmRCtEA4 + ")!").toString());
    }

    @NotNull
    public final b getBottomEnd() {
        return this.f33046c;
    }

    @NotNull
    public final b getBottomStart() {
        return this.f33047d;
    }

    @NotNull
    public final b getTopEnd() {
        return this.f33045b;
    }

    @NotNull
    public final b getTopStart() {
        return this.f33044a;
    }
}
