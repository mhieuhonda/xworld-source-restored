package com.tapjoy.internal;

import android.app.Activity;
import android.opengl.GLSurfaceView;

/* JADX INFO: loaded from: classes6.dex */
public final class p6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Activity f23070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m1<GLSurfaceView> f23071b = new m1<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m1<Thread> f23072c = new m1<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o0 f23073d = new a();

    public static class a implements o0 {
        @Override // com.tapjoy.internal.o0
        public boolean a(Runnable runnable) {
            GLSurfaceView gLSurfaceViewA = p6.f23071b.a();
            if (gLSurfaceViewA == null) {
                return false;
            }
            gLSurfaceViewA.queueEvent(runnable);
            return true;
        }
    }

    public static Activity a() {
        Activity activity = f23070a;
        if (activity != null) {
            return activity;
        }
        Activity activityA = b.f22377e.a();
        return activityA == null ? b.a() : activityA;
    }
}
