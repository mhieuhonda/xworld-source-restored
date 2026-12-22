package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.collections.b1;
import kotlin.collections.g0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f31321a = new LinkedHashMap();

    @NotNull
    public final Map<String, g> build() {
        return this.f31321a;
    }

    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f31322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ h f31323b;

        public a(@NotNull h hVar, String className) {
            Intrinsics.checkNotNullParameter(className, "className");
            this.f31323b = hVar;
            this.f31322a = className;
        }

        public final void function(@NotNull String name, @NotNull Function1<? super C0435a, Unit> block) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(block, "block");
            Map map = this.f31323b.f31321a;
            C0435a c0435a = new C0435a(this, name);
            block.invoke(c0435a);
            Pair<String, g> pairBuild = c0435a.build();
            map.put(pairBuild.getFirst(), pairBuild.getSecond());
        }

        @NotNull
        public final String getClassName() {
            return this.f31322a;
        }

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.h$a$a, reason: collision with other inner class name */
        public final class C0435a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f31324a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final List f31325b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public Pair f31326c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ a f31327d;

            public C0435a(@NotNull a aVar, String functionName) {
                Intrinsics.checkNotNullParameter(functionName, "functionName");
                this.f31327d = aVar;
                this.f31324a = functionName;
                this.f31325b = new ArrayList();
                this.f31326c = kotlin.m.to(o5.a.GPS_MEASUREMENT_INTERRUPTED, null);
            }

            @NotNull
            public final Pair<String, g> build() {
                SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.INSTANCE;
                String className = this.f31327d.getClassName();
                String str = this.f31324a;
                List list = this.f31325b;
                ArrayList arrayList = new ArrayList(g0.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Pair) it.next()).getFirst());
                }
                String strSignature = signatureBuildingComponents.signature(className, signatureBuildingComponents.jvmDescriptor(str, arrayList, (String) this.f31326c.getFirst()));
                k kVar = (k) this.f31326c.getSecond();
                List list2 = this.f31325b;
                ArrayList arrayList2 = new ArrayList(g0.collectionSizeOrDefault(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((k) ((Pair) it2.next()).getSecond());
                }
                return kotlin.m.to(strSignature, new g(kVar, arrayList2));
            }

            public final void parameter(@NotNull String type, @NotNull d... qualifiers) {
                k kVar;
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(qualifiers, "qualifiers");
                List list = this.f31325b;
                if (qualifiers.length == 0) {
                    kVar = null;
                } else {
                    Iterable<IndexedValue> iterableWithIndex = z.withIndex(qualifiers);
                    LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.f.coerceAtLeast(b1.mapCapacity(g0.collectionSizeOrDefault(iterableWithIndex, 10)), 16));
                    for (IndexedValue indexedValue : iterableWithIndex) {
                        linkedHashMap.put(Integer.valueOf(indexedValue.getIndex()), (d) indexedValue.getValue());
                    }
                    kVar = new k(linkedHashMap);
                }
                list.add(kotlin.m.to(type, kVar));
            }

            public final void returns(@NotNull String type, @NotNull d... qualifiers) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(qualifiers, "qualifiers");
                Iterable<IndexedValue> iterableWithIndex = z.withIndex(qualifiers);
                LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.f.coerceAtLeast(b1.mapCapacity(g0.collectionSizeOrDefault(iterableWithIndex, 10)), 16));
                for (IndexedValue indexedValue : iterableWithIndex) {
                    linkedHashMap.put(Integer.valueOf(indexedValue.getIndex()), (d) indexedValue.getValue());
                }
                this.f31326c = kotlin.m.to(type, new k(linkedHashMap));
            }

            public final void returns(@NotNull JvmPrimitiveType type) {
                Intrinsics.checkNotNullParameter(type, "type");
                String desc = type.getDesc();
                Intrinsics.checkNotNullExpressionValue(desc, "type.desc");
                this.f31326c = kotlin.m.to(desc, null);
            }
        }
    }
}
