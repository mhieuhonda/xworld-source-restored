package com.tapjoy.internal;

import android.app.Activity;
import android.app.Application;
import j$.util.DesugarCollections;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Application f22373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f22374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m1<Activity> f22375c = new m1<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set<Activity> f22376d = DesugarCollections.synchronizedSet(new m0());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m1<Activity> f22377e = new m1<>();

    public static Activity a() {
        Activity activityA = f22375c.a();
        if (activityA != null) {
            return activityA;
        }
        Set<Activity> set = f22376d;
        synchronized (set) {
            try {
                if (!set.iterator().hasNext()) {
                    return null;
                }
                return set.iterator().next();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static synchronized void a(Application application) {
        if (f22373a != application) {
            f22373a = application;
        }
    }
}
