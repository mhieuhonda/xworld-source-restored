package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static d f14167c = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f14168a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f14169b = new HashMap();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Map f14170a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map f14171b;

        public a(Map map) {
            this.f14171b = map;
            for (Map.Entry entry : map.entrySet()) {
                Lifecycle.Event event = (Lifecycle.Event) entry.getValue();
                List arrayList = (List) this.f14170a.get(event);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.f14170a.put(event, arrayList);
                }
                arrayList.add((b) entry.getKey());
            }
        }

        public static void b(List list, a0 a0Var, Lifecycle.Event event, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((b) list.get(size)).a(a0Var, event, obj);
                }
            }
        }

        public void a(a0 a0Var, Lifecycle.Event event, Object obj) {
            b((List) this.f14170a.get(event), a0Var, event, obj);
            b((List) this.f14170a.get(Lifecycle.Event.ON_ANY), a0Var, event, obj);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14172a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f14173b;

        public b(int i10, Method method) {
            this.f14172a = i10;
            this.f14173b = method;
            method.setAccessible(true);
        }

        public void a(a0 a0Var, Lifecycle.Event event, Object obj) {
            try {
                int i10 = this.f14172a;
                if (i10 == 0) {
                    this.f14173b.invoke(obj, null);
                } else if (i10 == 1) {
                    this.f14173b.invoke(obj, a0Var);
                } else {
                    if (i10 != 2) {
                        return;
                    }
                    this.f14173b.invoke(obj, a0Var, event);
                }
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(e10);
            } catch (InvocationTargetException e11) {
                throw new RuntimeException("Failed to call observer method", e11.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f14172a == bVar.f14172a && this.f14173b.getName().equals(bVar.f14173b.getName());
        }

        public int hashCode() {
            return (this.f14172a * 31) + this.f14173b.getName().hashCode();
        }
    }

    public final a a(Class cls, Method[] methodArr) {
        int i10;
        a aVarC;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (aVarC = c(superclass)) != null) {
            map.putAll(aVarC.f14171b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry entry : c(cls2).f14171b.entrySet()) {
                e(map, (b) entry.getKey(), (Lifecycle.Event) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = b(cls);
        }
        boolean z10 = false;
        for (Method method : methodArr) {
            m0 m0Var = (m0) method.getAnnotation(m0.class);
            if (m0Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i10 = 0;
                } else {
                    if (!a0.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i10 = 1;
                }
                Lifecycle.Event eventValue = m0Var.value();
                if (parameterTypes.length > 1) {
                    if (!Lifecycle.Event.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (eventValue != Lifecycle.Event.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i10 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                e(map, new b(i10, method), eventValue, cls);
                z10 = true;
            }
        }
        a aVar = new a(map);
        this.f14168a.put(cls, aVar);
        this.f14169b.put(cls, Boolean.valueOf(z10));
        return aVar;
    }

    public final Method[] b(Class cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e10) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e10);
        }
    }

    public a c(Class cls) {
        a aVar = (a) this.f14168a.get(cls);
        return aVar != null ? aVar : a(cls, null);
    }

    public boolean d(Class cls) {
        Boolean bool = (Boolean) this.f14169b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] methodArrB = b(cls);
        for (Method method : methodArrB) {
            if (((m0) method.getAnnotation(m0.class)) != null) {
                a(cls, methodArrB);
                return true;
            }
        }
        this.f14169b.put(cls, Boolean.FALSE);
        return false;
    }

    public final void e(Map map, b bVar, Lifecycle.Event event, Class cls) {
        Lifecycle.Event event2 = (Lifecycle.Event) map.get(bVar);
        if (event2 == null || event == event2) {
            if (event2 == null) {
                map.put(bVar, event);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + bVar.f14173b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + event2 + ", new value " + event);
    }
}
