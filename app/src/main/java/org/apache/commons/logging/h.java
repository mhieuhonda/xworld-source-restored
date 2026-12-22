package org.apache.commons.logging;

import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.security.AccessController;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Properties;

/* JADX INFO: loaded from: classes7.dex */
public abstract class h {
    public static final String DIAGNOSTICS_DEST_PROPERTY = "org.apache.commons.logging.diagnostics.dest";
    public static final String FACTORY_DEFAULT = "org.apache.commons.logging.impl.LogFactoryImpl";
    public static final String FACTORY_PROPERTIES = "commons-logging.properties";
    public static final String FACTORY_PROPERTY = "org.apache.commons.logging.LogFactory";
    public static final String HASHTABLE_IMPLEMENTATION_PROPERTY = "org.apache.commons.logging.LogFactory.HashtableImpl";
    public static final String PRIORITY_KEY = "priority";
    protected static final String SERVICE_ID = "META-INF/services/org.apache.commons.logging.LogFactory";
    public static final String TCCL_KEY = "use_tccl";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static PrintStream f34452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f34453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ClassLoader f34454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static /* synthetic */ Class f34455d;
    protected static Hashtable factories;
    protected static volatile h nullClassLoaderFactory;

    static {
        String strObjectId;
        Class clsC = f34455d;
        if (clsC == null) {
            clsC = c(FACTORY_PROPERTY);
            f34455d = clsC;
        }
        ClassLoader classLoader = getClassLoader(clsC);
        f34454c = classLoader;
        if (classLoader == null) {
            strObjectId = "BOOTLOADER";
        } else {
            try {
                strObjectId = objectId(classLoader);
            } catch (SecurityException unused) {
                strObjectId = "UNKNOWN";
            }
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[LogFactory from ");
        stringBuffer.append(strObjectId);
        stringBuffer.append("] ");
        f34453b = stringBuffer.toString();
        f34452a = m();
        Class clsC2 = f34455d;
        if (clsC2 == null) {
            clsC2 = c(FACTORY_PROPERTY);
            f34455d = clsC2;
        }
        n(clsC2);
        factories = d();
        if (isDiagnosticsEnabled()) {
            o("BOOTSTRAP COMPLETED");
        }
    }

    public static void b(ClassLoader classLoader, h hVar) {
        if (hVar != null) {
            if (classLoader == null) {
                nullClassLoaderFactory = hVar;
            } else {
                factories.put(classLoader, hVar);
            }
        }
    }

    public static /* synthetic */ Class c(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e10) {
            throw new NoClassDefFoundError(e10.getMessage());
        }
    }

    public static Object createFactory(String str, ClassLoader classLoader) {
        Class<?> clsLoadClass = null;
        try {
            if (classLoader != null) {
                try {
                    try {
                        clsLoadClass = classLoader.loadClass(str);
                        Class clsC = f34455d;
                        if (clsC == null) {
                            clsC = c(FACTORY_PROPERTY);
                            f34455d = clsC;
                        }
                        if (clsC.isAssignableFrom(clsLoadClass)) {
                            if (isDiagnosticsEnabled()) {
                                StringBuffer stringBuffer = new StringBuffer();
                                stringBuffer.append("Loaded class ");
                                stringBuffer.append(clsLoadClass.getName());
                                stringBuffer.append(" from classloader ");
                                stringBuffer.append(objectId(classLoader));
                                o(stringBuffer.toString());
                            }
                        } else if (isDiagnosticsEnabled()) {
                            StringBuffer stringBuffer2 = new StringBuffer();
                            stringBuffer2.append("Factory class ");
                            stringBuffer2.append(clsLoadClass.getName());
                            stringBuffer2.append(" loaded from classloader ");
                            stringBuffer2.append(objectId(clsLoadClass.getClassLoader()));
                            stringBuffer2.append(" does not extend '");
                            Class clsC2 = f34455d;
                            if (clsC2 == null) {
                                clsC2 = c(FACTORY_PROPERTY);
                                f34455d = clsC2;
                            }
                            stringBuffer2.append(clsC2.getName());
                            stringBuffer2.append("' as loaded by this classloader.");
                            o(stringBuffer2.toString());
                            p("[BAD CL TREE] ", classLoader);
                        }
                        return (h) clsLoadClass.newInstance();
                    } catch (NoClassDefFoundError e10) {
                        if (classLoader == f34454c) {
                            if (isDiagnosticsEnabled()) {
                                StringBuffer stringBuffer3 = new StringBuffer();
                                stringBuffer3.append("Class '");
                                stringBuffer3.append(str);
                                stringBuffer3.append("' cannot be loaded");
                                stringBuffer3.append(" via classloader ");
                                stringBuffer3.append(objectId(classLoader));
                                stringBuffer3.append(" - it depends on some other class that cannot be found.");
                                o(stringBuffer3.toString());
                            }
                            throw e10;
                        }
                    }
                } catch (ClassCastException unused) {
                    if (classLoader == f34454c) {
                        boolean zL = l(clsLoadClass);
                        StringBuffer stringBuffer4 = new StringBuffer();
                        stringBuffer4.append("The application has specified that a custom LogFactory implementation ");
                        stringBuffer4.append("should be used but Class '");
                        stringBuffer4.append(str);
                        stringBuffer4.append("' cannot be converted to '");
                        Class clsC3 = f34455d;
                        if (clsC3 == null) {
                            clsC3 = c(FACTORY_PROPERTY);
                            f34455d = clsC3;
                        }
                        stringBuffer4.append(clsC3.getName());
                        stringBuffer4.append("'. ");
                        if (zL) {
                            stringBuffer4.append("The conflict is caused by the presence of multiple LogFactory classes ");
                            stringBuffer4.append("in incompatible classloaders. ");
                            stringBuffer4.append("Background can be found in http://commons.apache.org/logging/tech.html. ");
                            stringBuffer4.append("If you have not explicitly specified a custom LogFactory then it is likely ");
                            stringBuffer4.append("that the container has set one without your knowledge. ");
                            stringBuffer4.append("In this case, consider using the commons-logging-adapters.jar file or ");
                            stringBuffer4.append("specifying the standard LogFactory from the command line. ");
                        } else {
                            stringBuffer4.append("Please check the custom implementation. ");
                        }
                        stringBuffer4.append("Help can be found @http://commons.apache.org/logging/troubleshooting.html.");
                        if (isDiagnosticsEnabled()) {
                            o(stringBuffer4.toString());
                        }
                        throw new ClassCastException(stringBuffer4.toString());
                    }
                } catch (ClassNotFoundException e11) {
                    if (classLoader == f34454c) {
                        if (isDiagnosticsEnabled()) {
                            StringBuffer stringBuffer5 = new StringBuffer();
                            stringBuffer5.append("Unable to locate any class called '");
                            stringBuffer5.append(str);
                            stringBuffer5.append("' via classloader ");
                            stringBuffer5.append(objectId(classLoader));
                            o(stringBuffer5.toString());
                        }
                        throw e11;
                    }
                }
            }
            if (isDiagnosticsEnabled()) {
                StringBuffer stringBuffer6 = new StringBuffer();
                stringBuffer6.append("Unable to load factory class via classloader ");
                stringBuffer6.append(objectId(classLoader));
                stringBuffer6.append(" - trying the classloader associated with this LogFactory.");
                o(stringBuffer6.toString());
            }
            return (h) Class.forName(str).newInstance();
        } catch (Exception e12) {
            if (isDiagnosticsEnabled()) {
                o("Unable to create LogFactory instance.");
            }
            if (clsLoadClass != null) {
                Class clsC4 = f34455d;
                if (clsC4 == null) {
                    clsC4 = c(FACTORY_PROPERTY);
                    f34455d = clsC4;
                }
                if (!clsC4.isAssignableFrom(clsLoadClass)) {
                    return new LogConfigurationException("The chosen LogFactory implementation does not extend LogFactory. Please check your configuration.", e12);
                }
            }
            return new LogConfigurationException(e12);
        }
    }

    public static final Hashtable d() {
        String strK;
        Hashtable hashtable = null;
        try {
            strK = k(HASHTABLE_IMPLEMENTATION_PROPERTY, null);
        } catch (SecurityException unused) {
            strK = null;
        }
        if (strK == null) {
            strK = "org.apache.commons.logging.impl.WeakHashtable";
        }
        try {
            hashtable = (Hashtable) Class.forName(strK).newInstance();
        } catch (Throwable th2) {
            handleThrowable(th2);
            if (!"org.apache.commons.logging.impl.WeakHashtable".equals(strK)) {
                if (isDiagnosticsEnabled()) {
                    o("[ERROR] LogFactory: Load of custom hashtable failed");
                } else {
                    System.err.println("[ERROR] LogFactory: Load of custom hashtable failed");
                }
            }
        }
        return hashtable == null ? new Hashtable() : hashtable;
    }

    public static ClassLoader directGetContextClassLoader() throws LogConfigurationException {
        try {
            return Thread.currentThread().getContextClassLoader();
        } catch (SecurityException unused) {
            return null;
        }
    }

    public static h e(ClassLoader classLoader) {
        return classLoader == null ? nullClassLoaderFactory : (h) factories.get(classLoader);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.Properties f(java.lang.ClassLoader r14, java.lang.String r15) {
        /*
            Method dump skipped, instruction units count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.logging.h.f(java.lang.ClassLoader, java.lang.String):java.util.Properties");
    }

    public static ClassLoader g() {
        return (ClassLoader) AccessController.doPrivileged(new b());
    }

    public static ClassLoader getClassLoader(Class cls) {
        try {
            return cls.getClassLoader();
        } catch (SecurityException e10) {
            if (isDiagnosticsEnabled()) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Unable to get classloader for class '");
                stringBuffer.append(cls);
                stringBuffer.append("' due to security restrictions - ");
                stringBuffer.append(e10.getMessage());
                o(stringBuffer.toString());
            }
            throw e10;
        }
    }

    public static ClassLoader getContextClassLoader() throws LogConfigurationException {
        return directGetContextClassLoader();
    }

    public static h getFactory() throws LogConfigurationException {
        BufferedReader bufferedReader;
        String property;
        ClassLoader classLoaderG = g();
        if (classLoaderG == null && isDiagnosticsEnabled()) {
            o("Context classloader is null.");
        }
        h hVarE = e(classLoaderG);
        if (hVarE != null) {
            return hVarE;
        }
        if (isDiagnosticsEnabled()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("[LOOKUP] LogFactory implementation requested for the first time for context classloader ");
            stringBuffer.append(objectId(classLoaderG));
            o(stringBuffer.toString());
            p("[LOOKUP] ", classLoaderG);
        }
        Properties propertiesF = f(classLoaderG, FACTORY_PROPERTIES);
        ClassLoader classLoader = (propertiesF == null || (property = propertiesF.getProperty(TCCL_KEY)) == null || Boolean.valueOf(property).booleanValue()) ? classLoaderG : f34454c;
        if (isDiagnosticsEnabled()) {
            o("[LOOKUP] Looking for system property [org.apache.commons.logging.LogFactory] to define the LogFactory subclass to use...");
        }
        try {
            String strK = k(FACTORY_PROPERTY, null);
            if (strK != null) {
                if (isDiagnosticsEnabled()) {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append("[LOOKUP] Creating an instance of LogFactory class '");
                    stringBuffer2.append(strK);
                    stringBuffer2.append("' as specified by system property ");
                    stringBuffer2.append(FACTORY_PROPERTY);
                    o(stringBuffer2.toString());
                }
                hVarE = newFactory(strK, classLoader, classLoaderG);
            } else if (isDiagnosticsEnabled()) {
                o("[LOOKUP] No system property [org.apache.commons.logging.LogFactory] defined.");
            }
        } catch (SecurityException e10) {
            if (isDiagnosticsEnabled()) {
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("[LOOKUP] A security exception occurred while trying to create an instance of the custom factory class: [");
                stringBuffer3.append(q(e10.getMessage()));
                stringBuffer3.append("]. Trying alternative implementations...");
                o(stringBuffer3.toString());
            }
        } catch (RuntimeException e11) {
            if (isDiagnosticsEnabled()) {
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append("[LOOKUP] An exception occurred while trying to create an instance of the custom factory class: [");
                stringBuffer4.append(q(e11.getMessage()));
                stringBuffer4.append("] as specified by a system property.");
                o(stringBuffer4.toString());
            }
            throw e11;
        }
        if (hVarE == null) {
            if (isDiagnosticsEnabled()) {
                o("[LOOKUP] Looking for a resource file of name [META-INF/services/org.apache.commons.logging.LogFactory] to define the LogFactory subclass to use...");
            }
            try {
                InputStream inputStreamI = i(classLoaderG, SERVICE_ID);
                if (inputStreamI != null) {
                    try {
                        bufferedReader = new BufferedReader(new InputStreamReader(inputStreamI, "UTF-8"));
                    } catch (UnsupportedEncodingException unused) {
                        bufferedReader = new BufferedReader(new InputStreamReader(inputStreamI));
                    }
                    String line = bufferedReader.readLine();
                    bufferedReader.close();
                    if (line != null && !"".equals(line)) {
                        if (isDiagnosticsEnabled()) {
                            StringBuffer stringBuffer5 = new StringBuffer();
                            stringBuffer5.append("[LOOKUP]  Creating an instance of LogFactory class ");
                            stringBuffer5.append(line);
                            stringBuffer5.append(" as specified by file '");
                            stringBuffer5.append(SERVICE_ID);
                            stringBuffer5.append("' which was present in the path of the context classloader.");
                            o(stringBuffer5.toString());
                        }
                        hVarE = newFactory(line, classLoader, classLoaderG);
                    }
                } else if (isDiagnosticsEnabled()) {
                    o("[LOOKUP] No resource file with name 'META-INF/services/org.apache.commons.logging.LogFactory' found.");
                }
            } catch (Exception e12) {
                if (isDiagnosticsEnabled()) {
                    StringBuffer stringBuffer6 = new StringBuffer();
                    stringBuffer6.append("[LOOKUP] A security exception occurred while trying to create an instance of the custom factory class: [");
                    stringBuffer6.append(q(e12.getMessage()));
                    stringBuffer6.append("]. Trying alternative implementations...");
                    o(stringBuffer6.toString());
                }
            }
        }
        if (hVarE == null) {
            if (propertiesF != null) {
                if (isDiagnosticsEnabled()) {
                    o("[LOOKUP] Looking in properties file for entry with key 'org.apache.commons.logging.LogFactory' to define the LogFactory subclass to use...");
                }
                String property2 = propertiesF.getProperty(FACTORY_PROPERTY);
                if (property2 != null) {
                    if (isDiagnosticsEnabled()) {
                        StringBuffer stringBuffer7 = new StringBuffer();
                        stringBuffer7.append("[LOOKUP] Properties file specifies LogFactory subclass '");
                        stringBuffer7.append(property2);
                        stringBuffer7.append("'");
                        o(stringBuffer7.toString());
                    }
                    hVarE = newFactory(property2, classLoader, classLoaderG);
                } else if (isDiagnosticsEnabled()) {
                    o("[LOOKUP] Properties file has no entry specifying LogFactory subclass.");
                }
            } else if (isDiagnosticsEnabled()) {
                o("[LOOKUP] No properties file available to determine LogFactory subclass from..");
            }
        }
        if (hVarE == null) {
            if (isDiagnosticsEnabled()) {
                o("[LOOKUP] Loading the default LogFactory implementation 'org.apache.commons.logging.impl.LogFactoryImpl' via the same classloader that loaded this LogFactory class (ie not looking in the context classloader).");
            }
            hVarE = newFactory(FACTORY_DEFAULT, f34454c, classLoaderG);
        }
        if (hVarE != null) {
            b(classLoaderG, hVarE);
            if (propertiesF != null) {
                Enumeration<?> enumerationPropertyNames = propertiesF.propertyNames();
                while (enumerationPropertyNames.hasMoreElements()) {
                    String str = (String) enumerationPropertyNames.nextElement();
                    hVarE.setAttribute(str, propertiesF.getProperty(str));
                }
            }
        }
        return hVarE;
    }

    public static a getLog(Class cls) throws LogConfigurationException {
        return getFactory().getInstance(cls);
    }

    public static Properties h(URL url) {
        return (Properties) AccessController.doPrivileged(new f(url));
    }

    public static void handleThrowable(Throwable th2) {
        if (th2 instanceof ThreadDeath) {
            throw ((ThreadDeath) th2);
        }
        if (th2 instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th2);
        }
    }

    public static InputStream i(ClassLoader classLoader, String str) {
        return (InputStream) AccessController.doPrivileged(new d(classLoader, str));
    }

    public static boolean isDiagnosticsEnabled() {
        return f34452a != null;
    }

    public static Enumeration j(ClassLoader classLoader, String str) {
        return (Enumeration) AccessController.doPrivileged(new e(classLoader, str));
    }

    public static String k(String str, String str2) {
        return (String) AccessController.doPrivileged(new g(str, str2));
    }

    public static boolean l(Class cls) {
        if (cls != null) {
            try {
                ClassLoader classLoader = cls.getClassLoader();
                if (classLoader == null) {
                    o("[CUSTOM LOG FACTORY] was loaded by the boot classloader");
                    return false;
                }
                p("[CUSTOM LOG FACTORY] ", classLoader);
                boolean zIsAssignableFrom = Class.forName("org.apache.commons.logging.h", false, classLoader).isAssignableFrom(cls);
                if (zIsAssignableFrom) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("[CUSTOM LOG FACTORY] ");
                    stringBuffer.append(cls.getName());
                    stringBuffer.append(" implements LogFactory but was loaded by an incompatible classloader.");
                    o(stringBuffer.toString());
                    return zIsAssignableFrom;
                }
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("[CUSTOM LOG FACTORY] ");
                stringBuffer2.append(cls.getName());
                stringBuffer2.append(" does not implement LogFactory.");
                o(stringBuffer2.toString());
                return zIsAssignableFrom;
            } catch (ClassNotFoundException unused) {
                o("[CUSTOM LOG FACTORY] LogFactory class cannot be loaded by classloader which loaded the custom LogFactory implementation. Is the custom factory in the right classloader?");
            } catch (LinkageError e10) {
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("[CUSTOM LOG FACTORY] LinkageError thrown whilst trying to determine whether the compatibility was caused by a classloader conflict: ");
                stringBuffer3.append(e10.getMessage());
                o(stringBuffer3.toString());
            } catch (SecurityException e11) {
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append("[CUSTOM LOG FACTORY] SecurityException thrown whilst trying to determine whether the compatibility was caused by a classloader conflict: ");
                stringBuffer4.append(e11.getMessage());
                o(stringBuffer4.toString());
            }
        }
        return false;
    }

    public static final void logRawDiagnostic(String str) {
        PrintStream printStream = f34452a;
        if (printStream != null) {
            printStream.println(str);
            f34452a.flush();
        }
    }

    public static PrintStream m() {
        try {
            String strK = k(DIAGNOSTICS_DEST_PROPERTY, null);
            if (strK == null) {
                return null;
            }
            return strK.equals("STDOUT") ? System.out : strK.equals("STDERR") ? System.err : new PrintStream(new FileOutputStream(strK, true));
        } catch (IOException | SecurityException unused) {
            return null;
        }
    }

    public static void n(Class cls) {
        if (isDiagnosticsEnabled()) {
            try {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("[ENV] Extension directories (java.ext.dir): ");
                stringBuffer.append(System.getProperty("java.ext.dir"));
                o(stringBuffer.toString());
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("[ENV] Application classpath (java.class.path): ");
                stringBuffer2.append(System.getProperty("java.class.path"));
                o(stringBuffer2.toString());
            } catch (SecurityException unused) {
                o("[ENV] Security setting prevent interrogation of system classpaths.");
            }
            String name = cls.getName();
            try {
                ClassLoader classLoader = getClassLoader(cls);
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("[ENV] Class ");
                stringBuffer3.append(name);
                stringBuffer3.append(" was loaded via classloader ");
                stringBuffer3.append(objectId(classLoader));
                o(stringBuffer3.toString());
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append("[ENV] Ancestry of classloader which loaded ");
                stringBuffer4.append(name);
                stringBuffer4.append(" is ");
                p(stringBuffer4.toString(), classLoader);
            } catch (SecurityException unused2) {
                StringBuffer stringBuffer5 = new StringBuffer();
                stringBuffer5.append("[ENV] Security forbids determining the classloader for ");
                stringBuffer5.append(name);
                o(stringBuffer5.toString());
            }
        }
    }

    public static h newFactory(String str, ClassLoader classLoader, ClassLoader classLoader2) throws LogConfigurationException {
        Object objDoPrivileged = AccessController.doPrivileged(new c(str, classLoader));
        if (objDoPrivileged instanceof LogConfigurationException) {
            LogConfigurationException logConfigurationException = (LogConfigurationException) objDoPrivileged;
            if (!isDiagnosticsEnabled()) {
                throw logConfigurationException;
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("An error occurred while loading the factory class:");
            stringBuffer.append(logConfigurationException.getMessage());
            o(stringBuffer.toString());
            throw logConfigurationException;
        }
        if (isDiagnosticsEnabled()) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("Created object ");
            stringBuffer2.append(objectId(objDoPrivileged));
            stringBuffer2.append(" to manage classloader ");
            stringBuffer2.append(objectId(classLoader2));
            o(stringBuffer2.toString());
        }
        return (h) objDoPrivileged;
    }

    public static final void o(String str) {
        PrintStream printStream = f34452a;
        if (printStream != null) {
            printStream.print(f34453b);
            f34452a.println(str);
            f34452a.flush();
        }
    }

    public static String objectId(Object obj) {
        if (obj == null) {
            return kotlinx.serialization.json.internal.b.NULL;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(obj.getClass().getName());
        stringBuffer.append("@");
        stringBuffer.append(System.identityHashCode(obj));
        return stringBuffer.toString();
    }

    public static void p(String str, ClassLoader classLoader) {
        if (isDiagnosticsEnabled()) {
            if (classLoader != null) {
                String string = classLoader.toString();
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(str);
                stringBuffer.append(objectId(classLoader));
                stringBuffer.append(" == '");
                stringBuffer.append(string);
                stringBuffer.append("'");
                o(stringBuffer.toString());
            }
            try {
                ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
                if (classLoader != null) {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append(str);
                    stringBuffer2.append("ClassLoader tree:");
                    StringBuffer stringBuffer3 = new StringBuffer(stringBuffer2.toString());
                    do {
                        stringBuffer3.append(objectId(classLoader));
                        if (classLoader == systemClassLoader) {
                            stringBuffer3.append(" (SYSTEM) ");
                        }
                        try {
                            classLoader = classLoader.getParent();
                            stringBuffer3.append(" --> ");
                        } catch (SecurityException unused) {
                            stringBuffer3.append(" --> SECRET");
                        }
                    } while (classLoader != null);
                    stringBuffer3.append("BOOT");
                    o(stringBuffer3.toString());
                }
            } catch (SecurityException unused2) {
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append(str);
                stringBuffer4.append("Security forbids determining the system classloader.");
                o(stringBuffer4.toString());
            }
        }
    }

    public static String q(String str) {
        if (str == null) {
            return null;
        }
        return str.trim();
    }

    public static void release(ClassLoader classLoader) {
        if (isDiagnosticsEnabled()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Releasing factory for classloader ");
            stringBuffer.append(objectId(classLoader));
            o(stringBuffer.toString());
        }
        Hashtable hashtable = factories;
        synchronized (hashtable) {
            try {
                if (classLoader != null) {
                    h hVar = (h) hashtable.get(classLoader);
                    if (hVar != null) {
                        hVar.release();
                        hashtable.remove(classLoader);
                    }
                } else if (nullClassLoaderFactory != null) {
                    nullClassLoaderFactory.release();
                    nullClassLoaderFactory = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void releaseAll() {
        if (isDiagnosticsEnabled()) {
            o("Releasing factory for all classloaders.");
        }
        Hashtable hashtable = factories;
        synchronized (hashtable) {
            try {
                Enumeration enumerationElements = hashtable.elements();
                while (enumerationElements.hasMoreElements()) {
                    ((h) enumerationElements.nextElement()).release();
                }
                hashtable.clear();
                if (nullClassLoaderFactory != null) {
                    nullClassLoaderFactory.release();
                    nullClassLoaderFactory = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract Object getAttribute(String str);

    public abstract String[] getAttributeNames();

    public abstract a getInstance(Class cls) throws LogConfigurationException;

    public abstract a getInstance(String str) throws LogConfigurationException;

    public abstract void release();

    public abstract void removeAttribute(String str);

    public abstract void setAttribute(String str, Object obj);

    public static a getLog(String str) throws LogConfigurationException {
        return getFactory().getInstance(str);
    }

    public static h newFactory(String str, ClassLoader classLoader) {
        return newFactory(str, classLoader, null);
    }
}
