package androidx.camera.core.impl;

import androidx.camera.core.impl.CameraInternal;
import f2.b;
import j$.util.Objects;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final class d1 implements b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StringBuilder f2690a = new StringBuilder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f2.b f2693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f2694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2695f;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CameraInternal.State f2696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Executor f2697b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final b f2698c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final c f2699d;

        public a(CameraInternal.State state, Executor executor, b bVar, c cVar) {
            this.f2696a = state;
            this.f2697b = executor;
            this.f2698c = bVar;
            this.f2699d = cVar;
        }

        public CameraInternal.State a() {
            return this.f2696a;
        }

        public void b() {
            try {
                Executor executor = this.f2697b;
                final b bVar = this.f2698c;
                Objects.requireNonNull(bVar);
                executor.execute(new Runnable() { // from class: androidx.camera.core.impl.c1
                    @Override // java.lang.Runnable
                    public final void run() {
                        bVar.onConfigureAvailable();
                    }
                });
            } catch (RejectedExecutionException e10) {
                androidx.camera.core.e2.e("CameraStateRegistry", "Unable to notify camera to configure.", e10);
            }
        }

        public void c() {
            try {
                Executor executor = this.f2697b;
                final c cVar = this.f2699d;
                Objects.requireNonNull(cVar);
                executor.execute(new Runnable() { // from class: androidx.camera.core.impl.b1
                    @Override // java.lang.Runnable
                    public final void run() {
                        cVar.onOpenAvailable();
                    }
                });
            } catch (RejectedExecutionException e10) {
                androidx.camera.core.e2.e("CameraStateRegistry", "Unable to notify camera to open.", e10);
            }
        }

        public CameraInternal.State d(CameraInternal.State state) {
            CameraInternal.State state2 = this.f2696a;
            this.f2696a = state;
            return state2;
        }
    }

    public interface b {
        void onConfigureAvailable();
    }

    public interface c {
        void onOpenAvailable();
    }

    public d1(f2.b bVar, int i10) {
        Object obj = new Object();
        this.f2691b = obj;
        this.f2694e = new HashMap();
        this.f2692c = i10;
        synchronized (obj) {
            this.f2693d = bVar;
            this.f2695f = this.f2692c;
        }
    }

    public static boolean b(CameraInternal.State state) {
        return state != null && state.holdsCameraSlot();
    }

    public static void d(androidx.camera.core.o oVar, CameraInternal.State state) {
        if (androidx.tracing.a.isEnabled()) {
            androidx.tracing.a.setCounter("CX:State[" + oVar + "]", state.ordinal());
        }
    }

    public final a a(String str) {
        for (androidx.camera.core.o oVar : this.f2694e.keySet()) {
            if (str.equals(((j0) oVar.getCameraInfo()).getCameraId())) {
                return (a) this.f2694e.get(oVar);
            }
        }
        return null;
    }

    public final void c() {
        if (androidx.camera.core.e2.isDebugEnabled("CameraStateRegistry")) {
            this.f2690a.setLength(0);
            this.f2690a.append("Recalculating open cameras:\n");
            this.f2690a.append(String.format(Locale.US, "%-45s%-22s\n", "Camera", "State"));
            this.f2690a.append("-------------------------------------------------------------------\n");
        }
        int i10 = 0;
        for (Map.Entry entry : this.f2694e.entrySet()) {
            if (androidx.camera.core.e2.isDebugEnabled("CameraStateRegistry")) {
                this.f2690a.append(String.format(Locale.US, "%-45s%-22s\n", ((androidx.camera.core.o) entry.getKey()).toString(), ((a) entry.getValue()).a() != null ? ((a) entry.getValue()).a().toString() : "UNKNOWN"));
            }
            if (b(((a) entry.getValue()).a())) {
                i10++;
            }
        }
        if (androidx.camera.core.e2.isDebugEnabled("CameraStateRegistry")) {
            this.f2690a.append("-------------------------------------------------------------------\n");
            this.f2690a.append(String.format(Locale.US, "Open count: %d (Max allowed: %d)", Integer.valueOf(i10), Integer.valueOf(this.f2692c)));
            androidx.camera.core.e2.d("CameraStateRegistry", this.f2690a.toString());
        }
        this.f2695f = Math.max(this.f2692c - i10, 0);
    }

    public final CameraInternal.State e(androidx.camera.core.o oVar) {
        a aVar = (a) this.f2694e.remove(oVar);
        if (aVar == null) {
            return null;
        }
        c();
        return aVar.a();
    }

    public final CameraInternal.State f(androidx.camera.core.o oVar, CameraInternal.State state) {
        CameraInternal.State stateD = ((a) androidx.core.util.i.checkNotNull((a) this.f2694e.get(oVar), "Cannot update state of camera which has not yet been registered. Register with CameraStateRegistry.registerCamera()")).d(state);
        CameraInternal.State state2 = CameraInternal.State.OPENING;
        if (state == state2) {
            androidx.core.util.i.checkState(b(state) || stateD == state2, "Cannot mark camera as opening until camera was successful at calling CameraStateRegistry.tryOpenCamera()");
        }
        if (stateD != state) {
            d(oVar, state);
            c();
        }
        return stateD;
    }

    public boolean isCameraClosing() {
        synchronized (this.f2691b) {
            try {
                Iterator it = this.f2694e.entrySet().iterator();
                while (it.hasNext()) {
                    if (((a) ((Map.Entry) it.next()).getValue()).a() == CameraInternal.State.CLOSING) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void markCameraState(androidx.camera.core.o oVar, CameraInternal.State state) {
        markCameraState(oVar, state, true);
    }

    @Override // f2.b.a
    public void onCameraOperatingModeUpdated(int i10, int i11) {
        synchronized (this.f2691b) {
            boolean z10 = true;
            this.f2692c = i11 == 2 ? 2 : 1;
            boolean z11 = i10 != 2 && i11 == 2;
            if (i10 != 2 || i11 == 2) {
                z10 = false;
            }
            if (z11 || z10) {
                c();
            }
        }
    }

    public void registerCamera(androidx.camera.core.o oVar, Executor executor, b bVar, c cVar) {
        synchronized (this.f2691b) {
            androidx.core.util.i.checkState(!this.f2694e.containsKey(oVar), "Camera is already registered: " + oVar);
            this.f2694e.put(oVar, new a(null, executor, bVar, cVar));
        }
    }

    public boolean tryOpenCamera(androidx.camera.core.o oVar) {
        boolean z10;
        synchronized (this.f2691b) {
            try {
                a aVar = (a) androidx.core.util.i.checkNotNull((a) this.f2694e.get(oVar), "Camera must first be registered with registerCamera()");
                if (androidx.camera.core.e2.isDebugEnabled("CameraStateRegistry")) {
                    this.f2690a.setLength(0);
                    this.f2690a.append(String.format(Locale.US, "tryOpenCamera(%s) [Available Cameras: %d, Already Open: %b (Previous state: %s)]", oVar, Integer.valueOf(this.f2695f), Boolean.valueOf(b(aVar.a())), aVar.a()));
                }
                if (this.f2695f > 0 || b(aVar.a())) {
                    CameraInternal.State state = CameraInternal.State.OPENING;
                    aVar.d(state);
                    d(oVar, state);
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (androidx.camera.core.e2.isDebugEnabled("CameraStateRegistry")) {
                    this.f2690a.append(String.format(Locale.US, " --> %s", z10 ? "SUCCESS" : "FAIL"));
                    androidx.camera.core.e2.d("CameraStateRegistry", this.f2690a.toString());
                }
                if (z10) {
                    c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    public boolean tryOpenCaptureSession(String str, String str2) {
        synchronized (this.f2691b) {
            try {
                boolean z10 = true;
                if (this.f2693d.getCameraOperatingMode() != 2) {
                    return true;
                }
                a aVarA = a(str);
                CameraInternal.State stateA = aVarA != null ? aVarA.a() : null;
                a aVarA2 = str2 != null ? a(str2) : null;
                CameraInternal.State stateA2 = aVarA2 != null ? aVarA2.a() : null;
                CameraInternal.State state = CameraInternal.State.OPEN;
                boolean z11 = state.equals(stateA) || CameraInternal.State.CONFIGURED.equals(stateA);
                boolean z12 = state.equals(stateA2) || CameraInternal.State.CONFIGURED.equals(stateA2);
                if (!z11 || !z12) {
                    z10 = false;
                }
                return z10;
            } finally {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void markCameraState(androidx.camera.core.o r7, androidx.camera.core.impl.CameraInternal.State r8, boolean r9) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.f2691b
            monitor-enter(r0)
            int r1 = r6.f2695f     // Catch: java.lang.Throwable -> Le
            androidx.camera.core.impl.CameraInternal$State r2 = androidx.camera.core.impl.CameraInternal.State.RELEASED     // Catch: java.lang.Throwable -> Le
            if (r8 != r2) goto L11
            androidx.camera.core.impl.CameraInternal$State r2 = r6.e(r7)     // Catch: java.lang.Throwable -> Le
            goto L15
        Le:
            r7 = move-exception
            goto Lbf
        L11:
            androidx.camera.core.impl.CameraInternal$State r2 = r6.f(r7, r8)     // Catch: java.lang.Throwable -> Le
        L15:
            if (r2 != r8) goto L19
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            return
        L19:
            f2.b r2 = r6.f2693d     // Catch: java.lang.Throwable -> Le
            int r2 = r2.getCameraOperatingMode()     // Catch: java.lang.Throwable -> Le
            r3 = 2
            r4 = 0
            if (r2 != r3) goto L3e
            androidx.camera.core.impl.CameraInternal$State r2 = androidx.camera.core.impl.CameraInternal.State.CONFIGURED     // Catch: java.lang.Throwable -> Le
            if (r8 != r2) goto L3e
            androidx.camera.core.y r2 = r7.getCameraInfo()     // Catch: java.lang.Throwable -> Le
            androidx.camera.core.impl.j0 r2 = (androidx.camera.core.impl.j0) r2     // Catch: java.lang.Throwable -> Le
            java.lang.String r2 = r2.getCameraId()     // Catch: java.lang.Throwable -> Le
            f2.b r3 = r6.f2693d     // Catch: java.lang.Throwable -> Le
            java.lang.String r2 = r3.getPairedConcurrentCameraId(r2)     // Catch: java.lang.Throwable -> Le
            if (r2 == 0) goto L3e
            androidx.camera.core.impl.d1$a r2 = r6.a(r2)     // Catch: java.lang.Throwable -> Le
            goto L3f
        L3e:
            r2 = r4
        L3f:
            r3 = 1
            if (r1 >= r3) goto L7f
            int r1 = r6.f2695f     // Catch: java.lang.Throwable -> Le
            if (r1 <= 0) goto L7f
            java.util.HashMap r4 = new java.util.HashMap     // Catch: java.lang.Throwable -> Le
            r4.<init>()     // Catch: java.lang.Throwable -> Le
            java.util.Map r8 = r6.f2694e     // Catch: java.lang.Throwable -> Le
            java.util.Set r8 = r8.entrySet()     // Catch: java.lang.Throwable -> Le
            java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Throwable -> Le
        L55:
            boolean r1 = r8.hasNext()     // Catch: java.lang.Throwable -> Le
            if (r1 == 0) goto L97
            java.lang.Object r1 = r8.next()     // Catch: java.lang.Throwable -> Le
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> Le
            java.lang.Object r3 = r1.getValue()     // Catch: java.lang.Throwable -> Le
            androidx.camera.core.impl.d1$a r3 = (androidx.camera.core.impl.d1.a) r3     // Catch: java.lang.Throwable -> Le
            androidx.camera.core.impl.CameraInternal$State r3 = r3.a()     // Catch: java.lang.Throwable -> Le
            androidx.camera.core.impl.CameraInternal$State r5 = androidx.camera.core.impl.CameraInternal.State.PENDING_OPEN     // Catch: java.lang.Throwable -> Le
            if (r3 != r5) goto L55
            java.lang.Object r3 = r1.getKey()     // Catch: java.lang.Throwable -> Le
            androidx.camera.core.o r3 = (androidx.camera.core.o) r3     // Catch: java.lang.Throwable -> Le
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> Le
            androidx.camera.core.impl.d1$a r1 = (androidx.camera.core.impl.d1.a) r1     // Catch: java.lang.Throwable -> Le
            r4.put(r3, r1)     // Catch: java.lang.Throwable -> Le
            goto L55
        L7f:
            androidx.camera.core.impl.CameraInternal$State r1 = androidx.camera.core.impl.CameraInternal.State.PENDING_OPEN     // Catch: java.lang.Throwable -> Le
            if (r8 != r1) goto L97
            int r8 = r6.f2695f     // Catch: java.lang.Throwable -> Le
            if (r8 <= 0) goto L97
            java.util.HashMap r4 = new java.util.HashMap     // Catch: java.lang.Throwable -> Le
            r4.<init>()     // Catch: java.lang.Throwable -> Le
            java.util.Map r8 = r6.f2694e     // Catch: java.lang.Throwable -> Le
            java.lang.Object r8 = r8.get(r7)     // Catch: java.lang.Throwable -> Le
            androidx.camera.core.impl.d1$a r8 = (androidx.camera.core.impl.d1.a) r8     // Catch: java.lang.Throwable -> Le
            r4.put(r7, r8)     // Catch: java.lang.Throwable -> Le
        L97:
            if (r4 == 0) goto L9e
            if (r9 != 0) goto L9e
            r4.remove(r7)     // Catch: java.lang.Throwable -> Le
        L9e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            if (r4 == 0) goto Lb9
            java.util.Collection r7 = r4.values()
            java.util.Iterator r7 = r7.iterator()
        La9:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto Lb9
            java.lang.Object r8 = r7.next()
            androidx.camera.core.impl.d1$a r8 = (androidx.camera.core.impl.d1.a) r8
            r8.c()
            goto La9
        Lb9:
            if (r2 == 0) goto Lbe
            r2.b()
        Lbe:
            return
        Lbf:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.d1.markCameraState(androidx.camera.core.o, androidx.camera.core.impl.CameraInternal$State, boolean):void");
    }
}
