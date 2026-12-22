package com.tapjoy.internal;

import android.app.Activity;
import android.content.Context;
import android.opengl.GLSurfaceView;
import com.tapjoy.TJConnectListener;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementListener;
import com.tapjoy.TJPrivacyPolicy;
import java.util.Hashtable;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public abstract class o4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o4 f23016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static o4 f23017d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f23018a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f23019b = false;

    static {
        u5.b();
        q5.a();
        q4 q4Var = new q4();
        f23016c = q4Var;
        f23017d = q4Var;
    }

    public abstract TJPlacement a(String str, TJPlacementListener tJPlacementListener);

    public abstract void a();

    public abstract void a(int i10);

    public abstract void a(int i10, String str);

    public abstract void a(Activity activity);

    public abstract void a(Context context);

    public abstract void a(Context context, String str);

    public abstract void a(Context context, Map<String, String> map);

    public abstract void a(Context context, boolean z10);

    public abstract void a(GLSurfaceView gLSurfaceView);

    public abstract void a(String str);

    public abstract void a(String str, long j10);

    public abstract void a(String str, String str2);

    public abstract void a(String str, String str2, double d10, String str3);

    public abstract void a(String str, String str2, long j10);

    public abstract void a(String str, String str2, String str3, String str4);

    public abstract void a(String str, String str2, String str3, String str4, long j10);

    public abstract void a(String str, String str2, String str3, String str4, String str5, long j10);

    public abstract void a(String str, String str2, String str3, String str4, String str5, long j10, String str6, long j11);

    public abstract void a(String str, String str2, String str3, String str4, String str5, long j10, String str6, long j11, String str7, long j12);

    public abstract void a(String str, String str2, String str3, String str4, Map<String, Long> map);

    public abstract void a(Set<String> set);

    public abstract void a(boolean z10);

    public abstract boolean a(Context context, String str, TJConnectListener tJConnectListener);

    public abstract boolean a(Context context, String str, Hashtable<String, ?> hashtable, TJConnectListener tJConnectListener);

    public abstract TJPlacement b(String str, TJPlacementListener tJPlacementListener);

    public abstract String b();

    public abstract void b(int i10);

    public abstract void b(Activity activity);

    public abstract void b(String str);

    public abstract void b(String str, String str2, String str3, String str4);

    public abstract void b(boolean z10);

    public abstract TJPrivacyPolicy c();

    public abstract void c(Activity activity);

    public abstract void c(String str);

    public abstract Set<String> d();

    public abstract void d(String str);

    public abstract String e();

    public abstract void e(String str);

    public abstract String f();

    public abstract boolean g();
}
