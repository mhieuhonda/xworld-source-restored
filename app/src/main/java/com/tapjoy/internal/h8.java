package com.tapjoy.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public class h8 extends ImageView implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d8 f22721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bitmap f22722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f22723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f22724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f22725e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f22726f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Thread f22727g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f22728h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Runnable f22729i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Runnable f22730j;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Bitmap bitmap = h8.this.f22722b;
            if (bitmap == null || bitmap.isRecycled()) {
                return;
            }
            h8 h8Var = h8.this;
            h8Var.setImageBitmap(h8Var.f22722b);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h8 h8Var = h8.this;
            h8Var.f22722b = null;
            h8Var.f22721a = null;
            h8Var.f22727g = null;
            h8Var.f22726f = false;
        }
    }

    public interface c {
    }

    public interface d {
    }

    public h8(Context context) {
        super(context);
        this.f22723c = new Handler(Looper.getMainLooper());
        this.f22728h = -1L;
        this.f22729i = new a();
        this.f22730j = new b();
    }

    public void b() {
        this.f22724d = true;
        c();
    }

    public final void c() {
        if ((this.f22724d || this.f22725e) && this.f22721a != null && this.f22727g == null) {
            Thread thread = new Thread(this);
            this.f22727g = thread;
            thread.start();
        }
    }

    public void d() {
        this.f22724d = false;
        Thread thread = this.f22727g;
        if (thread != null) {
            thread.interrupt();
            this.f22727g = null;
        }
    }

    public long getFramesDisplayDuration() {
        return this.f22728h;
    }

    public int getGifHeight() {
        return this.f22721a.f22542p.f22670g;
    }

    public int getGifWidth() {
        return this.f22721a.f22542p.f22669f;
    }

    public c getOnAnimationStop() {
        return null;
    }

    public d getOnFrameAvailable() {
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void run() {
        /*
            r10 = this;
        L0:
            boolean r0 = r10.f22724d
            if (r0 != 0) goto La
            boolean r0 = r10.f22725e
            if (r0 != 0) goto La
            goto L95
        La:
            com.tapjoy.internal.d8 r0 = r10.f22721a
            com.tapjoy.internal.f8 r1 = r0.f22542p
            int r1 = r1.f22666c
            r2 = -1
            r3 = 0
            if (r1 > 0) goto L15
            goto L2e
        L15:
            int r1 = r0.f22540n
            int r4 = r0.a()
            r5 = 1
            int r4 = r4 - r5
            if (r1 != r4) goto L24
            int r1 = r0.f22541o
            int r1 = r1 + r5
            r0.f22541o = r1
        L24:
            com.tapjoy.internal.f8 r1 = r0.f22542p
            int r4 = r1.f22676m
            if (r4 == r2) goto L30
            int r6 = r0.f22541o
            if (r6 <= r4) goto L30
        L2e:
            r5 = r3
            goto L38
        L30:
            int r4 = r0.f22540n
            int r4 = r4 + r5
            int r1 = r1.f22666c
            int r4 = r4 % r1
            r0.f22540n = r4
        L38:
            r0 = 0
            long r6 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> L57
            com.tapjoy.internal.d8 r4 = r10.f22721a     // Catch: java.lang.Throwable -> L57
            android.graphics.Bitmap r4 = r4.c()     // Catch: java.lang.Throwable -> L57
            r10.f22722b = r4     // Catch: java.lang.Throwable -> L57
            long r8 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> L57
            long r8 = r8 - r6
            r6 = 1000000(0xf4240, double:4.940656E-318)
            long r8 = r8 / r6
            android.os.Handler r4 = r10.f22723c     // Catch: java.lang.Throwable -> L58
            java.lang.Runnable r6 = r10.f22729i     // Catch: java.lang.Throwable -> L58
            r4.post(r6)     // Catch: java.lang.Throwable -> L58
            goto L58
        L57:
            r8 = r0
        L58:
            r10.f22725e = r3
            boolean r4 = r10.f22724d
            if (r4 == 0) goto L93
            if (r5 != 0) goto L61
            goto L93
        L61:
            com.tapjoy.internal.d8 r4 = r10.f22721a     // Catch: java.lang.InterruptedException -> L8e
            com.tapjoy.internal.f8 r5 = r4.f22542p     // Catch: java.lang.InterruptedException -> L8e
            int r6 = r5.f22666c     // Catch: java.lang.InterruptedException -> L8e
            if (r6 <= 0) goto L7d
            int r4 = r4.f22540n     // Catch: java.lang.InterruptedException -> L8e
            if (r4 >= 0) goto L6e
            goto L7d
        L6e:
            if (r4 < 0) goto L7e
            if (r4 >= r6) goto L7e
            java.util.List<com.tapjoy.internal.e8> r2 = r5.f22668e     // Catch: java.lang.InterruptedException -> L8e
            java.lang.Object r2 = r2.get(r4)     // Catch: java.lang.InterruptedException -> L8e
            com.tapjoy.internal.e8 r2 = (com.tapjoy.internal.e8) r2     // Catch: java.lang.InterruptedException -> L8e
            int r2 = r2.f22639i     // Catch: java.lang.InterruptedException -> L8e
            goto L7e
        L7d:
            r2 = r3
        L7e:
            long r2 = (long) r2     // Catch: java.lang.InterruptedException -> L8e
            long r2 = r2 - r8
            int r2 = (int) r2     // Catch: java.lang.InterruptedException -> L8e
            if (r2 <= 0) goto L8e
            long r3 = r10.f22728h     // Catch: java.lang.InterruptedException -> L8e
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L8a
            goto L8b
        L8a:
            long r3 = (long) r2     // Catch: java.lang.InterruptedException -> L8e
        L8b:
            java.lang.Thread.sleep(r3)     // Catch: java.lang.InterruptedException -> L8e
        L8e:
            boolean r0 = r10.f22724d
            if (r0 != 0) goto L0
            goto L95
        L93:
            r10.f22724d = r3
        L95:
            boolean r0 = r10.f22726f
            if (r0 == 0) goto La0
            android.os.Handler r0 = r10.f22723c
            java.lang.Runnable r1 = r10.f22730j
            r0.post(r1)
        La0:
            r0 = 0
            r10.f22727g = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.internal.h8.run():void");
    }

    public void setBytes(byte[] bArr) {
        d8 d8Var = new d8(new i8());
        this.f22721a = d8Var;
        try {
            d8Var.a(bArr);
            if (this.f22724d) {
                c();
            } else {
                a(0);
            }
        } catch (Exception unused) {
            this.f22721a = null;
        }
    }

    public void setFramesDisplayDuration(long j10) {
        this.f22728h = j10;
    }

    public void setOnAnimationStop(c cVar) {
    }

    public void setOnFrameAvailable(d dVar) {
    }

    public void a(f8 f8Var, byte[] bArr) {
        try {
            i8 i8Var = new i8();
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            d8 d8Var = new d8(i8Var);
            d8Var.a(f8Var, byteBufferWrap, 1);
            this.f22721a = d8Var;
            if (this.f22724d) {
                c();
            } else {
                a(0);
            }
        } catch (Exception unused) {
            this.f22721a = null;
        }
    }

    public void a(int i10) {
        d8 d8Var = this.f22721a;
        if (d8Var.f22540n == i10 || !d8Var.a(i10 - 1) || this.f22724d) {
            return;
        }
        this.f22725e = true;
        c();
    }

    public void a() {
        this.f22724d = false;
        this.f22725e = false;
        this.f22726f = true;
        d();
        this.f22723c.post(this.f22730j);
    }
}
