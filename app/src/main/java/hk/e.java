package hk;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.helpers.g;
import org.slf4j.helpers.i;
import org.slf4j.helpers.k;
import org.slf4j.helpers.m;
import org.slf4j.spi.f;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile int f25520a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile f f25524e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f25521b = new k();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f25522c = new g();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f25523d = m.safeGetBooleanSystemProperty("slf4j.detectLoggerNameMismatch");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String[] f25525f = {"2.0"};

    public static final void a() {
        try {
            List listG = g();
            r(listG);
            if (listG == null || listG.isEmpty()) {
                f25520a = 4;
                m.report("No SLF4J providers were found.");
                m.report("Defaulting to no-operation (NOP) logger implementation");
                m.report("See http://www.slf4j.org/codes.html#noProviders for further details.");
                q(f());
            } else {
                f25524e = (f) listG.get(0);
                f25524e.initialize();
                f25520a = 3;
                p(listG);
            }
            m();
        } catch (Exception e10) {
            e(e10);
            throw new IllegalStateException("Unexpected initialization failure", e10);
        }
    }

    public static void b(org.slf4j.event.e eVar, int i10) {
        if (eVar.getLogger().isDelegateEventAware()) {
            c(i10);
        } else {
            if (eVar.getLogger().isDelegateNOP()) {
                return;
            }
            d();
        }
    }

    public static void c(int i10) {
        m.report("A number (" + i10 + ") of logging calls during the initialization phase have been intercepted and are");
        m.report("now being replayed. These are subject to the filtering rules of the underlying logging system.");
        m.report("See also http://www.slf4j.org/codes.html#replay");
    }

    public static void d() {
        m.report("The following set of substitute loggers may have been accessed");
        m.report("during the initialization phase. Logging calls during this");
        m.report("phase were not honored. However, subsequent logging calls to these");
        m.report("loggers will work as normally expected.");
        m.report("See also http://www.slf4j.org/codes.html#substituteLogger");
    }

    public static void e(Throwable th2) {
        f25520a = 2;
        m.report("Failed to instantiate SLF4J LoggerFactory", th2);
    }

    public static Set f() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            ClassLoader classLoader = e.class.getClassLoader();
            Enumeration<URL> systemResources = classLoader == null ? ClassLoader.getSystemResources("org/slf4j/impl/StaticLoggerBinder.class") : classLoader.getResources("org/slf4j/impl/StaticLoggerBinder.class");
            while (systemResources.hasMoreElements()) {
                linkedHashSet.add(systemResources.nextElement());
            }
            return linkedHashSet;
        } catch (IOException e10) {
            m.report("Error getting resources from path", e10);
            return linkedHashSet;
        }
    }

    public static List g() {
        ServiceLoader serviceLoaderLoad = ServiceLoader.load(f.class);
        ArrayList arrayList = new ArrayList();
        Iterator it = serviceLoaderLoad.iterator();
        while (it.hasNext()) {
            arrayList.add((f) it.next());
        }
        return arrayList;
    }

    public static a getILoggerFactory() {
        return i().getLoggerFactory();
    }

    public static d getLogger(String str) {
        return getILoggerFactory().getLogger(str);
    }

    public static void h() {
        k kVar = f25521b;
        synchronized (kVar) {
            try {
                kVar.getSubstituteLoggerFactory().postInitialization();
                for (i iVar : kVar.getSubstituteLoggerFactory().getLoggers()) {
                    iVar.setDelegate(getLogger(iVar.getName()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static f i() {
        if (f25520a == 0) {
            synchronized (e.class) {
                try {
                    if (f25520a == 0) {
                        f25520a = 1;
                        l();
                    }
                } finally {
                }
            }
        }
        int i10 = f25520a;
        if (i10 == 1) {
            return f25521b;
        }
        if (i10 == 2) {
            throw new IllegalStateException("org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also http://www.slf4j.org/codes.html#unsuccessfulInit");
        }
        if (i10 == 3) {
            return f25524e;
        }
        if (i10 == 4) {
            return f25522c;
        }
        throw new IllegalStateException("Unreachable code");
    }

    public static boolean j(List list) {
        return list.size() > 1;
    }

    public static boolean k(Class cls, Class cls2) {
        return !cls2.isAssignableFrom(cls);
    }

    public static final void l() {
        a();
        if (f25520a == 3) {
            s();
        }
    }

    public static void m() {
        h();
        n();
        f25521b.getSubstituteLoggerFactory().clear();
    }

    public static void n() {
        LinkedBlockingQueue<org.slf4j.event.e> eventQueue = f25521b.getSubstituteLoggerFactory().getEventQueue();
        int size = eventQueue.size();
        ArrayList<org.slf4j.event.e> arrayList = new ArrayList(128);
        int i10 = 0;
        while (eventQueue.drainTo(arrayList, 128) != 0) {
            for (org.slf4j.event.e eVar : arrayList) {
                o(eVar);
                int i11 = i10 + 1;
                if (i10 == 0) {
                    b(eVar, size);
                }
                i10 = i11;
            }
            arrayList.clear();
        }
    }

    public static void o(org.slf4j.event.e eVar) {
        if (eVar == null) {
            return;
        }
        i logger = eVar.getLogger();
        String name = logger.getName();
        if (logger.isDelegateNull()) {
            throw new IllegalStateException("Delegate logger cannot be null at this state.");
        }
        if (logger.isDelegateNOP()) {
            return;
        }
        if (logger.isDelegateEventAware()) {
            logger.log(eVar);
        } else {
            m.report(name);
        }
    }

    public static void p(List list) {
        if (list.isEmpty() || !j(list)) {
            return;
        }
        m.report("Actual provider is of type [" + list.get(0) + "]");
    }

    public static void q(Set set) {
        if (set.isEmpty()) {
            return;
        }
        m.report("Class path contains SLF4J bindings targeting slf4j-api versions prior to 1.8.");
        Iterator it = set.iterator();
        while (it.hasNext()) {
            m.report("Ignoring binding found at [" + ((URL) it.next()) + "]");
        }
        m.report("See http://www.slf4j.org/codes.html#ignoredBindings for an explanation.");
    }

    public static void r(List list) {
        if (j(list)) {
            m.report("Class path contains multiple SLF4J providers.");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                m.report("Found provider [" + ((f) it.next()) + "]");
            }
            m.report("See http://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }

    public static final void s() {
        try {
            String requestedApiVersion = f25524e.getRequestedApiVersion();
            boolean z10 = false;
            for (String str : f25525f) {
                if (requestedApiVersion.startsWith(str)) {
                    z10 = true;
                }
            }
            if (z10) {
                return;
            }
            m.report("The requested version " + requestedApiVersion + " by your slf4j binding is not compatible with " + Arrays.asList(f25525f).toString());
            m.report("See http://www.slf4j.org/codes.html#version_mismatch for further details.");
        } catch (NoSuchFieldError unused) {
        } catch (Throwable th2) {
            m.report("Unexpected problem occured during version sanity check", th2);
        }
    }

    public static d getLogger(Class<?> cls) {
        Class<?> callingClass;
        d logger = getLogger(cls.getName());
        if (f25523d && (callingClass = m.getCallingClass()) != null && k(cls, callingClass)) {
            m.report(String.format("Detected logger name mismatch. Given name: \"%s\"; computed name: \"%s\".", logger.getName(), callingClass.getName()));
            m.report("See http://www.slf4j.org/codes.html#loggerNameMismatch for an explanation");
        }
        return logger;
    }
}
