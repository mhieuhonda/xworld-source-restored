package o4;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {
    @NotNull
    public static final e Density(float f10, float f11) {
        return new f(f10, f11);
    }

    public static /* synthetic */ e Density$default(float f10, float f11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f11 = 1.0f;
        }
        return Density(f10, f11);
    }
}
