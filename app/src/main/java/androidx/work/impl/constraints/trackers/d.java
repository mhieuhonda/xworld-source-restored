package androidx.work.impl.constraints.trackers;

import android.content.Context;
import androidx.work.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f15856d = j.tagWithPrefix("ConstraintTracker");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f15857a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f15858b = new LinkedHashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f15859c;
    protected final Context mAppContext;
    protected final t6.a mTaskExecutor;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f15860a;

        public a(List list) {
            this.f15860a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f15860a.iterator();
            while (it.hasNext()) {
                ((o6.a) it.next()).onConstraintChanged(d.this.f15859c);
            }
        }
    }

    public d(Context context, t6.a aVar) {
        this.mAppContext = context.getApplicationContext();
        this.mTaskExecutor = aVar;
    }

    public void addListener(o6.a aVar) {
        synchronized (this.f15857a) {
            try {
                if (this.f15858b.add(aVar)) {
                    if (this.f15858b.size() == 1) {
                        this.f15859c = getInitialState();
                        j.get().debug(f15856d, String.format("%s: initial state = %s", getClass().getSimpleName(), this.f15859c), new Throwable[0]);
                        startTracking();
                    }
                    aVar.onConstraintChanged(this.f15859c);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract Object getInitialState();

    public void removeListener(o6.a aVar) {
        synchronized (this.f15857a) {
            try {
                if (this.f15858b.remove(aVar) && this.f15858b.isEmpty()) {
                    stopTracking();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void setState(Object obj) {
        synchronized (this.f15857a) {
            try {
                Object obj2 = this.f15859c;
                if (obj2 != obj && (obj2 == null || !obj2.equals(obj))) {
                    this.f15859c = obj;
                    this.mTaskExecutor.getMainThreadExecutor().execute(new a(new ArrayList(this.f15858b)));
                }
            } finally {
            }
        }
    }

    public abstract void startTracking();

    public abstract void stopTracking();
}
