package kotlin.reflect.jvm.internal.impl.types;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.reflect.jvm.internal.impl.util.TypeRegistry;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class w0 extends kotlin.reflect.jvm.internal.impl.util.e implements Iterable, KMappedMarker {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w0 f32312b = new w0(kotlin.collections.f0.emptyList());

    public static final class a extends TypeRegistry {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final w0 create(@NotNull List<? extends u0> attributes) {
            Intrinsics.checkNotNullParameter(attributes, "attributes");
            return attributes.isEmpty() ? getEmpty() : new w0(attributes, null);
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.TypeRegistry
        public int customComputeIfAbsent(@NotNull ConcurrentHashMap<String, Integer> concurrentHashMap, @NotNull String key, @NotNull Function1<? super String, Integer> compute) {
            int iIntValue;
            Intrinsics.checkNotNullParameter(concurrentHashMap, "<this>");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(compute, "compute");
            Integer num = concurrentHashMap.get(key);
            if (num != null) {
                return num.intValue();
            }
            synchronized (concurrentHashMap) {
                try {
                    Integer num2 = concurrentHashMap.get(key);
                    if (num2 == null) {
                        Integer numInvoke = compute.invoke(key);
                        concurrentHashMap.putIfAbsent(key, Integer.valueOf(numInvoke.intValue()));
                        num2 = numInvoke;
                    }
                    Intrinsics.checkNotNullExpressionValue(num2, "this[key] ?: compute(key…is.putIfAbsent(key, it) }");
                    iIntValue = num2.intValue();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return iIntValue;
        }

        @NotNull
        public final w0 getEmpty() {
            return w0.f32312b;
        }

        public a() {
        }
    }

    public /* synthetic */ w0(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(list);
    }

    @NotNull
    public final w0 add(@NotNull w0 other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (isEmpty() && other.isEmpty()) {
            return this;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = Companion.getIndices().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            u0 u0Var = (u0) getArrayMap().get(iIntValue);
            u0 u0Var2 = (u0) other.getArrayMap().get(iIntValue);
            kotlin.reflect.jvm.internal.impl.utils.a.addIfNotNull(arrayList, u0Var == null ? u0Var2 != null ? u0Var2.add(u0Var) : null : u0Var.add(u0Var2));
        }
        return Companion.create(arrayList);
    }

    public final boolean contains(@NotNull u0 attribute) {
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        return getArrayMap().get(Companion.getId(attribute.getKey())) != null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.a
    @NotNull
    public TypeRegistry getTypeRegistry() {
        return Companion;
    }

    @NotNull
    public final w0 intersect(@NotNull w0 other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (isEmpty() && other.isEmpty()) {
            return this;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = Companion.getIndices().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            u0 u0Var = (u0) getArrayMap().get(iIntValue);
            u0 u0Var2 = (u0) other.getArrayMap().get(iIntValue);
            kotlin.reflect.jvm.internal.impl.utils.a.addIfNotNull(arrayList, u0Var == null ? u0Var2 != null ? u0Var2.intersect(u0Var) : null : u0Var.intersect(u0Var2));
        }
        return Companion.create(arrayList);
    }

    @NotNull
    public final w0 plus(@NotNull u0 attribute) {
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        if (contains(attribute)) {
            return this;
        }
        if (isEmpty()) {
            return new w0(attribute);
        }
        return Companion.create(kotlin.collections.p0.plus((Collection<? extends u0>) kotlin.collections.p0.toList(this), attribute));
    }

    @NotNull
    public final w0 remove(@NotNull u0 attribute) {
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        if (!isEmpty()) {
            kotlin.reflect.jvm.internal.impl.util.c arrayMap = getArrayMap();
            ArrayList arrayList = new ArrayList();
            for (Object obj : arrayMap) {
                if (!Intrinsics.areEqual((u0) obj, attribute)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() != getArrayMap().getSize()) {
                return Companion.create(arrayList);
            }
        }
        return this;
    }

    public w0(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            u0 u0Var = (u0) it.next();
            registerComponent(u0Var.getKey(), u0Var);
        }
    }

    public w0(u0 u0Var) {
        this(kotlin.collections.e0.listOf(u0Var));
    }
}
