package androidx.compose.ui.layout;

import androidx.compose.ui.layout.r1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class v0 implements r1 {

    @NotNull
    public static final v0 INSTANCE = new v0();

    @Override // androidx.compose.ui.layout.r1
    public boolean areCompatible(Object obj, Object obj2) {
        return false;
    }

    @Override // androidx.compose.ui.layout.r1
    public void getSlotsToRetain(@NotNull r1.a aVar) {
        aVar.clear();
    }
}
