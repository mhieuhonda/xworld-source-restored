package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.f0;
import kotlin.collections.p0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    @NotNull
    public static final d ALL;

    @NotNull
    public static final d CALLABLES;

    @NotNull
    public static final d CLASSIFIERS;

    @NotNull
    public static final a Companion;

    @NotNull
    public static final d FUNCTIONS;

    @NotNull
    public static final d NON_SINGLETON_CLASSIFIERS;

    @NotNull
    public static final d PACKAGES;

    @NotNull
    public static final d SINGLETON_CLASSIFIERS;

    @NotNull
    public static final d TYPE_ALIASES;

    @NotNull
    public static final d VALUES;

    @NotNull
    public static final d VARIABLES;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f31964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f31965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f31966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f31967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f31968g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f31969h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f31970i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f31971j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f31972k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f31973l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f31974m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final List f31975n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final List f31976o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f31977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31978b;

    public static final class a {

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.resolve.scopes.d$a$a, reason: collision with other inner class name */
        public static final class C0456a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f31979a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f31980b;

            public C0456a(int i10, @NotNull String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                this.f31979a = i10;
                this.f31980b = name;
            }

            public final int getMask() {
                return this.f31979a;
            }

            @NotNull
            public final String getName() {
                return this.f31980b;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            int i10 = d.f31964c;
            d.f31964c <<= 1;
            return i10;
        }

        public final int getALL_KINDS_MASK() {
            return d.f31971j;
        }

        public final int getCLASSIFIERS_MASK() {
            return d.f31972k;
        }

        public final int getFUNCTIONS_MASK() {
            return d.f31969h;
        }

        public final int getNON_SINGLETON_CLASSIFIERS_MASK() {
            return d.f31965d;
        }

        public final int getPACKAGES_MASK() {
            return d.f31968g;
        }

        public final int getSINGLETON_CLASSIFIERS_MASK() {
            return d.f31966e;
        }

        public final int getTYPE_ALIASES_MASK() {
            return d.f31967f;
        }

        public final int getVARIABLES_MASK() {
            return d.f31970i;
        }

        public a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        a.C0456a c0456a;
        a.C0456a c0456a2;
        a aVar = new a(null);
        Companion = aVar;
        f31964c = 1;
        int iA = aVar.a();
        f31965d = iA;
        int iA2 = aVar.a();
        f31966e = iA2;
        int iA3 = aVar.a();
        f31967f = iA3;
        int iA4 = aVar.a();
        f31968g = iA4;
        int iA5 = aVar.a();
        f31969h = iA5;
        int iA6 = aVar.a();
        f31970i = iA6;
        int iA7 = aVar.a() - 1;
        f31971j = iA7;
        int i10 = iA | iA2 | iA3;
        f31972k = i10;
        int i11 = iA2 | iA5 | iA6;
        f31973l = i11;
        int i12 = iA5 | iA6;
        f31974m = i12;
        int i13 = 2;
        ALL = new d(iA7, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        CALLABLES = new d(i12, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        NON_SINGLETON_CLASSIFIERS = new d(iA, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        SINGLETON_CLASSIFIERS = new d(iA2, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        TYPE_ALIASES = new d(iA3, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        CLASSIFIERS = new d(i10, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        PACKAGES = new d(iA4, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        FUNCTIONS = new d(iA5, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        VARIABLES = new d(iA6, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        VALUES = new d(i11, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        Field[] fields = d.class.getFields();
        Intrinsics.checkNotNullExpressionValue(fields, "T::class.java.fields");
        ArrayList<Field> arrayList = new ArrayList();
        for (Field field : fields) {
            if (Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Field field2 : arrayList) {
            Object obj = field2.get(null);
            d dVar = obj instanceof d ? (d) obj : null;
            if (dVar != null) {
                int i14 = dVar.f31978b;
                String name = field2.getName();
                Intrinsics.checkNotNullExpressionValue(name, "field.name");
                c0456a2 = new a.C0456a(i14, name);
            } else {
                c0456a2 = null;
            }
            if (c0456a2 != null) {
                arrayList2.add(c0456a2);
            }
        }
        f31975n = arrayList2;
        Field[] fields2 = d.class.getFields();
        Intrinsics.checkNotNullExpressionValue(fields2, "T::class.java.fields");
        ArrayList arrayList3 = new ArrayList();
        for (Field field3 : fields2) {
            if (Modifier.isStatic(field3.getModifiers())) {
                arrayList3.add(field3);
            }
        }
        ArrayList<Field> arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (Intrinsics.areEqual(((Field) obj2).getType(), Integer.TYPE)) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Field field4 : arrayList4) {
            Object obj3 = field4.get(null);
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj3).intValue();
            if (iIntValue == ((-iIntValue) & iIntValue)) {
                String name2 = field4.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "field.name");
                c0456a = new a.C0456a(iIntValue, name2);
            } else {
                c0456a = null;
            }
            if (c0456a != null) {
                arrayList5.add(c0456a);
            }
        }
        f31976o = arrayList5;
    }

    public d(int i10, @NotNull List<? extends c> excludes) {
        Intrinsics.checkNotNullParameter(excludes, "excludes");
        this.f31977a = excludes;
        Iterator<T> it = excludes.iterator();
        while (it.hasNext()) {
            i10 &= ~((c) it.next()).getFullyExcludedDescriptorKinds();
        }
        this.f31978b = i10;
    }

    public final boolean acceptsKinds(int i10) {
        return (i10 & this.f31978b) != 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(d.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.DescriptorKindFilter");
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.f31977a, dVar.f31977a) && this.f31978b == dVar.f31978b;
    }

    @NotNull
    public final List<c> getExcludes() {
        return this.f31977a;
    }

    public final int getKindMask() {
        return this.f31978b;
    }

    public int hashCode() {
        return (this.f31977a.hashCode() * 31) + this.f31978b;
    }

    public final d restrictedToKindsOrNull(int i10) {
        int i11 = i10 & this.f31978b;
        if (i11 == 0) {
            return null;
        }
        return new d(i11, this.f31977a);
    }

    @NotNull
    public String toString() {
        Object next;
        Iterator it = f31975n.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((a.C0456a) next).getMask() == this.f31978b) {
                break;
            }
        }
        a.C0456a c0456a = (a.C0456a) next;
        String name = c0456a != null ? c0456a.getName() : null;
        if (name == null) {
            List<a.C0456a> list = f31976o;
            ArrayList arrayList = new ArrayList();
            for (a.C0456a c0456a2 : list) {
                String name2 = acceptsKinds(c0456a2.getMask()) ? c0456a2.getName() : null;
                if (name2 != null) {
                    arrayList.add(name2);
                }
            }
            name = p0.joinToString$default(arrayList, " | ", null, null, 0, null, null, 62, null);
        }
        return "DescriptorKindFilter(" + name + ", " + this.f31977a + ')';
    }

    public /* synthetic */ d(int i10, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? f0.emptyList() : list);
    }
}
