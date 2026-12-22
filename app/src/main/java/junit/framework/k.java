package junit.framework;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

/* JADX INFO: loaded from: classes6.dex */
public class k implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f29813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Vector f29814b;

    public static class a extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f29815b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2) {
            super(str);
            this.f29815b = str2;
        }

        @Override // junit.framework.g
        public void runTest() {
            g.fail(this.f29815b);
        }
    }

    public k() {
        this.f29814b = new Vector(10);
    }

    public static String c(Throwable th2) {
        StringWriter stringWriter = new StringWriter();
        th2.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public static f createTest(Class<?> cls, String str) {
        Object objNewInstance;
        try {
            Constructor<?> testConstructor = getTestConstructor(cls);
            try {
                if (testConstructor.getParameterTypes().length == 0) {
                    objNewInstance = testConstructor.newInstance(null);
                    if (objNewInstance instanceof g) {
                        ((g) objNewInstance).setName(str);
                    }
                } else {
                    objNewInstance = testConstructor.newInstance(str);
                }
                return (f) objNewInstance;
            } catch (IllegalAccessException e10) {
                return warning("Cannot access test case: " + str + " (" + c(e10) + ")");
            } catch (InstantiationException e11) {
                return warning("Cannot instantiate test case: " + str + " (" + c(e11) + ")");
            } catch (InvocationTargetException e12) {
                return warning("Exception in constructor: " + str + " (" + c(e12.getTargetException()) + ")");
            }
        } catch (NoSuchMethodException unused) {
            return warning("Class " + cls.getName() + " has no public constructor TestCase(String name) or TestCase()");
        }
    }

    public static Constructor<?> getTestConstructor(Class<?> cls) throws NoSuchMethodException {
        try {
            return cls.getConstructor(String.class);
        } catch (NoSuchMethodException unused) {
            return cls.getConstructor(null);
        }
    }

    public static f warning(String str) {
        return new a("warning", str);
    }

    public final void a(Method method, List list, Class cls) {
        String name = method.getName();
        if (list.contains(name)) {
            return;
        }
        if (d(method)) {
            list.add(name);
            addTest(createTest(cls, name));
        } else if (e(method)) {
            addTest(warning("Test method isn't public: " + method.getName() + "(" + cls.getCanonicalName() + ")"));
        }
    }

    public void addTest(f fVar) {
        this.f29814b.add(fVar);
    }

    public void addTestSuite(Class<? extends g> cls) {
        addTest(new k(cls));
    }

    public final void b(Class cls) {
        this.f29813a = cls.getName();
        try {
            getTestConstructor(cls);
            if (!Modifier.isPublic(cls.getModifiers())) {
                addTest(warning("Class " + cls.getName() + " is not public"));
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Class superclass = cls; f.class.isAssignableFrom(superclass); superclass = superclass.getSuperclass()) {
                for (Method method : ti.f.getDeclaredMethods(superclass)) {
                    a(method, arrayList, cls);
                }
            }
            if (this.f29814b.size() == 0) {
                addTest(warning("No tests found in " + cls.getName()));
            }
        } catch (NoSuchMethodException unused) {
            addTest(warning("Class " + cls.getName() + " has no public constructor TestCase(String name) or TestCase()"));
        }
    }

    @Override // junit.framework.f
    public int countTestCases() {
        Iterator it = this.f29814b.iterator();
        int iCountTestCases = 0;
        while (it.hasNext()) {
            iCountTestCases += ((f) it.next()).countTestCases();
        }
        return iCountTestCases;
    }

    public final boolean d(Method method) {
        return e(method) && Modifier.isPublic(method.getModifiers());
    }

    public final boolean e(Method method) {
        return method.getParameterTypes().length == 0 && method.getName().startsWith("test") && method.getReturnType().equals(Void.TYPE);
    }

    public final f f(Class cls) {
        if (g.class.isAssignableFrom(cls)) {
            return new k((Class<?>) cls.asSubclass(g.class));
        }
        return warning(cls.getCanonicalName() + " does not extend TestCase");
    }

    public String getName() {
        return this.f29813a;
    }

    @Override // junit.framework.f
    public void run(j jVar) {
        for (f fVar : this.f29814b) {
            if (jVar.shouldStop()) {
                return;
            } else {
                runTest(fVar, jVar);
            }
        }
    }

    public void runTest(f fVar, j jVar) {
        fVar.run(jVar);
    }

    public void setName(String str) {
        this.f29813a = str;
    }

    public f testAt(int i10) {
        return (f) this.f29814b.get(i10);
    }

    public int testCount() {
        return this.f29814b.size();
    }

    public Enumeration<f> tests() {
        return this.f29814b.elements();
    }

    public String toString() {
        return getName() != null ? getName() : super.toString();
    }

    public k(Class<?> cls) {
        this.f29814b = new Vector(10);
        b(cls);
    }

    public k(Class<? extends g> cls, String str) {
        this(cls);
        setName(str);
    }

    public k(String str) {
        this.f29814b = new Vector(10);
        setName(str);
    }

    public k(Class<?>... clsArr) {
        this.f29814b = new Vector(10);
        for (Class<?> cls : clsArr) {
            addTest(f(cls));
        }
    }

    public k(Class<? extends g>[] clsArr, String str) {
        this(clsArr);
        setName(str);
    }
}
