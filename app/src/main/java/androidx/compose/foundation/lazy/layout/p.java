package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.layout.r1;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class p implements r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LazyLayoutItemContentFactory f5631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f5632b = new LinkedHashMap();

    public p(@NotNull LazyLayoutItemContentFactory lazyLayoutItemContentFactory) {
        this.f5631a = lazyLayoutItemContentFactory;
    }

    @Override // androidx.compose.ui.layout.r1
    public boolean areCompatible(Object obj, Object obj2) {
        return Intrinsics.areEqual(this.f5631a.getContentType(obj), this.f5631a.getContentType(obj2));
    }

    @Override // androidx.compose.ui.layout.r1
    public void getSlotsToRetain(@NotNull r1.a aVar) {
        this.f5632b.clear();
        Iterator<Object> it = aVar.iterator();
        while (it.hasNext()) {
            Object contentType = this.f5631a.getContentType(it.next());
            Integer num = (Integer) this.f5632b.get(contentType);
            int iIntValue = num != null ? num.intValue() : 0;
            if (iIntValue == 7) {
                it.remove();
            } else {
                this.f5632b.put(contentType, Integer.valueOf(iIntValue + 1));
            }
        }
    }
}
