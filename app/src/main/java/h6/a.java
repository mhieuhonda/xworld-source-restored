package h6;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.startup.R$string;
import androidx.startup.StartupException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile a f25434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f25435e = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f25438c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f25437b = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f25436a = new HashMap();

    public a(Context context) {
        this.f25438c = context.getApplicationContext();
    }

    @NonNull
    public static a getInstance(@NonNull Context context) {
        if (f25434d == null) {
            synchronized (f25435e) {
                try {
                    if (f25434d == null) {
                        f25434d = new a(context);
                    }
                } finally {
                }
            }
        }
        return f25434d;
    }

    public void a(Bundle bundle) {
        String string = this.f25438c.getString(R$string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (b.class.isAssignableFrom(cls)) {
                            this.f25437b.add(cls);
                        }
                    }
                }
                Iterator it = this.f25437b.iterator();
                while (it.hasNext()) {
                    d((Class) it.next(), hashSet);
                }
            } catch (ClassNotFoundException e10) {
                throw new StartupException(e10);
            }
        }
    }

    public void b(Class cls) {
        try {
            try {
                androidx.tracing.a.beginSection("Startup");
                a(this.f25438c.getPackageManager().getProviderInfo(new ComponentName(this.f25438c, (Class<?>) cls), 128).metaData);
            } catch (PackageManager.NameNotFoundException e10) {
                throw new StartupException(e10);
            }
        } finally {
            androidx.tracing.a.endSection();
        }
    }

    public Object c(Class cls) {
        Object objD;
        synchronized (f25435e) {
            try {
                objD = this.f25436a.get(cls);
                if (objD == null) {
                    objD = d(cls, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return objD;
    }

    public final Object d(Class cls, Set set) {
        Object objCreate;
        if (androidx.tracing.a.isEnabled()) {
            try {
                androidx.tracing.a.beginSection(cls.getSimpleName());
            } catch (Throwable th2) {
                androidx.tracing.a.endSection();
                throw th2;
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.f25436a.containsKey(cls)) {
            objCreate = this.f25436a.get(cls);
        } else {
            set.add(cls);
            try {
                b bVar = (b) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class<? extends b>> listDependencies = bVar.dependencies();
                if (!listDependencies.isEmpty()) {
                    for (Class<? extends b> cls2 : listDependencies) {
                        if (!this.f25436a.containsKey(cls2)) {
                            d(cls2, set);
                        }
                    }
                }
                objCreate = bVar.create(this.f25438c);
                set.remove(cls);
                this.f25436a.put(cls, objCreate);
            } catch (Throwable th3) {
                throw new StartupException(th3);
            }
        }
        androidx.tracing.a.endSection();
        return objCreate;
    }

    @NonNull
    public <T> T initializeComponent(@NonNull Class<? extends b> cls) {
        return (T) c(cls);
    }

    public boolean isEagerlyInitialized(@NonNull Class<? extends b> cls) {
        return this.f25437b.contains(cls);
    }
}
