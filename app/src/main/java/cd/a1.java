package cd;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a1 extends k1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ad.f f16568c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(@NotNull yc.b kSerializer, @NotNull yc.b vSerializer) {
        super(kSerializer, vSerializer, null);
        Intrinsics.checkNotNullParameter(kSerializer, "kSerializer");
        Intrinsics.checkNotNullParameter(vSerializer, "vSerializer");
        this.f16568c = new z0(kSerializer.getDescriptor(), vSerializer.getDescriptor());
    }

    @Override // cd.a
    public void checkCapacity(@NotNull LinkedHashMap<Object, Object> linkedHashMap, int i10) {
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
    }

    @Override // cd.k1, cd.a, yc.b, yc.n, yc.a
    @NotNull
    public ad.f getDescriptor() {
        return this.f16568c;
    }

    @Override // cd.a
    @NotNull
    public Map<Object, Object> toResult(@NotNull LinkedHashMap<Object, Object> linkedHashMap) {
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        return linkedHashMap;
    }

    @Override // cd.a
    @NotNull
    public LinkedHashMap<Object, Object> builder() {
        return new LinkedHashMap<>();
    }

    @Override // cd.a
    public int builderSize(@NotNull LinkedHashMap<Object, Object> linkedHashMap) {
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        return linkedHashMap.size() * 2;
    }

    @Override // cd.a
    @NotNull
    public Iterator<Map.Entry<Object, Object>> collectionIterator(@NotNull Map<Object, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        return map.entrySet().iterator();
    }

    @Override // cd.a
    public int collectionSize(@NotNull Map<Object, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        return map.size();
    }

    @Override // cd.k1
    public void insertKeyValuePair(@NotNull LinkedHashMap<Object, Object> linkedHashMap, int i10, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        linkedHashMap.put(obj, obj2);
    }

    @Override // cd.a
    @NotNull
    public LinkedHashMap<Object, Object> toBuilder(@NotNull Map<Object, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        LinkedHashMap<Object, Object> linkedHashMap = map instanceof LinkedHashMap ? (LinkedHashMap) map : null;
        return linkedHashMap == null ? new LinkedHashMap<>(map) : linkedHashMap;
    }
}
