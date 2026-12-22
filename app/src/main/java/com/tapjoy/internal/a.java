package com.tapjoy.internal;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Notification;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tapjoy.TapjoyConstants;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Proxy;
import java.net.HttpURLConnection;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Handler f22313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f22314b;

    public static float a(View view) {
        return view.getZ();
    }

    public static String b(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        int visibility = view.getVisibility();
        if (visibility != 0) {
            return visibility != 4 ? visibility != 8 ? "viewNotVisible" : "viewGone" : "viewInvisible";
        }
        if (view.getAlpha() == 0.0f) {
            return "viewAlphaZero";
        }
        return null;
    }

    public static <T> List<T> c() {
        return new h4(Collections.EMPTY_LIST);
    }

    public static void d(String str) {
        if (f22314b) {
            a(6, "Tapjoy", str, (Throwable) null);
        }
    }

    public static void e(String str) {
        if (f22314b) {
            a(4, "Tapjoy", str, (Throwable) null);
        }
    }

    public static String f(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.length() == 0) {
            return null;
        }
        return strTrim;
    }

    public static String g(String str) {
        String strTrim;
        if (str == null || str.length() == 0 || (strTrim = str.trim()) == null || strTrim.length() == 0) {
            return null;
        }
        return strTrim;
    }

    public static void a(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void b(q2 q2Var) {
        if (!q2Var.e()) {
            throw new IllegalStateException("AdSession is not started");
        }
        a(q2Var);
    }

    public static boolean c(String str) {
        return b(Looper.myLooper() == Looper.getMainLooper(), str + ": Must be called on the main/ui thread");
    }

    public static void a(String str, Exception exc) {
        if ((!d2.f22508a.booleanValue() || TextUtils.isEmpty(str)) && exc == null) {
            return;
        }
        Log.e("OMIDLIB", str, exc);
    }

    public static void d() {
        z6 z6Var = z6.f23466r;
        if (z6Var.b("startSession") && z6Var.a()) {
            s6.b(null);
        }
    }

    public static void a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException(str2);
        }
    }

    public static void a(q2 q2Var) {
        if (q2Var.f23093g) {
            throw new IllegalStateException("AdSession is finished");
        }
    }

    public static void b(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static boolean b(String str) {
        return str == null || str.length() == 0;
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static synchronized Handler b() {
        try {
            if (f22313a == null) {
                f22313a = new Handler(Looper.getMainLooper());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f22313a;
    }

    public static String a(String str) {
        if (b(str)) {
            return null;
        }
        return str;
    }

    public static int a(Calendar calendar, Calendar calendar2) {
        Calendar calendar3;
        long timeInMillis;
        int iSignum = Integer.signum(calendar.get(1) - calendar2.get(1));
        if (iSignum == -1) {
            calendar3 = (Calendar) calendar2.clone();
            calendar3.set(calendar.get(1), calendar.get(2), calendar.get(5));
            timeInMillis = calendar2.getTimeInMillis();
        } else {
            if (iSignum != 1) {
                return calendar.get(6) - calendar2.get(6);
            }
            calendar3 = (Calendar) calendar.clone();
            calendar3.set(calendar2.get(1), calendar2.get(2), calendar2.get(5));
            timeInMillis = calendar.getTimeInMillis();
        }
        int i10 = 0;
        while (calendar3.getTimeInMillis() < timeInMillis) {
            calendar3.add(5, 1);
            i10++;
        }
        return iSignum > 0 ? i10 : -i10;
    }

    public static void b(String str, Object... objArr) {
        if (f22314b) {
            b("Tapjoy", str, objArr);
        }
    }

    public static String b(String str, String str2, String str3) {
        if (str == null) {
            a(str2, str3, "must not be null");
            return null;
        }
        if (str.length() == 0) {
            a(str2, str3, "must not be empty");
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.length() != 0) {
            return strTrim;
        }
        a(str2, str3, "must not be blank");
        return null;
    }

    public static void b(Activity activity) {
        z6.f23466r.b(activity);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static boolean m4366b(Object obj, String str) {
        if (obj != null) {
            return true;
        }
        if (!f22314b) {
            return false;
        }
        d(str);
        return false;
    }

    public static <X extends Throwable> void a(Throwable th2, Class<X> cls) {
        if (th2 == null || !cls.isInstance(th2)) {
            return;
        }
        try {
            throw cls.cast(th2);
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }

    public static boolean b(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static boolean b(boolean z10, String str) {
        if (!f22314b || z10) {
            return z10;
        }
        d(str);
        throw new IllegalStateException(str);
    }

    @SuppressLint({"NewApi"})
    public static void a(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    public static <T> T a(T t10, Class<T> cls) {
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new o5(t10, Thread.currentThread(), Looper.myLooper()));
    }

    public static void b(String str, String str2, Object... objArr) {
        a(4, str, String.format(str2, objArr), (Throwable) null);
    }

    public static RuntimeException a(Throwable th2) {
        th2.getClass();
        a(th2, Error.class);
        a(th2, RuntimeException.class);
        throw new RuntimeException(th2);
    }

    public static Activity a(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    public static String a(b5 b5Var) {
        t0 t0VarB = new t0().a().a("sdk").b(b5Var.f22417p).a("os_name").b(b5Var.f22408g).a("os_ver").b(b5Var.f22409h).a("device_id").b(b5Var.f22405d).a("device_maker").b(b5Var.f22406e).a("device_model").b(b5Var.f22407f).a(TapjoyConstants.TJC_PACKAGE_ID).b(b5Var.f22415n).a(TapjoyConstants.TJC_PACKAGE_SIGN).b(b5Var.f22416o).a("locale").b(b5Var.f22413l).a(TapjoyConstants.TJC_DEVICE_TIMEZONE).b(b5Var.f22414m);
        if (b5Var.f22410i != null) {
            t0VarB.a(TapjoyConstants.TJC_DEVICE_DISPLAY_DENSITY).a((Number) b5Var.f22410i);
        }
        if (b5Var.f22411j != null) {
            t0VarB.a(TapjoyConstants.TJC_DEVICE_DISPLAY_WIDTH).a((Number) b5Var.f22411j);
        }
        if (b5Var.f22412k != null) {
            t0VarB.a(TapjoyConstants.TJC_DEVICE_DISPLAY_HEIGHT).a((Number) b5Var.f22412k);
        }
        if (b5Var.f22404c != null) {
            t0VarB.a("mac").b(b5Var.f22404c);
        }
        if (b5Var.f22418q != null) {
            t0VarB.a(TapjoyConstants.TJC_DEVICE_COUNTRY_SIM).b(b5Var.f22418q);
        }
        if (b5Var.f22419r != null) {
            t0VarB.a("country_net").b(b5Var.f22419r);
        }
        if (b5Var.f22420s != null) {
            t0VarB.a("imei").b(b5Var.f22420s);
        }
        if (b5Var.f22421t != null) {
            t0VarB.a(TapjoyConstants.TJC_ANDROID_ID).b(b5Var.f22421t);
        }
        return t0VarB.b().toString();
    }

    public static void a(HttpURLConnection httpURLConnection, String str, String str2, Charset charset) {
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestProperty("Content-Type", str);
        byte[] bytes = str2.getBytes(charset);
        httpURLConnection.setFixedLengthStreamingMode(bytes.length);
        OutputStream outputStream = httpURLConnection.getOutputStream();
        try {
            outputStream.write(bytes);
        } finally {
            outputStream.close();
        }
    }

    public static <E> void a(List<E> list, int i10) {
        if (i10 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i10 <= 0) {
            return;
        }
        int size = list.size();
        if (i10 > size) {
            throw new IndexOutOfBoundsException();
        }
        if (i10 == size) {
            list.clear();
            return;
        }
        while (true) {
            int i11 = i10 - 1;
            if (i10 <= 0) {
                return;
            }
            list.remove(0);
            i10 = i11;
        }
    }

    public static <T> List<T> a(String str, List<T> list) {
        if (list != null) {
            if (list instanceof h4) {
                list = ((h4) list).f22714b;
            }
            if (list == Collections.EMPTY_LIST || (list instanceof g4)) {
                return list;
            }
            g4 g4Var = new g4(list);
            if (!g4Var.contains(null)) {
                return g4Var;
            }
            throw new IllegalArgumentException(str + ".contains(null)");
        }
        throw new NullPointerException(str + " == null");
    }

    public static void a() {
        z6 z6Var = z6.f23466r;
        if (z6Var.b("endSession")) {
            z6Var.f23476h.a();
        }
    }

    public static void a(Activity activity) {
        z6.f23466r.a(activity);
    }

    public static void a(String str, String str2, String str3, String str4, long j10) {
        LinkedHashMap linkedHashMap;
        z6 z6Var = z6.f23466r;
        if (z6Var.a("trackEvent") && m4366b((Object) str2, "trackEvent: name was null")) {
            if (j10 != 0) {
                linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("value", Long.valueOf(j10));
            } else {
                linkedHashMap = null;
            }
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            z6Var.f23475g.a(str, str2, str3, str4, linkedHashMap2);
            b("trackEvent category:%s, name:%s, p1:%s, p2:%s, values:%s called", str, str2, str3, str4, linkedHashMap2);
        }
    }

    public static void a(String str, String str2, String str3, String str4, String str5, long j10, String str6, long j11, String str7, long j12) {
        z6 z6Var = z6.f23466r;
        if (z6Var.a("trackEvent") && m4366b((Object) str2, "trackEvent: name was null")) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (str5 != null && j10 != 0) {
                linkedHashMap.put(str5, Long.valueOf(j10));
            }
            if (str6 != null && j11 != 0) {
                linkedHashMap.put(str6, Long.valueOf(j11));
            }
            if (str7 != null && j12 != 0) {
                linkedHashMap.put(str7, Long.valueOf(j12));
            }
            if (linkedHashMap.isEmpty()) {
                linkedHashMap = null;
            }
            z6Var.f23475g.a(str, str2, str3, str4, linkedHashMap);
            b("trackEvent category:%s, name:%s, p1:%s, p2:%s, values:%s called", str, str2, str3, str4, linkedHashMap);
        }
    }

    public static void a(String str, String str2, String str3, String str4) {
        z6 z6Var = z6.f23466r;
        if (z6Var.b("trackPurchase")) {
            try {
                a1 a1Var = (a1) z0.b(str);
                a1Var.k();
                String strW = null;
                String strW2 = null;
                String strW3 = null;
                long jS = 0;
                while (a1Var.o()) {
                    String strT = a1Var.t();
                    if ("productId".equals(strT)) {
                        strW2 = a1Var.w();
                    } else if ("type".equals(strT)) {
                        a1Var.w();
                    } else if (FirebaseAnalytics.Param.PRICE.equals(strT)) {
                        a1Var.w();
                    } else if ("title".equals(strT)) {
                        a1Var.w();
                    } else if ("description".equals(strT)) {
                        a1Var.w();
                    } else if ("price_currency_code".equals(strT)) {
                        strW3 = a1Var.w();
                    } else if ("price_amount_micros".equals(strT)) {
                        jS = a1Var.s();
                    } else {
                        a1Var.B();
                    }
                }
                a1Var.n();
                String strF = f(strW2);
                String strF2 = f(strW3);
                if (strF != null && strF2 != null) {
                    if (strF2.length() != 3) {
                        a("trackPurchase", "skuDetails", "invalid currency code");
                        return;
                    }
                    String strF3 = f(str2);
                    String strF4 = f(str3);
                    if (strF3 != null) {
                        if (strF4 != null) {
                            try {
                                a1 a1Var2 = (a1) z0.b(strF3);
                                a1Var2.k();
                                String strW4 = null;
                                String strW5 = null;
                                long jS2 = 0;
                                while (a1Var2.o()) {
                                    String strT2 = a1Var2.t();
                                    if ("orderId".equals(strT2)) {
                                        strW = a1Var2.w();
                                    } else if ("packageName".equals(strT2)) {
                                        strW4 = a1Var2.w();
                                    } else if ("productId".equals(strT2)) {
                                        strW5 = a1Var2.w();
                                    } else if ("purchaseTime".equals(strT2)) {
                                        jS2 = a1Var2.s();
                                    } else if ("purchaseState".equals(strT2)) {
                                        a1Var2.r();
                                    } else if ("developerPayload".equals(strT2)) {
                                        a1Var2.w();
                                    } else if ("purchaseToken".equals(strT2)) {
                                        a1Var2.w();
                                    } else {
                                        a1Var2.B();
                                    }
                                }
                                a1Var2.n();
                                if (TextUtils.isEmpty(strW) || TextUtils.isEmpty(strW4) || TextUtils.isEmpty(strW5) || jS2 == 0) {
                                    a("trackPurchase", "purchaseData", "insufficient fields");
                                }
                            } catch (IOException unused) {
                                a("trackPurchase", "purchaseData", "invalid PurchaseData JSON");
                            }
                        } else {
                            a("trackPurchase", "dataSignature", "is null, skipping purchase validation");
                        }
                    } else if (strF4 != null) {
                        a("trackPurchase", "purchaseData", "is null. skipping purchase validation");
                    }
                    z6Var.f23475g.a(strF, strF2.toUpperCase(Locale.US), jS / 1000000.0d, strF3, strF4, f(str4));
                    if (strF3 != null && strF4 != null) {
                        e("trackPurchase with purchaseData called");
                        return;
                    } else {
                        e("trackPurchase without purchaseData called");
                        return;
                    }
                }
                a("trackPurchase", "skuDetails", "insufficient fields");
            } catch (IOException unused2) {
                a("trackPurchase", "skuDetails", "invalid SkuDetails JSON");
            }
        }
    }

    public static long a(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        long j10 = 0;
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                return j10;
            }
            outputStream.write(bArr, 0, i10);
            j10 += (long) i10;
        }
    }

    public static void a(String str, Object... objArr) {
        if (f22314b) {
            a("Tapjoy", str, objArr);
        }
    }

    public static String a(v4 v4Var) {
        t0 t0VarA = new t0().a();
        if (v4Var.f23254c != null) {
            t0VarA.a(TapjoyConstants.TJC_PACKAGE_VERSION).b(v4Var.f23254c);
        }
        if (v4Var.f23255d != null) {
            t0VarA.a(TapjoyConstants.TJC_PACKAGE_REVISION).a((Number) v4Var.f23255d);
        }
        if (v4Var.f23256e != null) {
            t0VarA.a(TapjoyConstants.TJC_INSTALLER).b(v4Var.f23256e);
        }
        if (v4Var.f23257f != null) {
            t0VarA.a(TapjoyConstants.TJC_STORE).b(v4Var.f23257f);
        }
        return t0VarA.b().toString();
    }

    public static void a(String str, String str2, String str3) {
        if (f22314b) {
            a("Tapjoy", "%s: %s %s", str, str2, str3);
        }
    }

    public static String a(i5 i5Var, w4 w4Var) {
        String str;
        String str2;
        t0 t0VarA = new t0().a();
        if (i5Var.f22748c != null) {
            t0VarA.a(TapjoyConstants.TJC_INSTALLED).a((Number) i5Var.f22748c);
        }
        if (i5Var.f22749d != null) {
            t0VarA.a(TapjoyConstants.TJC_REFERRER).b(i5Var.f22749d);
        }
        if (i5Var.f22762q != null) {
            t0VarA.a("idfa").b(i5Var.f22762q);
            Boolean bool = i5Var.f22763r;
            if (bool != null && bool.booleanValue()) {
                t0VarA.a("idfa_optout").a(1L);
            }
        } else if (w4Var != null && (str = w4Var.f23307g) != null && c7.f22493f.equals(str) && (str2 = n7.f22968d) != null) {
            t0VarA.a("idfa").b(str2);
            if (n7.f22969e) {
                t0VarA.a("idfa_optout").a(1L);
            }
        }
        if (i5Var.f22750e != null) {
            t0VarA.a(TapjoyConstants.TJC_USER_WEEKLY_FREQUENCY).a(Math.max(i5Var.f22750e.intValue(), 1));
        }
        if (i5Var.f22751f != null) {
            t0VarA.a(TapjoyConstants.TJC_USER_MONTHLY_FREQUENCY).a(Math.max(i5Var.f22751f.intValue(), 1));
        }
        if (i5Var.f22752g.size() > 0) {
            ArrayList arrayList = new ArrayList(i5Var.f22752g.size());
            for (f5 f5Var : i5Var.f22752g) {
                if (f5Var.f22654e != null) {
                    arrayList.add(f5Var.f22652c);
                }
            }
            if (!arrayList.isEmpty()) {
                try {
                    t0VarA.a("push").f23185b.d();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        t0VarA.b((String) it.next());
                    }
                    try {
                        t0VarA.f23185b.f();
                    } catch (IOException e10) {
                        a(e10);
                        throw null;
                    }
                } catch (IOException e11) {
                    a(e11);
                    throw null;
                }
            }
        }
        t0VarA.a("session").a();
        if (i5Var.f22753h != null) {
            t0VarA.a("total_count").a((Number) i5Var.f22753h);
        }
        if (i5Var.f22754i != null) {
            t0VarA.a("total_length").a((Number) i5Var.f22754i);
        }
        if (i5Var.f22755j != null) {
            t0VarA.a("last_at").a((Number) i5Var.f22755j);
        }
        if (i5Var.f22756k != null) {
            t0VarA.a("last_length").a((Number) i5Var.f22756k);
        }
        t0VarA.b();
        t0VarA.a(FirebaseAnalytics.Event.PURCHASE).a();
        if (i5Var.f22757l != null) {
            t0VarA.a(FirebaseAnalytics.Param.CURRENCY).b(i5Var.f22757l);
        }
        if (i5Var.f22758m != null) {
            t0VarA.a("total_count").a((Number) i5Var.f22758m);
        }
        if (i5Var.f22759n != null) {
            t0VarA.a("total_price").a((Number) i5Var.f22759n);
        }
        if (i5Var.f22760o != null) {
            t0VarA.a("last_at").a((Number) i5Var.f22760o);
        }
        if (i5Var.f22761p != null) {
            t0VarA.a("last_price").a((Number) i5Var.f22761p);
        }
        t0VarA.b();
        if (i5Var.f22764s != null) {
            t0VarA.a("user_id").b(i5Var.f22764s);
        }
        if (i5Var.f22765t != null) {
            t0VarA.a(TapjoyConstants.TJC_USER_LEVEL).a((Number) i5Var.f22765t);
        }
        if (i5Var.f22766u != null) {
            t0VarA.a(TapjoyConstants.TJC_USER_FRIEND_COUNT).a((Number) i5Var.f22766u);
        }
        if (i5Var.f22767v != null) {
            t0VarA.a(TapjoyConstants.TJC_USER_VARIABLE_1).b(i5Var.f22767v);
        }
        if (i5Var.f22768w != null) {
            t0VarA.a(TapjoyConstants.TJC_USER_VARIABLE_2).b(i5Var.f22768w);
        }
        if (i5Var.f22769x != null) {
            t0VarA.a(TapjoyConstants.TJC_USER_VARIABLE_3).b(i5Var.f22769x);
        }
        if (i5Var.f22770y != null) {
            t0VarA.a(TapjoyConstants.TJC_USER_VARIABLE_4).b(i5Var.f22770y);
        }
        if (i5Var.f22771z != null) {
            t0VarA.a(TapjoyConstants.TJC_USER_VARIABLE_5).b(i5Var.f22771z);
        }
        if (i5Var.A.size() > 0) {
            try {
                t0VarA.a("tags").f23185b.a((Collection) i5Var.A);
            } catch (IOException e12) {
                a(e12);
                throw null;
            }
        }
        if (Boolean.TRUE.equals(i5Var.f22747B)) {
            t0VarA.a("push_optout").a(1L);
        }
        return t0VarA.b().toString();
    }

    public static boolean a(boolean z10, String str) {
        if (f22314b && !z10) {
            d(str);
        }
        return z10;
    }

    public static IllegalStateException a(Object... objArr) {
        StringBuilder sb2 = new StringBuilder();
        int length = objArr.length;
        String str = "";
        for (int i10 = 0; i10 < length; i10 += 2) {
            if (objArr[i10] == null) {
                if (sb2.length() > 0) {
                    str = "s";
                }
                sb2.append("\n  ");
                sb2.append(objArr[i10 + 1]);
            }
        }
        throw new IllegalStateException("Required field" + str + " not set:" + ((Object) sb2));
    }

    public static Iterable<View> a(ViewGroup viewGroup) {
        return new s(new t(viewGroup));
    }

    public static String a(z4 z4Var) {
        int iOrdinal = z4Var.ordinal();
        if (iOrdinal == 0) {
            return TapjoyConstants.TJC_APP_PLACEMENT;
        }
        if (iOrdinal == 1) {
            return "campaign";
        }
        if (iOrdinal == 2) {
            return "custom";
        }
        if (iOrdinal == 3) {
            return "usages";
        }
        throw new RuntimeException();
    }

    public static void a(String str, String str2, Object... objArr) {
        a(6, str, String.format(str2, objArr), (Throwable) null);
    }

    public static void a(int i10, String str, String str2, Throwable th2) {
        if (str2 != null) {
            Log.println(i10, str, str2);
        }
        if (th2 != null) {
            Log.println(i10, str, Log.getStackTraceString(th2));
        }
    }

    public static Bundle a(Notification notification) {
        return notification.extras;
    }
}
