package tech.sud.runtime.core;

import android.content.res.AssetManager;
import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes8.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h f46479a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private tech.sud.runtime.component.g.a f46484f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f46482d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f46483e = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f46480b = JNIShell.create(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f46481c = 0;

    private synchronized void i() {
        if (this.f46481c == 0) {
            this.f46481c = JNIShell.create(this.f46480b);
        }
    }

    public synchronized void a() {
        long j10 = this.f46480b;
        if (j10 != 0) {
            JNIShell.destroy(j10);
            this.f46480b = 0L;
        }
    }

    public tech.sud.runtime.component.g.a b() {
        return this.f46484f;
    }

    public int c() {
        return this.f46482d;
    }

    public int d() {
        return this.f46483e;
    }

    public boolean e() {
        return JNIShell.gRender(this.f46481c);
    }

    public void f() {
        JNIShell.gPause(this.f46481c);
    }

    public void g() {
        JNIShell.gResume(this.f46481c);
    }

    public void h() {
        JNIShell.gDestroy(this.f46481c);
        this.f46481c = 0L;
    }

    public void b(int i10, int i11) {
        a(i10, i11, 0, (String) null);
    }

    public void a(String str, String str2) {
        JNIShell.setOption(this.f46480b, str, str2);
    }

    public void a(int i10, int[] iArr, float[] fArr, float[] fArr2, double d10) {
        JNIShell.onTouch(this.f46480b, i10, iArr, fArr, fArr2, d10);
    }

    public void a(b bVar, AssetManager assetManager, String str) {
        this.f46484f = new tech.sud.runtime.component.g.a(assetManager);
        JNIShell.setJNIContext(this.f46480b, bVar, assetManager, str);
    }

    public void a(int i10, int i11) {
        JNIShell.setScreenSize(this.f46480b, i10, i11);
    }

    public void a(boolean z10, int i10, int i11) {
        JNIShell.setNotchInfo(this.f46480b, z10, i10, i11);
    }

    public void a(int i10, String str) {
        a(i10, 0, 0, str);
    }

    public synchronized void a(int i10, int i11, int i12, String str) {
        JNIShell.call(this.f46480b, i10, i11, i12, str);
    }

    public void a(int i10, int i11, int i12, float f10) {
        if (this.f46481c == 0) {
            i();
        }
        this.f46482d = i10;
        this.f46483e = i11;
        JNIShell.gInitOrResize(this.f46481c, i10, i11, i12, f10);
    }

    public void a(int i10, int i11, Bitmap bitmap, int i12, int i13) {
        JNIShell.gTextBitmap(this.f46481c, i10, i11, bitmap, i12, i13);
    }

    public static void a(tech.sud.runtime.a.b bVar) {
        if (f46479a != null) {
            JNIShell.setLogCallback(null);
            f46479a = null;
        }
        if (bVar == null) {
            JNIShell.setLogCallback(null);
            return;
        }
        h hVar = new h(bVar);
        f46479a = hVar;
        JNIShell.setLogCallback(hVar);
    }
}
