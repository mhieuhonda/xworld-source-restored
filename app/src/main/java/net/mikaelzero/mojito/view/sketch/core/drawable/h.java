package net.mikaelzero.mojito.view.sketch.core.drawable;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: loaded from: classes7.dex */
public class h extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33613f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public od.a f33614g;

    public h(@NonNull Bitmap bitmap, @NonNull String str, @NonNull String str2, @NonNull net.mikaelzero.mojito.view.sketch.core.decode.g gVar, @NonNull od.a aVar) {
        super(bitmap, str, str2, gVar);
        this.f33614g = aVar;
    }

    public final void a(String str) {
        if (isRecycled()) {
            nd.e.e("SketchRefBitmap", "Recycled. %s. %s", str, getKey());
            return;
        }
        if (this.f33611d != 0 || this.f33612e != 0 || this.f33613f != 0) {
            if (nd.e.isLoggable(IjkMediaPlayer.OnNativeInvokeListener.CTRL_DID_TCP_OPEN)) {
                nd.e.d("SketchRefBitmap", "Can't free. %s. references(%d,%d,%d). %s", str, Integer.valueOf(this.f33611d), Integer.valueOf(this.f33612e), Integer.valueOf(this.f33613f), getInfo());
            }
        } else {
            if (nd.e.isLoggable(IjkMediaPlayer.OnNativeInvokeListener.CTRL_DID_TCP_OPEN)) {
                nd.e.d("SketchRefBitmap", "Free. %s. %s", str, getInfo());
            }
            od.b.freeBitmapToPool(this.bitmap, this.f33614g);
            this.bitmap = null;
        }
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.a
    @NonNull
    public String getInfo() {
        if (isRecycled()) {
            return String.format("%s(Recycled,%s)", "SketchRefBitmap", getKey());
        }
        net.mikaelzero.mojito.view.sketch.core.decode.g attrs = getAttrs();
        return yd.f.makeImageInfo("SketchRefBitmap", attrs.getWidth(), attrs.getHeight(), attrs.getMimeType(), attrs.getExifOrientation(), this.bitmap, getByteCount(), getKey());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean isRecycled() {
        /*
            r1 = this;
            monitor-enter(r1)
            android.graphics.Bitmap r0 = r1.bitmap     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto L10
            boolean r0 = r0.isRecycled()     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto Lc
            goto L10
        Lc:
            r0 = 0
            goto L11
        Le:
            r0 = move-exception
            goto L13
        L10:
            r0 = 1
        L11:
            monitor-exit(r1)
            return r0
        L13:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Le
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: net.mikaelzero.mojito.view.sketch.core.drawable.h.isRecycled():boolean");
    }

    public synchronized void setIsCached(@NonNull String str, boolean z10) {
        try {
            if (z10) {
                this.f33611d++;
                a(str);
            } else {
                int i10 = this.f33611d;
                if (i10 > 0) {
                    this.f33611d = i10 - 1;
                    a(str);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void setIsDisplayed(@NonNull String str, boolean z10) {
        try {
            if (z10) {
                this.f33612e++;
                a(str);
            } else {
                int i10 = this.f33612e;
                if (i10 > 0) {
                    this.f33612e = i10 - 1;
                    a(str);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void setIsWaitingUse(@NonNull String str, boolean z10) {
        try {
            if (z10) {
                this.f33613f++;
                a(str);
            } else {
                int i10 = this.f33613f;
                if (i10 > 0) {
                    this.f33613f = i10 - 1;
                    a(str);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
