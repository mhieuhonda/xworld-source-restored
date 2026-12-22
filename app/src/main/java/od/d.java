package od;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.format.Formatter;
import androidx.annotation.NonNull;
import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: loaded from: classes7.dex */
public class d implements od.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Bitmap.Config f34137n = Bitmap.Config.ARGB_8888;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final pd.c f34138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f34139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f34141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34142e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34143f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f34144g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f34145h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f34146i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f34147j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Context f34148k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f34149l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f34150m;

    public interface b {
        void add(Bitmap bitmap);

        void remove(Bitmap bitmap);
    }

    public d(Context context, int i10, @NonNull pd.c cVar, @NonNull Set<Bitmap.Config> set) {
        this.f34148k = context.getApplicationContext();
        this.f34140c = i10;
        this.f34142e = i10;
        this.f34138a = cVar;
        this.f34139b = set;
        this.f34141d = new c();
    }

    public static Set d() {
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        hashSet.add(null);
        return DesugarCollections.unmodifiableSet(hashSet);
    }

    public static pd.c e() {
        return new pd.e();
    }

    public final void a() {
        b();
    }

    public final void b() {
        if (nd.e.isLoggable(IjkMediaPlayer.OnNativeInvokeListener.CTRL_DID_TCP_OPEN)) {
            nd.e.d("LruBitmapPool", "Hits=%d, misses=%d, puts=%d, evictions=%d, currentSize=%d, maxSize=%d, Strategy=%s", Integer.valueOf(this.f34144g), Integer.valueOf(this.f34145h), Integer.valueOf(this.f34146i), Integer.valueOf(this.f34147j), Integer.valueOf(this.f34143f), Integer.valueOf(this.f34142e), this.f34138a);
        }
    }

    public final void c() {
        if (this.f34149l) {
            return;
        }
        f(this.f34142e);
    }

    @Override // od.a
    public synchronized void clear() {
        nd.e.w("LruBitmapPool", "clear. before size %s", Formatter.formatFileSize(this.f34148k, getSize()));
        f(0);
    }

    @Override // od.a
    public synchronized void close() {
        if (this.f34149l) {
            return;
        }
        this.f34149l = true;
        f(0);
    }

    public final synchronized void f(int i10) {
        while (this.f34143f > i10) {
            Bitmap bitmapRemoveLast = this.f34138a.removeLast();
            if (bitmapRemoveLast == null) {
                nd.e.w("LruBitmapPool", "Size mismatch, resetting");
                b();
                this.f34143f = 0;
                return;
            } else {
                if (nd.e.isLoggable(IjkMediaPlayer.OnNativeInvokeListener.CTRL_DID_TCP_OPEN)) {
                    nd.e.d("LruBitmapPool", "Evicting bitmap=%s,%s", this.f34138a.logBitmap(bitmapRemoveLast), yd.f.toHexString(bitmapRemoveLast));
                }
                this.f34141d.remove(bitmapRemoveLast);
                this.f34143f -= this.f34138a.getSize(bitmapRemoveLast);
                bitmapRemoveLast.recycle();
                this.f34147j++;
                a();
            }
        }
    }

    @Override // od.a
    public synchronized Bitmap get(int i10, int i11, @NonNull Bitmap.Config config) {
        Bitmap dirty;
        dirty = getDirty(i10, i11, config);
        if (dirty != null) {
            dirty.eraseColor(0);
        }
        return dirty;
    }

    @Override // od.a
    public synchronized Bitmap getDirty(int i10, int i11, @NonNull Bitmap.Config config) {
        if (this.f34149l) {
            return null;
        }
        if (this.f34150m) {
            if (nd.e.isLoggable(IjkMediaPlayer.OnNativeInvokeListener.CTRL_DID_TCP_OPEN)) {
                nd.e.d("LruBitmapPool", "Disabled. Unable get, bitmap=%s,%s", this.f34138a.logBitmap(i10, i11, config));
            }
            return null;
        }
        Bitmap bitmap = this.f34138a.get(i10, i11, config != null ? config : f34137n);
        if (bitmap == null) {
            if (nd.e.isLoggable(IjkMediaPlayer.OnNativeInvokeListener.CTRL_DID_TCP_OPEN)) {
                nd.e.d("LruBitmapPool", "Missing bitmap=%s", this.f34138a.logBitmap(i10, i11, config));
            }
            this.f34145h++;
        } else {
            if (nd.e.isLoggable(IjkMediaPlayer.OnNativeInvokeListener.CTRL_DID_TCP_OPEN)) {
                nd.e.d("LruBitmapPool", "Get bitmap=%s,%s", this.f34138a.logBitmap(i10, i11, config), yd.f.toHexString(bitmap));
            }
            this.f34144g++;
            this.f34143f -= this.f34138a.getSize(bitmap);
            this.f34141d.remove(bitmap);
            bitmap.setHasAlpha(true);
        }
        a();
        return bitmap;
    }

    @Override // od.a
    public int getMaxSize() {
        return this.f34142e;
    }

    @Override // od.a
    @NonNull
    public Bitmap getOrMake(int i10, int i11, @NonNull Bitmap.Config config) {
        Bitmap bitmap = get(i10, i11, config);
        if (bitmap != null) {
            return bitmap;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, config);
        if (nd.e.isLoggable(IjkMediaPlayer.OnNativeInvokeListener.CTRL_DID_TCP_OPEN)) {
            StackTraceElement[] stackTrace = new Exception().getStackTrace();
            StackTraceElement stackTraceElement = stackTrace.length > 1 ? stackTrace[1] : stackTrace[0];
            nd.e.d("LruBitmapPool", "Make bitmap. info:%dx%d,%s,%s - %s.%s:%d", Integer.valueOf(bitmapCreateBitmap.getWidth()), Integer.valueOf(bitmapCreateBitmap.getHeight()), bitmapCreateBitmap.getConfig(), yd.f.toHexString(bitmapCreateBitmap), stackTraceElement.getClassName(), stackTraceElement.getMethodName(), Integer.valueOf(stackTraceElement.getLineNumber()));
        }
        return bitmapCreateBitmap;
    }

    @Override // od.a
    public int getSize() {
        return this.f34143f;
    }

    @Override // od.a
    public synchronized boolean isClosed() {
        return this.f34149l;
    }

    @Override // od.a
    public boolean isDisabled() {
        return this.f34150m;
    }

    @Override // od.a
    public synchronized boolean put(@NonNull Bitmap bitmap) {
        if (this.f34149l) {
            return false;
        }
        if (this.f34150m) {
            if (nd.e.isLoggable(IjkMediaPlayer.OnNativeInvokeListener.CTRL_DID_TCP_OPEN)) {
                nd.e.d("LruBitmapPool", "Disabled. Unable put, bitmap=%s,%s", this.f34138a.logBitmap(bitmap), yd.f.toHexString(bitmap));
            }
            return false;
        }
        if (bitmap == null) {
            throw new NullPointerException("Bitmap must not be null");
        }
        if (!bitmap.isRecycled() && bitmap.isMutable() && this.f34138a.getSize(bitmap) <= this.f34142e && this.f34139b.contains(bitmap.getConfig())) {
            int size = this.f34138a.getSize(bitmap);
            this.f34138a.put(bitmap);
            this.f34141d.add(bitmap);
            this.f34146i++;
            this.f34143f += size;
            if (nd.e.isLoggable(IjkMediaPlayer.OnNativeInvokeListener.CTRL_DID_TCP_OPEN)) {
                nd.e.d("LruBitmapPool", "Put bitmap in pool=%s,%s", this.f34138a.logBitmap(bitmap), yd.f.toHexString(bitmap));
            }
            a();
            c();
            return true;
        }
        nd.e.w("LruBitmapPool", "Reject bitmap from pool, bitmap: %s, is recycled: %s, is mutable: %s, is allowed config: %s, %s", this.f34138a.logBitmap(bitmap), Boolean.valueOf(bitmap.isRecycled()), Boolean.valueOf(bitmap.isMutable()), Boolean.valueOf(this.f34139b.contains(bitmap.getConfig())), yd.f.toHexString(bitmap));
        return false;
    }

    @Override // od.a
    public void setDisabled(boolean z10) {
        if (this.f34150m != z10) {
            this.f34150m = z10;
            if (z10) {
                nd.e.w("LruBitmapPool", "setDisabled. %s", Boolean.TRUE);
            } else {
                nd.e.w("LruBitmapPool", "setDisabled. %s", Boolean.FALSE);
            }
        }
    }

    @Override // od.a
    public synchronized void setSizeMultiplier(float f10) {
        if (this.f34149l) {
            return;
        }
        this.f34142e = Math.round(this.f34140c * f10);
        c();
    }

    @NonNull
    public String toString() {
        return String.format("%s(maxSize=%s,strategy=%s,allowedConfigs=%s)", "LruBitmapPool", Formatter.formatFileSize(this.f34148k, getMaxSize()), this.f34138a.getKey(), this.f34139b.toString());
    }

    @Override // od.a
    @SuppressLint({"InlinedApi"})
    public synchronized void trimMemory(int i10) {
        try {
            long size = getSize();
            if (i10 >= 60) {
                f(0);
            } else if (i10 >= 40) {
                f(this.f34142e / 2);
            }
            nd.e.w("LruBitmapPool", "trimMemory. level=%s, released: %s", yd.f.getTrimLevelName(i10), Formatter.formatFileSize(this.f34148k, size - ((long) getSize())));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public d(Context context, int i10) {
        this(context, i10, e(), d());
    }

    public d(Context context, int i10, @NonNull Set<Bitmap.Config> set) {
        this(context, i10, e(), set);
    }

    public static class c implements b {
        public c() {
        }

        @Override // od.d.b
        public void add(Bitmap bitmap) {
        }

        @Override // od.d.b
        public void remove(Bitmap bitmap) {
        }
    }
}
