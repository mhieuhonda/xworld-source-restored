package androidx.camera.core.impl;

import android.util.Log;
import androidx.camera.core.impl.y2;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f2669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f2670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Throwable f2671d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2672e;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Executor f2673a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final y2.a f2674b;

        public a(Executor executor, y2.a aVar) {
            this.f2673a = executor;
            this.f2674b = aVar;
        }
    }

    public b() {
        this(Collections.EMPTY_LIST);
    }

    public static /* synthetic */ void a(Throwable th2, a aVar, List list) {
        if (th2 != null) {
            aVar.f2674b.onError(th2);
        } else {
            aVar.f2674b.onNewData(list);
        }
    }

    @Override // androidx.camera.core.impl.y2
    public void addObserver(Executor executor, y2.a aVar) {
        List listUnmodifiableList;
        Throwable th2;
        androidx.core.util.i.checkNotNull(executor);
        androidx.core.util.i.checkNotNull(aVar);
        this.f2669b.add(new a(executor, aVar));
        synchronized (this.f2668a) {
            try {
                if (!this.f2672e && !this.f2669b.isEmpty()) {
                    Log.i("CameraPresenceSrc", "First observer added. Starting monitoring.");
                    this.f2672e = true;
                    startMonitoring();
                }
                listUnmodifiableList = DesugarCollections.unmodifiableList(this.f2670c);
                th2 = this.f2671d;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        b(new a(executor, aVar), listUnmodifiableList, th2);
    }

    public final void b(final a aVar, final List list, final Throwable th2) {
        aVar.f2673a.execute(new Runnable() { // from class: androidx.camera.core.impl.a
            @Override // java.lang.Runnable
            public final void run() {
                b.a(th2, aVar, list);
            }
        });
    }

    public final void c(List list, Throwable th2) {
        boolean z10;
        List listUnmodifiableList;
        Throwable th3;
        synchronized (this.f2668a) {
            z10 = true;
            try {
                if (th2 != null) {
                    if (this.f2671d != null && this.f2670c.isEmpty()) {
                        z10 = false;
                    }
                    this.f2671d = th2;
                    this.f2670c = Collections.EMPTY_LIST;
                } else {
                    androidx.core.util.i.checkNotNull(list);
                    if (this.f2671d == null && this.f2670c.equals(list)) {
                        z10 = false;
                    }
                    this.f2671d = null;
                    this.f2670c = list;
                }
                listUnmodifiableList = DesugarCollections.unmodifiableList(this.f2670c);
                th3 = this.f2671d;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (z10) {
            this.f2669b.size();
            Iterator it = this.f2669b.iterator();
            while (it.hasNext()) {
                b((a) it.next(), listUnmodifiableList, th3);
            }
        }
    }

    @Override // androidx.camera.core.impl.y2
    public abstract ListenableFuture<List<androidx.camera.core.w>> fetchData();

    @Override // androidx.camera.core.impl.y2
    public void removeObserver(y2.a aVar) {
        a aVar2;
        androidx.core.util.i.checkNotNull(aVar);
        Iterator it = this.f2669b.iterator();
        while (true) {
            if (!it.hasNext()) {
                aVar2 = null;
                break;
            } else {
                aVar2 = (a) it.next();
                if (aVar2.f2674b.equals(aVar)) {
                    break;
                }
            }
        }
        if (aVar2 != null) {
            this.f2669b.remove(aVar2);
        }
        synchronized (this.f2668a) {
            try {
                if (this.f2672e && this.f2669b.isEmpty()) {
                    Log.i("CameraPresenceSrc", "Last observer removed. Stopping monitoring.");
                    this.f2672e = false;
                    stopMonitoring();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract void startMonitoring();

    public abstract void stopMonitoring();

    public void updateData(List<androidx.camera.core.w> list) {
        c(list, null);
    }

    public void updateError(Throwable th2) {
        c(null, th2);
    }

    public b(List<String> list) {
        this.f2668a = new Object();
        this.f2669b = new CopyOnWriteArrayList();
        this.f2671d = null;
        this.f2672e = false;
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(androidx.camera.core.w.create(it.next()));
        }
        this.f2670c = arrayList;
    }
}
