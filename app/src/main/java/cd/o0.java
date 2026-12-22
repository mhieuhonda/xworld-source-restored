package cd;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class o0 extends k1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ad.f f16654c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(@NotNull yc.b kSerializer, @NotNull yc.b vSerializer) {
        super(kSerializer, vSerializer, null);
        Intrinsics.checkNotNullParameter(kSerializer, "kSerializer");
        Intrinsics.checkNotNullParameter(vSerializer, "vSerializer");
        this.f16654c = new n0(kSerializer.getDescriptor(), vSerializer.getDescriptor());
    }

    @Override // cd.a
    public void checkCapacity(@NotNull HashMap<Object, Object> map, int i10) {
        Intrinsics.checkNotNullParameter(map, "<this>");
    }

    @Override // cd.k1, cd.a, yc.b, yc.n, yc.a
    @NotNull
    public ad.f getDescriptor() {
        return this.f16654c;
    }

    @Override // cd.a
    @NotNull
    public Map<Object, Object> toResult(@NotNull HashMap<Object, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        return map;
    }

    @Override // cd.a
    @NotNull
    public HashMap<Object, Object> builder() {
        return new HashMap<>();
    }

    @Override // cd.a
    public int builderSize(@NotNull HashMap<Object, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        return map.size() * 2;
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
    public void insertKeyValuePair(@NotNull HashMap<Object, Object> map, int i10, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.put(obj, obj2);
    }

    @Override // cd.a
    @NotNull
    public HashMap<Object, Object> toBuilder(@NotNull Map<Object, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        HashMap<Object, Object> map2 = map instanceof HashMap ? (HashMap) map : null;
        return map2 == null ? new HashMap<>(map) : map2;
    }
}
