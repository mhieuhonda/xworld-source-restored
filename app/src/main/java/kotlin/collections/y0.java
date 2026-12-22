package kotlin.collections;

import java.util.Map;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface y0 extends Map, KMappedMarker {
    @NotNull
    Map<Object, Object> getMap();

    Object getOrImplicitDefault(Object obj);
}
