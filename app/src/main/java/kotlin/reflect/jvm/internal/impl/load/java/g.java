package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.c1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    @NotNull
    public static final g INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map f31126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f31127b;

    static {
        g gVar = new g();
        INSTANCE = gVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f31126a = linkedHashMap;
        kotlin.reflect.jvm.internal.impl.name.i iVar = kotlin.reflect.jvm.internal.impl.name.i.INSTANCE;
        gVar.b(iVar.getMutableList(), gVar.a("java.util.ArrayList", "java.util.LinkedList"));
        gVar.b(iVar.getMutableSet(), gVar.a("java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"));
        gVar.b(iVar.getMutableMap(), gVar.a("java.util.HashMap", "java.util.TreeMap", "java.util.LinkedHashMap", "java.util.concurrent.ConcurrentHashMap", "java.util.concurrent.ConcurrentSkipListMap"));
        kotlin.reflect.jvm.internal.impl.name.b bVar = kotlin.reflect.jvm.internal.impl.name.b.topLevel(new kotlin.reflect.jvm.internal.impl.name.c("java.util.function.Function"));
        Intrinsics.checkNotNullExpressionValue(bVar, "topLevel(FqName(\"java.util.function.Function\"))");
        gVar.b(bVar, gVar.a("java.util.function.UnaryOperator"));
        kotlin.reflect.jvm.internal.impl.name.b bVar2 = kotlin.reflect.jvm.internal.impl.name.b.topLevel(new kotlin.reflect.jvm.internal.impl.name.c("java.util.function.BiFunction"));
        Intrinsics.checkNotNullExpressionValue(bVar2, "topLevel(FqName(\"java.util.function.BiFunction\"))");
        gVar.b(bVar2, gVar.a("java.util.function.BinaryOperator"));
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(kotlin.m.to(((kotlin.reflect.jvm.internal.impl.name.b) entry.getKey()).asSingleFqName(), ((kotlin.reflect.jvm.internal.impl.name.b) entry.getValue()).asSingleFqName()));
        }
        f31127b = c1.toMap(arrayList);
    }

    public final List a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(kotlin.reflect.jvm.internal.impl.name.b.topLevel(new kotlin.reflect.jvm.internal.impl.name.c(str)));
        }
        return arrayList;
    }

    public final void b(kotlin.reflect.jvm.internal.impl.name.b bVar, List list) {
        Map map = f31126a;
        for (Object obj : list) {
            map.put(obj, bVar);
        }
    }

    public final kotlin.reflect.jvm.internal.impl.name.c getPurelyImplementedInterface(@NotNull kotlin.reflect.jvm.internal.impl.name.c classFqName) {
        Intrinsics.checkNotNullParameter(classFqName, "classFqName");
        return (kotlin.reflect.jvm.internal.impl.name.c) f31127b.get(classFqName);
    }
}
