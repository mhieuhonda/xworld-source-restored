package org.spongycastle.util;

import com.tapjoy.TJAdUnitConstants;
import j$.util.DesugarCollections;
import java.math.BigInteger;
import java.security.AccessControlException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes7.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f37229a = new ThreadLocal();

    public static class a implements PrivilegedAction {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f37230a;

        public a(String str) {
            this.f37230a = str;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            Map map = (Map) j.f37229a.get();
            return map != null ? map.get(this.f37230a) : System.getProperty(this.f37230a);
        }
    }

    public static BigInteger asBigInteger(String str) {
        String strB = b(str);
        if (strB != null) {
            return new BigInteger(strB);
        }
        return null;
    }

    public static Set<String> asKeySet(String str) {
        HashSet hashSet = new HashSet();
        String strB = b(str);
        if (strB != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(strB, ",");
            while (stringTokenizer.hasMoreElements()) {
                hashSet.add(Strings.toLowerCase(stringTokenizer.nextToken()).trim());
            }
        }
        return DesugarCollections.unmodifiableSet(hashSet);
    }

    public static String b(String str) {
        return (String) AccessController.doPrivileged(new a(str));
    }

    public static boolean isOverrideSet(String str) {
        try {
            String strB = b(str);
            if (strB != null) {
                return "true".equals(Strings.toLowerCase(strB));
            }
        } catch (AccessControlException unused) {
        }
        return false;
    }

    public static boolean removeThreadOverride(String str) {
        boolean zIsOverrideSet = isOverrideSet(str);
        ThreadLocal threadLocal = f37229a;
        Map map = (Map) threadLocal.get();
        if (map == null) {
            return false;
        }
        map.remove(str);
        if (map.isEmpty()) {
            threadLocal.remove();
            return zIsOverrideSet;
        }
        threadLocal.set(map);
        return zIsOverrideSet;
    }

    public static boolean setThreadOverride(String str, boolean z10) {
        boolean zIsOverrideSet = isOverrideSet(str);
        ThreadLocal threadLocal = f37229a;
        Map map = (Map) threadLocal.get();
        if (map == null) {
            map = new HashMap();
        }
        map.put(str, z10 ? "true" : TJAdUnitConstants.String.FALSE);
        threadLocal.set(map);
        return zIsOverrideSet;
    }
}
