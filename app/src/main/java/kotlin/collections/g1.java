package kotlin.collections;

import java.util.Map;
import kotlin.jvm.internal.markers.KMutableMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface g1 extends Map, y0, KMutableMap {
    @Override // kotlin.collections.y0
    @NotNull
    Map<Object, Object> getMap();

    @Override // kotlin.collections.y0
    /* synthetic */ Object getOrImplicitDefault(Object obj);
}
