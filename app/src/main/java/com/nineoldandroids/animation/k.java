package com.nineoldandroids.animation;

import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes5.dex */
public class k implements Cloneable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final l f19663j = new e();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final l f19664k = new com.nineoldandroids.animation.c();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Class[] f19665l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static Class[] f19666m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static Class[] f19667n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final HashMap f19668o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final HashMap f19669p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f19670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Method f19671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Method f19672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Class f19673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f19674e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ReentrantReadWriteLock f19675f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object[] f19676g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public l f19677h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f19678i;
    protected d8.c mProperty;

    static {
        Class cls = Float.TYPE;
        Class cls2 = Double.TYPE;
        Class cls3 = Integer.TYPE;
        f19665l = new Class[]{cls, Float.class, cls2, cls3, Double.class, Integer.class};
        f19666m = new Class[]{cls3, Integer.class, cls, cls2, Float.class, Double.class};
        f19667n = new Class[]{cls2, Double.class, cls, cls3, Float.class, Integer.class};
        f19668o = new HashMap();
        f19669p = new HashMap();
    }

    public static String c(String str, String str2) {
        if (str2 == null || str2.length() == 0) {
            return str;
        }
        return str + Character.toUpperCase(str2.charAt(0)) + str2.substring(1);
    }

    public static k ofFloat(String str, float... fArr) {
        return new b(str, fArr);
    }

    public static k ofInt(String str, int... iArr) {
        return new c(str, iArr);
    }

    public static k ofKeyframe(String str, g... gVarArr) {
        h hVarOfKeyframe = h.ofKeyframe(gVarArr);
        if (hVarOfKeyframe instanceof f) {
            return new c(str, (f) hVarOfKeyframe);
        }
        if (hVarOfKeyframe instanceof d) {
            return new b(str, (d) hVarOfKeyframe);
        }
        k kVar = new k(str);
        kVar.f19674e = hVarOfKeyframe;
        kVar.f19673d = gVarArr[0].getType();
        return kVar;
    }

    public static k ofObject(String str, l lVar, Object... objArr) {
        k kVar = new k(str);
        kVar.setObjectValues(objArr);
        kVar.setEvaluator(lVar);
        return kVar;
    }

    public void a(float f10) {
        this.f19678i = this.f19674e.getValue(f10);
    }

    public Object b() {
        return this.f19678i;
    }

    public final Method d(Class cls, String str, Class cls2) {
        String strC = c(str, this.f19670a);
        Method declaredMethod = null;
        if (cls2 == null) {
            try {
                return cls.getMethod(strC, null);
            } catch (NoSuchMethodException e10) {
                try {
                    declaredMethod = cls.getDeclaredMethod(strC, null);
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                } catch (NoSuchMethodException unused) {
                    Log.e("PropertyValuesHolder", "Couldn't find no-arg method for property " + this.f19670a + ": " + e10);
                    return declaredMethod;
                }
            }
        }
        for (Class<?> cls3 : this.f19673d.equals(Float.class) ? f19665l : this.f19673d.equals(Integer.class) ? f19666m : this.f19673d.equals(Double.class) ? f19667n : new Class[]{this.f19673d}) {
            Class<?>[] clsArr = {cls3};
            try {
                try {
                    Method method = cls.getMethod(strC, clsArr);
                    this.f19673d = cls3;
                    return method;
                } catch (NoSuchMethodException unused2) {
                    declaredMethod = cls.getDeclaredMethod(strC, clsArr);
                    declaredMethod.setAccessible(true);
                    this.f19673d = cls3;
                    return declaredMethod;
                }
            } catch (NoSuchMethodException unused3) {
            }
        }
        Log.e("PropertyValuesHolder", "Couldn't find setter/getter for property " + this.f19670a + " with value type " + this.f19673d);
        return declaredMethod;
    }

    public void e() {
        if (this.f19677h == null) {
            Class cls = this.f19673d;
            this.f19677h = cls == Integer.class ? f19663j : cls == Float.class ? f19664k : null;
        }
        l lVar = this.f19677h;
        if (lVar != null) {
            this.f19674e.setEvaluator(lVar);
        }
    }

    public void f(Object obj) {
        d8.c cVar = this.mProperty;
        if (cVar != null) {
            cVar.set(obj, b());
        }
        if (this.f19671b != null) {
            try {
                this.f19676g[0] = b();
                this.f19671b.invoke(obj, this.f19676g);
            } catch (IllegalAccessException e10) {
                Log.e("PropertyValuesHolder", e10.toString());
            } catch (InvocationTargetException e11) {
                Log.e("PropertyValuesHolder", e11.toString());
            }
        }
    }

    public void g(Object obj) {
        m(obj, (g) this.f19674e.f19645e.get(r0.size() - 1));
    }

    public String getPropertyName() {
        return this.f19670a;
    }

    public final void h(Class cls) {
        this.f19672c = k(cls, f19669p, "get", null);
    }

    public void i(Class cls) {
        this.f19671b = k(cls, f19668o, "set", this.f19673d);
    }

    public void j(Object obj) {
        d8.c cVar = this.mProperty;
        if (cVar != null) {
            try {
                cVar.get(obj);
                for (g gVar : this.f19674e.f19645e) {
                    if (!gVar.hasValue()) {
                        gVar.setValue(this.mProperty.get(obj));
                    }
                }
                return;
            } catch (ClassCastException unused) {
                Log.e("PropertyValuesHolder", "No such property (" + this.mProperty.getName() + ") on target object " + obj + ". Trying reflection instead");
                this.mProperty = null;
            }
        }
        Class<?> cls = obj.getClass();
        if (this.f19671b == null) {
            i(cls);
        }
        for (g gVar2 : this.f19674e.f19645e) {
            if (!gVar2.hasValue()) {
                if (this.f19672c == null) {
                    h(cls);
                }
                try {
                    gVar2.setValue(this.f19672c.invoke(obj, null));
                } catch (IllegalAccessException e10) {
                    Log.e("PropertyValuesHolder", e10.toString());
                } catch (InvocationTargetException e11) {
                    Log.e("PropertyValuesHolder", e11.toString());
                }
            }
        }
    }

    public final Method k(Class cls, HashMap map, String str, Class cls2) {
        try {
            this.f19675f.writeLock().lock();
            HashMap map2 = (HashMap) map.get(cls);
            Method methodD = map2 != null ? (Method) map2.get(this.f19670a) : null;
            if (methodD == null) {
                methodD = d(cls, str, cls2);
                if (map2 == null) {
                    map2 = new HashMap();
                    map.put(cls, map2);
                }
                map2.put(this.f19670a, methodD);
            }
            this.f19675f.writeLock().unlock();
            return methodD;
        } catch (Throwable th2) {
            this.f19675f.writeLock().unlock();
            throw th2;
        }
    }

    public void l(Object obj) {
        m(obj, (g) this.f19674e.f19645e.get(0));
    }

    public final void m(Object obj, g gVar) {
        d8.c cVar = this.mProperty;
        if (cVar != null) {
            gVar.setValue(cVar.get(obj));
        }
        try {
            if (this.f19672c == null) {
                h(obj.getClass());
            }
            gVar.setValue(this.f19672c.invoke(obj, null));
        } catch (IllegalAccessException e10) {
            Log.e("PropertyValuesHolder", e10.toString());
        } catch (InvocationTargetException e11) {
            Log.e("PropertyValuesHolder", e11.toString());
        }
    }

    public void setEvaluator(l lVar) {
        this.f19677h = lVar;
        this.f19674e.setEvaluator(lVar);
    }

    public void setFloatValues(float... fArr) {
        this.f19673d = Float.TYPE;
        this.f19674e = h.ofFloat(fArr);
    }

    public void setIntValues(int... iArr) {
        this.f19673d = Integer.TYPE;
        this.f19674e = h.ofInt(iArr);
    }

    public void setKeyframes(g... gVarArr) {
        int length = gVarArr.length;
        g[] gVarArr2 = new g[Math.max(length, 2)];
        this.f19673d = gVarArr[0].getType();
        for (int i10 = 0; i10 < length; i10++) {
            gVarArr2[i10] = gVarArr[i10];
        }
        this.f19674e = new h(gVarArr2);
    }

    public void setObjectValues(Object... objArr) {
        this.f19673d = objArr[0].getClass();
        this.f19674e = h.ofObject(objArr);
    }

    public void setProperty(d8.c cVar) {
        this.mProperty = cVar;
    }

    public void setPropertyName(String str) {
        this.f19670a = str;
    }

    public String toString() {
        return this.f19670a + ": " + this.f19674e.toString();
    }

    public static class b extends k {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public d8.a f19679q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public d f19680r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public float f19681s;

        public b(String str, d dVar) {
            super(str);
            this.f19673d = Float.TYPE;
            this.f19674e = dVar;
            this.f19680r = dVar;
        }

        @Override // com.nineoldandroids.animation.k
        public void a(float f10) {
            this.f19681s = this.f19680r.getFloatValue(f10);
        }

        @Override // com.nineoldandroids.animation.k
        public Object b() {
            return Float.valueOf(this.f19681s);
        }

        @Override // com.nineoldandroids.animation.k
        public void f(Object obj) {
            d8.a aVar = this.f19679q;
            if (aVar != null) {
                aVar.setValue(obj, this.f19681s);
                return;
            }
            d8.c cVar = this.mProperty;
            if (cVar != null) {
                cVar.set(obj, Float.valueOf(this.f19681s));
                return;
            }
            if (this.f19671b != null) {
                try {
                    this.f19676g[0] = Float.valueOf(this.f19681s);
                    this.f19671b.invoke(obj, this.f19676g);
                } catch (IllegalAccessException e10) {
                    Log.e("PropertyValuesHolder", e10.toString());
                } catch (InvocationTargetException e11) {
                    Log.e("PropertyValuesHolder", e11.toString());
                }
            }
        }

        @Override // com.nineoldandroids.animation.k
        public void i(Class cls) {
            if (this.mProperty != null) {
                return;
            }
            super.i(cls);
        }

        @Override // com.nineoldandroids.animation.k
        public void setFloatValues(float... fArr) {
            super.setFloatValues(fArr);
            this.f19680r = (d) this.f19674e;
        }

        @Override // com.nineoldandroids.animation.k
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public b mo4221clone() {
            b bVar = (b) super.mo4221clone();
            bVar.f19680r = (d) bVar.f19674e;
            return bVar;
        }

        public b(d8.c cVar, d dVar) {
            super(cVar);
            this.f19673d = Float.TYPE;
            this.f19674e = dVar;
            this.f19680r = dVar;
            if (cVar instanceof d8.a) {
                this.f19679q = (d8.a) this.mProperty;
            }
        }

        public b(String str, float... fArr) {
            super(str);
            setFloatValues(fArr);
        }

        public b(d8.c cVar, float... fArr) {
            super(cVar);
            setFloatValues(fArr);
            if (cVar instanceof d8.a) {
                this.f19679q = (d8.a) this.mProperty;
            }
        }
    }

    public static class c extends k {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public d8.b f19682q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public f f19683r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f19684s;

        public c(String str, f fVar) {
            super(str);
            this.f19673d = Integer.TYPE;
            this.f19674e = fVar;
            this.f19683r = fVar;
        }

        @Override // com.nineoldandroids.animation.k
        public void a(float f10) {
            this.f19684s = this.f19683r.getIntValue(f10);
        }

        @Override // com.nineoldandroids.animation.k
        public Object b() {
            return Integer.valueOf(this.f19684s);
        }

        @Override // com.nineoldandroids.animation.k
        public void f(Object obj) {
            d8.b bVar = this.f19682q;
            if (bVar != null) {
                bVar.setValue(obj, this.f19684s);
                return;
            }
            d8.c cVar = this.mProperty;
            if (cVar != null) {
                cVar.set(obj, Integer.valueOf(this.f19684s));
                return;
            }
            if (this.f19671b != null) {
                try {
                    this.f19676g[0] = Integer.valueOf(this.f19684s);
                    this.f19671b.invoke(obj, this.f19676g);
                } catch (IllegalAccessException e10) {
                    Log.e("PropertyValuesHolder", e10.toString());
                } catch (InvocationTargetException e11) {
                    Log.e("PropertyValuesHolder", e11.toString());
                }
            }
        }

        @Override // com.nineoldandroids.animation.k
        public void i(Class cls) {
            if (this.mProperty != null) {
                return;
            }
            super.i(cls);
        }

        @Override // com.nineoldandroids.animation.k
        public void setIntValues(int... iArr) {
            super.setIntValues(iArr);
            this.f19683r = (f) this.f19674e;
        }

        @Override // com.nineoldandroids.animation.k
        /* JADX INFO: renamed from: clone */
        public c mo4221clone() {
            c cVar = (c) super.mo4221clone();
            cVar.f19683r = (f) cVar.f19674e;
            return cVar;
        }

        public c(d8.c cVar, f fVar) {
            super(cVar);
            this.f19673d = Integer.TYPE;
            this.f19674e = fVar;
            this.f19683r = fVar;
            if (cVar instanceof d8.b) {
                this.f19682q = (d8.b) this.mProperty;
            }
        }

        public c(String str, int... iArr) {
            super(str);
            setIntValues(iArr);
        }

        public c(d8.c cVar, int... iArr) {
            super(cVar);
            setIntValues(iArr);
            if (cVar instanceof d8.b) {
                this.f19682q = (d8.b) this.mProperty;
            }
        }
    }

    public static k ofFloat(d8.c cVar, float... fArr) {
        return new b(cVar, fArr);
    }

    public static k ofInt(d8.c cVar, int... iArr) {
        return new c(cVar, iArr);
    }

    @Override // 
    /* JADX INFO: renamed from: clone */
    public k mo4221clone() {
        try {
            k kVar = (k) super.clone();
            kVar.f19670a = this.f19670a;
            kVar.mProperty = this.mProperty;
            kVar.f19674e = this.f19674e.mo4219clone();
            kVar.f19677h = this.f19677h;
            return kVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public k(String str) {
        this.f19671b = null;
        this.f19672c = null;
        this.f19674e = null;
        this.f19675f = new ReentrantReadWriteLock();
        this.f19676g = new Object[1];
        this.f19670a = str;
    }

    public static <V> k ofObject(d8.c cVar, l lVar, V... vArr) {
        k kVar = new k(cVar);
        kVar.setObjectValues(vArr);
        kVar.setEvaluator(lVar);
        return kVar;
    }

    public static k ofKeyframe(d8.c cVar, g... gVarArr) {
        h hVarOfKeyframe = h.ofKeyframe(gVarArr);
        if (hVarOfKeyframe instanceof f) {
            return new c(cVar, (f) hVarOfKeyframe);
        }
        if (hVarOfKeyframe instanceof d) {
            return new b(cVar, (d) hVarOfKeyframe);
        }
        k kVar = new k(cVar);
        kVar.f19674e = hVarOfKeyframe;
        kVar.f19673d = gVarArr[0].getType();
        return kVar;
    }

    public k(d8.c cVar) {
        this.f19671b = null;
        this.f19672c = null;
        this.f19674e = null;
        this.f19675f = new ReentrantReadWriteLock();
        this.f19676g = new Object[1];
        this.mProperty = cVar;
        if (cVar != null) {
            this.f19670a = cVar.getName();
        }
    }
}
