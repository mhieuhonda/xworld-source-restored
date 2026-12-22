package y3;

import android.view.ViewStructure;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    public static final int $stable = 0;

    @NotNull
    public static final k INSTANCE = new k();

    public final int addChildCount(@NotNull ViewStructure viewStructure, int i10) {
        return viewStructure.addChildCount(i10);
    }

    public final ViewStructure newChild(@NotNull ViewStructure viewStructure, int i10) {
        return viewStructure.newChild(i10);
    }

    public final void setDimens(@NotNull ViewStructure viewStructure, int i10, int i11, int i12, int i13, int i14, int i15) {
        viewStructure.setDimens(i10, i11, i12, i13, i14, i15);
    }

    public final void setId(@NotNull ViewStructure viewStructure, int i10, String str, String str2, String str3) {
        viewStructure.setId(i10, str, str2, str3);
    }
}
