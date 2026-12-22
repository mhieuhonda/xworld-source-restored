package com.tapjoy.internal;

/* JADX INFO: loaded from: classes6.dex */
public class f6 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f6 f22658f = new f6(0, 0, 0, androidx.camera.video.b.AUDIO_AMPLITUDE_NONE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f22659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f22660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f22661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f22662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f22663e;

    public f6(long j10, long j11, long j12, double d10) {
        this.f22659a = j10;
        this.f22660b = j11;
        this.f22661c = j12;
        this.f22662d = d10;
        this.f22663e = j10;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x000d A[PHI: r4
      0x000d: PHI (r4v3 long) = (r4v1 long), (r4v2 long) binds: [B:3:0x000b, B:6:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a() {
        /*
            r7 = this;
            long r0 = r7.f22663e
            double r2 = (double) r0
            double r4 = r7.f22662d
            double r2 = r2 * r4
            long r2 = (long) r2
            long r4 = r7.f22660b
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 >= 0) goto Lf
        Ld:
            r2 = r4
            goto L16
        Lf:
            long r4 = r7.f22661c
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 <= 0) goto L16
            goto Ld
        L16:
            r7.f22663e = r2
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 <= 0) goto L29
            monitor-enter(r7)
            r7.wait(r0)     // Catch: java.lang.Throwable -> L23 java.lang.InterruptedException -> L25
            goto L25
        L23:
            r0 = move-exception
            goto L27
        L25:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L23
            goto L29
        L27:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L23
            throw r0
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.internal.f6.a():void");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f6.class == obj.getClass()) {
            f6 f6Var = (f6) obj;
            if (this.f22659a == f6Var.f22659a && this.f22660b == f6Var.f22660b && this.f22661c == f6Var.f22661c && this.f22662d == f6Var.f22662d && this.f22663e == f6Var.f22663e) {
                return true;
            }
        }
        return false;
    }
}
