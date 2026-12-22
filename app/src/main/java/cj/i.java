package cj;

import j$.util.DesugarCollections;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class i implements cj.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f16766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f16767e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f16768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f16769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f16770c;

    public static class b implements Comparator {
        public b() {
        }

        @Override // java.util.Comparator
        public int compare(Field field, Field field2) {
            return field.getName().compareTo(field2.getName());
        }
    }

    public static class c implements Comparator {
        public c() {
        }

        @Override // java.util.Comparator
        public int compare(d dVar, d dVar2) {
            return ti.f.NAME_ASCENDING.compare(dVar.getMethod(), dVar2.getMethod());
        }
    }

    static {
        f16766d = new b();
        f16767e = new c();
    }

    public i(Class<?> cls) {
        this.f16768a = cls;
        if (cls != null && cls.getConstructors().length > 1) {
            throw new IllegalArgumentException("Test class can only have one constructor");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        scanAnnotatedMembers(linkedHashMap, linkedHashMap2);
        this.f16769b = e(linkedHashMap);
        this.f16770c = e(linkedHashMap2);
    }

    public static <T extends cj.c> void addToAnnotationLists(T t10, Map<Class<? extends Annotation>, List<T>> map) {
        for (Annotation annotation : t10.getAnnotations()) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            List listB = b(map, clsAnnotationType, true);
            if (t10.a(listB)) {
                return;
            }
            if (f(clsAnnotationType)) {
                listB.add(0, t10);
            } else {
                listB.add(t10);
            }
        }
    }

    public static List b(Map map, Class cls, boolean z10) {
        if (!map.containsKey(cls) && z10) {
            map.put(cls, new ArrayList());
        }
        List list = (List) map.get(cls);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    public static Field[] c(Class cls) {
        Field[] declaredFields = cls.getDeclaredFields();
        Arrays.sort(declaredFields, f16766d);
        return declaredFields;
    }

    public static List d(Class cls) {
        ArrayList arrayList = new ArrayList();
        while (cls != null) {
            arrayList.add(cls);
            cls = cls.getSuperclass();
        }
        return arrayList;
    }

    public static Map e(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), DesugarCollections.unmodifiableList((List) entry.getValue()));
        }
        return DesugarCollections.unmodifiableMap(linkedHashMap);
    }

    public static boolean f(Class cls) {
        return cls.equals(si.d.class) || cls.equals(si.e.class);
    }

    public final List a(Map map) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            linkedHashSet.addAll((List) it.next());
        }
        return new ArrayList(linkedHashSet);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f16768a == ((i) obj).f16768a;
    }

    public <T> List<T> getAnnotatedFieldValues(Object obj, Class<? extends Annotation> cls, Class<T> cls2) {
        ArrayList arrayList = new ArrayList();
        Iterator<cj.b> it = getAnnotatedFields(cls).iterator();
        while (it.hasNext()) {
            try {
                Object obj2 = it.next().get(obj);
                if (cls2.isInstance(obj2)) {
                    arrayList.add(cls2.cast(obj2));
                }
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("How did getFields return a field we couldn't access?", e10);
            }
        }
        return arrayList;
    }

    public List<cj.b> getAnnotatedFields() {
        return a(this.f16770c);
    }

    public <T> List<T> getAnnotatedMethodValues(Object obj, Class<? extends Annotation> cls, Class<T> cls2) {
        ArrayList arrayList = new ArrayList();
        for (d dVar : getAnnotatedMethods(cls)) {
            try {
                if (cls2.isAssignableFrom(dVar.getReturnType())) {
                    arrayList.add(cls2.cast(dVar.invokeExplosively(obj, new Object[0])));
                }
            } catch (Throwable th2) {
                throw new RuntimeException("Exception in " + dVar.getName(), th2);
            }
        }
        return arrayList;
    }

    public List<d> getAnnotatedMethods() {
        List<d> listA = a(this.f16769b);
        Collections.sort(listA, f16767e);
        return listA;
    }

    @Override // cj.a
    public <T extends Annotation> T getAnnotation(Class<T> cls) {
        Class cls2 = this.f16768a;
        if (cls2 == null) {
            return null;
        }
        return (T) cls2.getAnnotation(cls);
    }

    @Override // cj.a
    public Annotation[] getAnnotations() {
        Class cls = this.f16768a;
        return cls == null ? new Annotation[0] : cls.getAnnotations();
    }

    public Class<?> getJavaClass() {
        return this.f16768a;
    }

    public String getName() {
        Class cls = this.f16768a;
        return cls == null ? kotlinx.serialization.json.internal.b.NULL : cls.getName();
    }

    public Constructor<?> getOnlyConstructor() {
        Constructor<?>[] constructors = this.f16768a.getConstructors();
        si.c.assertEquals(1L, constructors.length);
        return constructors[0];
    }

    public int hashCode() {
        Class cls = this.f16768a;
        if (cls == null) {
            return 0;
        }
        return cls.hashCode();
    }

    public boolean isANonStaticInnerClass() {
        return this.f16768a.isMemberClass() && !Modifier.isStatic(this.f16768a.getModifiers());
    }

    public boolean isPublic() {
        return Modifier.isPublic(this.f16768a.getModifiers());
    }

    public void scanAnnotatedMembers(Map<Class<? extends Annotation>, List<d>> map, Map<Class<? extends Annotation>, List<cj.b>> map2) {
        for (Class cls : d(this.f16768a)) {
            for (Method method : ti.f.getDeclaredMethods(cls)) {
                addToAnnotationLists(new d(method), map);
            }
            for (Field field : c(cls)) {
                addToAnnotationLists(new cj.b(field), map2);
            }
        }
    }

    public List<cj.b> getAnnotatedFields(Class<? extends Annotation> cls) {
        return DesugarCollections.unmodifiableList(b(this.f16770c, cls, false));
    }

    public List<d> getAnnotatedMethods(Class<? extends Annotation> cls) {
        return DesugarCollections.unmodifiableList(b(this.f16769b, cls, false));
    }
}
