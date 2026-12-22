package androidx.camera.core.impl;

import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class a1 implements j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2660a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f2661b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f2662c = new HashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ListenableFuture f2663d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CallbackToFutureAdapter.a f2664e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g0 f2665f;

    public static /* synthetic */ void a(a1 a1Var, CameraInternal cameraInternal) {
        synchronized (a1Var.f2660a) {
            try {
                a1Var.f2662c.remove(cameraInternal);
                if (a1Var.f2662c.isEmpty()) {
                    androidx.core.util.i.checkNotNull(a1Var.f2664e);
                    a1Var.f2664e.set(null);
                    a1Var.f2664e = null;
                    a1Var.f2663d = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static /* synthetic */ Object b(a1 a1Var, CallbackToFutureAdapter.a aVar) {
        synchronized (a1Var.f2660a) {
            a1Var.f2664e = aVar;
        }
        return "CameraRepository-deinit";
    }

    public ListenableFuture<Void> deinit() {
        synchronized (this.f2660a) {
            try {
                if (this.f2661b.isEmpty()) {
                    ListenableFuture<Void> listenableFutureImmediateFuture = this.f2663d;
                    if (listenableFutureImmediateFuture == null) {
                        listenableFutureImmediateFuture = n2.n.immediateFuture(null);
                    }
                    return listenableFutureImmediateFuture;
                }
                ListenableFuture<Void> future = this.f2663d;
                if (future == null) {
                    future = CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.b() { // from class: androidx.camera.core.impl.y0
                        @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
                        public final Object attachCompleter(CallbackToFutureAdapter.a aVar) {
                            return a1.b(this.f3006a, aVar);
                        }
                    });
                    this.f2663d = future;
                }
                this.f2662c.addAll(this.f2661b.values());
                for (final CameraInternal cameraInternal : this.f2661b.values()) {
                    cameraInternal.release().addListener(new Runnable() { // from class: androidx.camera.core.impl.z0
                        @Override // java.lang.Runnable
                        public final void run() {
                            a1.a(this.f3008a, cameraInternal);
                        }
                    }, androidx.camera.core.impl.utils.executor.c.directExecutor());
                }
                this.f2661b.clear();
                return future;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public CameraInternal getCamera(String str) {
        CameraInternal cameraInternal;
        synchronized (this.f2660a) {
            try {
                cameraInternal = (CameraInternal) this.f2661b.get(str);
                if (cameraInternal == null) {
                    throw new IllegalArgumentException("Invalid camera: " + str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cameraInternal;
    }

    public LinkedHashSet<CameraInternal> getCameras() {
        LinkedHashSet<CameraInternal> linkedHashSet;
        synchronized (this.f2660a) {
            linkedHashSet = new LinkedHashSet<>((Collection<? extends CameraInternal>) this.f2661b.values());
        }
        return linkedHashSet;
    }

    public void init(g0 g0Var) throws InitializationException {
        this.f2665f = g0Var;
        synchronized (this.f2660a) {
            try {
                for (String str : g0Var.getAvailableCameraIds()) {
                    androidx.camera.core.e2.d("CameraRepository", "Added camera: " + str);
                    CameraInternal cameraInternal = (CameraInternal) this.f2661b.put(str, g0Var.getCamera(str));
                    if (cameraInternal != null) {
                        cameraInternal.release();
                    }
                }
            } catch (CameraUnavailableException e10) {
                throw new InitializationException(e10);
            }
        }
    }

    @Override // androidx.camera.core.impl.j2
    public void onCamerasUpdated(List<String> list) throws CameraUpdateException {
        HashSet<String> hashSet;
        HashMap map = new HashMap();
        synchronized (this.f2660a) {
            hashSet = new HashSet(list);
            hashSet.removeAll(this.f2661b.keySet());
        }
        try {
            for (String str : hashSet) {
                map.put(str, this.f2665f.getCamera(str));
            }
            synchronized (this.f2660a) {
                try {
                    HashSet hashSet2 = new HashSet(this.f2661b.keySet());
                    hashSet2.removeAll(list);
                    ArrayList<CameraInternal> arrayList = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        arrayList.add((CameraInternal) this.f2661b.get((String) it.next()));
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (String str2 : list) {
                        if (this.f2661b.containsKey(str2)) {
                            linkedHashMap.put(str2, (CameraInternal) this.f2661b.get(str2));
                        } else {
                            linkedHashMap.put(str2, (CameraInternal) map.get(str2));
                        }
                    }
                    this.f2661b.clear();
                    this.f2661b.putAll(linkedHashMap);
                    for (CameraInternal cameraInternal : arrayList) {
                        if (cameraInternal != null) {
                            cameraInternal.onRemoved();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (CameraUnavailableException e10) {
            throw new CameraUpdateException("Failed to create CameraInternal", e10);
        }
    }
}
