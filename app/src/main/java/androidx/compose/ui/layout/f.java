package androidx.compose.ui.layout;

import androidx.compose.ui.layout.r1;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class f implements r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9387a;

    public f(int i10) {
        this.f9387a = i10;
    }

    @Override // androidx.compose.ui.layout.r1
    public boolean areCompatible(Object obj, Object obj2) {
        return true;
    }

    @Override // androidx.compose.ui.layout.r1
    public void getSlotsToRetain(@NotNull r1.a aVar) {
        if (aVar.size() > this.f9387a) {
            Iterator<Object> it = aVar.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                it.next();
                i10++;
                if (i10 > this.f9387a) {
                    it.remove();
                }
            }
        }
    }
}
