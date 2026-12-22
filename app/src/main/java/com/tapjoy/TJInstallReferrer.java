package com.tapjoy;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.tapjoy.internal.z6;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public class TJInstallReferrer implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f22079a = "Tapjoy";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f22080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f22081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SharedPreferences f22082d;

    public final void a(Class cls, Object obj) {
        if (this.f22080b != null) {
            Log.e(this.f22079a, "startConnection");
            try {
                a(this.f22080b, "startConnection", new Class[]{cls}, obj);
            } catch (Exception e10) {
                Log.e(this.f22079a, e10.getMessage());
            } catch (NoClassDefFoundError e11) {
                Log.e(this.f22079a, e11.getMessage());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    /* JADX WARN: Unreachable blocks removed: 3, instructions: 5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void init(android.content.Context r8) {
        /*
            r7 = this;
            android.content.Context r0 = r8.getApplicationContext()
            r7.f22081c = r0
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 != 0) goto Lc
            goto L41
        Lc:
            java.lang.String r4 = "newBuilder"
            java.lang.Class[] r5 = new java.lang.Class[r1]     // Catch: java.lang.Exception -> L2a java.lang.NoClassDefFoundError -> L2c
            java.lang.Class<android.content.Context> r6 = android.content.Context.class
            r5[r2] = r6     // Catch: java.lang.Exception -> L2a java.lang.NoClassDefFoundError -> L2c
            java.lang.Object[] r6 = new java.lang.Object[r1]     // Catch: java.lang.Exception -> L2a java.lang.NoClassDefFoundError -> L2c
            r6[r2] = r0     // Catch: java.lang.Exception -> L2a java.lang.NoClassDefFoundError -> L2c
            java.lang.Class<com.android.installreferrer.api.InstallReferrerClient> r0 = com.android.installreferrer.api.InstallReferrerClient.class
            java.lang.Object r0 = a(r0, r4, r3, r5, r6)     // Catch: java.lang.Exception -> L2a java.lang.NoClassDefFoundError -> L2c
            if (r0 != 0) goto L21
            goto L41
        L21:
            java.lang.String r4 = "build"
            java.lang.Object[] r5 = new java.lang.Object[r2]     // Catch: java.lang.Exception -> L2a java.lang.NoClassDefFoundError -> L2c
            java.lang.Object r0 = a(r0, r4, r3, r5)     // Catch: java.lang.Exception -> L2a java.lang.NoClassDefFoundError -> L2c
            goto L42
        L2a:
            r0 = move-exception
            goto L2e
        L2c:
            r0 = move-exception
            goto L38
        L2e:
            java.lang.String r4 = r7.f22079a
            java.lang.String r0 = r0.getMessage()
            android.util.Log.e(r4, r0)
            goto L41
        L38:
            java.lang.String r4 = r7.f22079a
            java.lang.String r0 = r0.getMessage()
            android.util.Log.e(r4, r0)
        L41:
            r0 = r3
        L42:
            r7.f22080b = r0
            if (r0 != 0) goto L4e
            java.lang.String r8 = r7.f22079a
            java.lang.String r0 = "Failed to activate InstallReferrerClient. No available InstallReferrrerClient."
            android.util.Log.e(r8, r0)
            return
        L4e:
            java.lang.Class<com.android.installreferrer.api.InstallReferrerStateListener> r0 = com.android.installreferrer.api.InstallReferrerStateListener.class
            goto L67
        L51:
            r0 = move-exception
            java.lang.String r4 = r7.f22079a
            java.lang.String r0 = r0.getMessage()
            android.util.Log.e(r4, r0)
            goto L66
        L5c:
            r0 = move-exception
            java.lang.String r4 = r7.f22079a
            java.lang.String r0 = r0.getMessage()
            android.util.Log.e(r4, r0)
        L66:
            r0 = r3
        L67:
            if (r0 != 0) goto L71
            java.lang.String r8 = r7.f22079a
            java.lang.String r0 = "InstallReferrerClient setup failed. No available InstallReferrrerStateListener."
            android.util.Log.e(r8, r0)
            return
        L71:
            java.lang.ClassLoader r4 = r0.getClassLoader()     // Catch: java.lang.Exception -> L7e
            java.lang.Class[] r1 = new java.lang.Class[r1]     // Catch: java.lang.Exception -> L7e
            r1[r2] = r0     // Catch: java.lang.Exception -> L7e
            java.lang.Object r3 = java.lang.reflect.Proxy.newProxyInstance(r4, r1, r7)     // Catch: java.lang.Exception -> L7e
            goto L88
        L7e:
            r1 = move-exception
            java.lang.String r4 = r7.f22079a
            java.lang.String r1 = r1.getMessage()
            android.util.Log.e(r4, r1)
        L88:
            if (r3 != 0) goto L92
            java.lang.String r8 = r7.f22079a
            java.lang.String r0 = "InstallReferrerClient setup failed. No available InstallReferrrerStateListener object."
            android.util.Log.e(r8, r0)
            return
        L92:
            java.lang.String r1 = "com.tapjoy.referrer"
            android.content.SharedPreferences r8 = r8.getSharedPreferences(r1, r2)
            r7.f22082d = r8
            java.lang.String r1 = "TJInstallReferrerDidSetUp"
            boolean r8 = r8.getBoolean(r1, r2)
            if (r8 != 0) goto Lb0
            r7.a(r0, r3)     // Catch: java.lang.Exception -> La6
            goto Lb0
        La6:
            r8 = move-exception
            java.lang.String r0 = r7.f22079a
            java.lang.String r8 = r8.getMessage()
            android.util.Log.e(r0, r8)
        Lb0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.TJInstallReferrer.init(android.content.Context):void");
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        Context context;
        if (method == null) {
            Log.e(this.f22079a, "Failed to invoke null method");
            return null;
        }
        String name = method.getName();
        if (name == null) {
            Log.e(this.f22079a, "Failed to invoke null method name");
            return null;
        }
        if (objArr == null) {
            Log.e(this.f22079a, "Invoking method with null args");
            objArr = new Object[0];
        }
        if (name.equals("onInstallReferrerSetupFinished")) {
            if (objArr.length != 1) {
                Log.e(this.f22079a, "Invalid args");
                return null;
            }
            Object obj2 = objArr[0];
            if (!(obj2 instanceof Integer)) {
                Log.e(this.f22079a, "Invalid args type.");
                return null;
            }
            Integer num = (Integer) obj2;
            if (num == null) {
                Log.e(this.f22079a, "onInstallReferrerSetupFinished response code can't be null");
                return null;
            }
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                try {
                    a();
                    Object obj3 = this.f22080b;
                    if (obj3 != null) {
                        try {
                            a(obj3, "endConnection", null, new Object[0]);
                        } catch (Exception e10) {
                            Log.e(this.f22079a, e10.getMessage());
                        }
                    }
                } catch (Exception e11) {
                    Log.e(this.f22079a, e11.getMessage());
                }
            } else if (iIntValue == 1 || iIntValue != 2) {
                Log.e(this.f22079a, "Install referrer service isn't available");
            } else {
                Log.e(this.f22079a, "Install referrer isn't supported on the current Play Store app.");
            }
        } else if (name.equals("onInstallReferrerServiceDisconnected") && (context = this.f22081c) != null) {
            init(context);
        }
        return null;
    }

    public final void a() {
        Object objA;
        SharedPreferences.Editor editorEdit = this.f22082d.edit();
        editorEdit.putBoolean("TJInstallReferrerDidSetUp", true);
        editorEdit.apply();
        Object obj = this.f22080b;
        String strValueOf = null;
        if (obj != null) {
            try {
                objA = a(obj, "getInstallReferrer", null, new Object[0]);
            } catch (Exception e10) {
                Log.e(this.f22079a, e10.getMessage());
                objA = null;
            }
        } else {
            objA = null;
        }
        if (objA == null) {
            editorEdit.putBoolean("TJInstallReferrerDidSetUp", false);
            Log.e(this.f22079a, "Failed to get ReferrerDetails instance.");
        } else {
            try {
                strValueOf = String.valueOf(a(objA, "getInstallReferrer", null, new Object[0]));
            } catch (Exception e11) {
                Log.e(this.f22079a, e11.getMessage());
            }
            z6.f23466r.a(this.f22081c, strValueOf);
        }
    }

    public static Object a(Object obj, String str, Class[] clsArr, Object... objArr) {
        try {
            return a(obj.getClass(), str, obj, clsArr, objArr);
        } catch (Exception e10) {
            Log.e("Tapjoy", e10.getMessage());
            return null;
        }
    }

    public static Object a(Class cls, String str, Object obj, Class[] clsArr, Object... objArr) {
        try {
            Method method = cls.getMethod(str, clsArr);
            if (method == null) {
                return null;
            }
            return method.invoke(obj, objArr);
        } catch (Exception e10) {
            Log.e("Tapjoy", e10.getMessage());
            return null;
        }
    }
}
