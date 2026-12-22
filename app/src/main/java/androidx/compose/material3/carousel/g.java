package androidx.compose.material3.carousel;

import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static final float a(float f10, float f11, float f12, float f13, float f14) {
        return f14 <= f12 ? f10 : f14 >= f13 ? f11 : q4.b.lerp(f10, f11, (f14 - f12) / (f13 - f12));
    }

    @NotNull
    public static final a lerp(@NotNull a aVar, @NotNull a aVar2, float f10) {
        return new a(q4.b.lerp(aVar.getSize(), aVar2.getSize(), f10), q4.b.lerp(aVar.getOffset(), aVar2.getOffset(), f10), q4.b.lerp(aVar.getUnadjustedOffset(), aVar2.getUnadjustedOffset(), f10), f10 < 0.5f ? aVar.isFocal() : aVar2.isFocal(), f10 < 0.5f ? aVar.isAnchor() : aVar2.isAnchor(), f10 < 0.5f ? aVar.isPivot() : aVar2.isPivot(), q4.b.lerp(aVar.getCutoff(), aVar2.getCutoff(), f10));
    }

    @NotNull
    public static final c lerp(@NotNull c cVar, @NotNull c cVar2, float f10) {
        ArrayList arrayList = new ArrayList(cVar.size());
        int size = cVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(lerp((a) cVar.get(i10), cVar2.get(i10), f10));
        }
        return new c(arrayList);
    }
}
