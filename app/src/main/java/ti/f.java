package ti;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f {
    public static final Comparator<Method> DEFAULT = new a();
    public static final Comparator<Method> NAME_ASCENDING = new b();

    public static class a implements Comparator {
        @Override // java.util.Comparator
        public int compare(Method method, Method method2) {
            int iHashCode = method.getName().hashCode();
            int iHashCode2 = method2.getName().hashCode();
            return iHashCode != iHashCode2 ? iHashCode < iHashCode2 ? -1 : 1 : f.NAME_ASCENDING.compare(method, method2);
        }
    }

    public static class b implements Comparator {
        @Override // java.util.Comparator
        public int compare(Method method, Method method2) {
            int iCompareTo = method.getName().compareTo(method2.getName());
            return iCompareTo != 0 ? iCompareTo : method.toString().compareTo(method2.toString());
        }
    }

    public static Comparator a(si.g gVar) {
        return gVar == null ? DEFAULT : gVar.value().getComparator();
    }

    public static Method[] getDeclaredMethods(Class<?> cls) {
        Comparator comparatorA = a((si.g) cls.getAnnotation(si.g.class));
        Method[] declaredMethods = cls.getDeclaredMethods();
        if (comparatorA != null) {
            Arrays.sort(declaredMethods, comparatorA);
        }
        return declaredMethods;
    }
}
