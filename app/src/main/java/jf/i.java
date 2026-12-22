package jf;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: classes7.dex */
public class i {
    public static final String PROPERTY_MODULE = "info.module";
    public static final String PROPERTY_RELEASE = "info.release";
    public static final String PROPERTY_TIMESTAMP = "info.timestamp";
    public static final String UNAVAILABLE = "UNAVAILABLE";
    public static final String VERSION_PROPERTY_FILE = "version.properties";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f29700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f29702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f29703e;

    public i(String str, String str2, String str3, String str4, String str5) {
        a.notNull(str, "Package identifier");
        this.f29699a = str;
        this.f29700b = str2 == null ? UNAVAILABLE : str2;
        this.f29701c = str3 == null ? UNAVAILABLE : str3;
        this.f29702d = str4 == null ? UNAVAILABLE : str4;
        this.f29703e = str5 == null ? UNAVAILABLE : str5;
    }

    public static i fromMap(String str, Map<?, ?> map, ClassLoader classLoader) {
        String str2;
        String str3;
        String str4;
        a.notNull(str, "Package identifier");
        if (map != null) {
            String str5 = (String) map.get(PROPERTY_MODULE);
            if (str5 != null && str5.length() < 1) {
                str5 = null;
            }
            String str6 = (String) map.get(PROPERTY_RELEASE);
            if (str6 != null && (str6.length() < 1 || str6.equals("${pom.version}"))) {
                str6 = null;
            }
            String str7 = (String) map.get(PROPERTY_TIMESTAMP);
            str4 = (str7 == null || (str7.length() >= 1 && !str7.equals("${mvn.timestamp}"))) ? str7 : null;
            str2 = str5;
            str3 = str6;
        } else {
            str2 = null;
            str3 = null;
            str4 = null;
        }
        return new i(str, str2, str3, str4, classLoader != null ? classLoader.toString() : null);
    }

    public static String getUserAgent(String str, String str2, Class<?> cls) {
        i iVarLoadVersionInfo = loadVersionInfo(str2, cls.getClassLoader());
        return String.format("%s/%s (Java/%s)", str, iVarLoadVersionInfo != null ? iVarLoadVersionInfo.getRelease() : UNAVAILABLE, System.getProperty("java.version"));
    }

    public static i[] loadVersionInfo(String[] strArr, ClassLoader classLoader) {
        a.notNull(strArr, "Package identifier array");
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            i iVarLoadVersionInfo = loadVersionInfo(str, classLoader);
            if (iVarLoadVersionInfo != null) {
                arrayList.add(iVarLoadVersionInfo);
            }
        }
        return (i[]) arrayList.toArray(new i[arrayList.size()]);
    }

    public final String getClassloader() {
        return this.f29703e;
    }

    public final String getModule() {
        return this.f29700b;
    }

    public final String getPackage() {
        return this.f29699a;
    }

    public final String getRelease() {
        return this.f29701c;
    }

    public final String getTimestamp() {
        return this.f29702d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(this.f29699a.length() + 20 + this.f29700b.length() + this.f29701c.length() + this.f29702d.length() + this.f29703e.length());
        sb2.append("VersionInfo(");
        sb2.append(this.f29699a);
        sb2.append(kotlinx.serialization.json.internal.b.COLON);
        sb2.append(this.f29700b);
        if (!UNAVAILABLE.equals(this.f29701c)) {
            sb2.append(kotlinx.serialization.json.internal.b.COLON);
            sb2.append(this.f29701c);
        }
        if (!UNAVAILABLE.equals(this.f29702d)) {
            sb2.append(kotlinx.serialization.json.internal.b.COLON);
            sb2.append(this.f29702d);
        }
        sb2.append(')');
        if (!UNAVAILABLE.equals(this.f29703e)) {
            sb2.append('@');
            sb2.append(this.f29703e);
        }
        return sb2.toString();
    }

    public static i loadVersionInfo(String str, ClassLoader classLoader) {
        Properties properties;
        InputStream resourceAsStream;
        a.notNull(str, "Package identifier");
        if (classLoader == null) {
            classLoader = Thread.currentThread().getContextClassLoader();
        }
        try {
            resourceAsStream = classLoader.getResourceAsStream(str.replace(he.e.EXTENSION_SEPARATOR, '/') + "/" + VERSION_PROPERTY_FILE);
        } catch (IOException unused) {
            properties = null;
        }
        if (resourceAsStream != null) {
            try {
                properties = new Properties();
                properties.load(resourceAsStream);
                try {
                    resourceAsStream.close();
                } catch (IOException unused2) {
                }
            } catch (Throwable th2) {
                resourceAsStream.close();
                throw th2;
            }
        } else {
            properties = null;
        }
        if (properties != null) {
            return fromMap(str, properties, classLoader);
        }
        return null;
    }
}
