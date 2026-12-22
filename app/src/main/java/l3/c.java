package l3;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f32833a;

    public c() {
        this(0, 0.0f, 3, null);
    }

    public final Object get(@NotNull Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f32833a.get(key);
    }

    @NotNull
    public final Set<Map.Entry<Object, Object>> getEntries() {
        Set<Map.Entry<Object, Object>> setEntrySet = this.f32833a.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "map.entries");
        return setEntrySet;
    }

    public final boolean isEmpty() {
        return this.f32833a.isEmpty();
    }

    public final Object put(@NotNull Object key, @NotNull Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return this.f32833a.put(key, value);
    }

    public final Object remove(@NotNull Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f32833a.remove(key);
    }

    public c(int i10, float f10) {
        this.f32833a = new LinkedHashMap(i10, f10, true);
    }

    public /* synthetic */ c(int i10, float f10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 16 : i10, (i11 & 2) != 0 ? 0.75f : f10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(@NotNull c original) {
        this(0, 0.0f, 3, null);
        Intrinsics.checkNotNullParameter(original, "original");
        for (Map.Entry<Object, Object> entry : original.getEntries()) {
            put(entry.getKey(), entry.getValue());
        }
    }
}
