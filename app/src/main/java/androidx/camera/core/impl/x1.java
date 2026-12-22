package androidx.camera.core.impl;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f3004a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f3005b = new HashMap();

    public static void addConfig(Object obj, b0 b0Var) {
        synchronized (f3004a) {
            f3005b.put(obj, b0Var);
        }
    }

    public static void clear() {
        synchronized (f3004a) {
            f3005b.clear();
        }
    }

    public static b0 getConfigProvider(Object obj) {
        b0 b0Var;
        synchronized (f3004a) {
            b0Var = (b0) f3005b.get(obj);
        }
        return b0Var == null ? b0.EMPTY : b0Var;
    }
}
