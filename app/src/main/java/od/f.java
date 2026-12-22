package od;

import android.content.Context;
import android.text.format.Formatter;
import androidx.annotation.NonNull;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: loaded from: classes7.dex */
public class f implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yd.c f34163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f34164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f34165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f34166d;

    public static class a extends yd.c {
        public a(int i10) {
            super(i10);
        }

        @Override // yd.c
        public void entryRemoved(boolean z10, String str, net.mikaelzero.mojito.view.sketch.core.drawable.h hVar, net.mikaelzero.mojito.view.sketch.core.drawable.h hVar2) {
            hVar.setIsCached("LruMemoryCache:entryRemoved", false);
        }

        @Override // yd.c
        public net.mikaelzero.mojito.view.sketch.core.drawable.h put(String str, net.mikaelzero.mojito.view.sketch.core.drawable.h hVar) {
            hVar.setIsCached("LruMemoryCache:put", true);
            return (net.mikaelzero.mojito.view.sketch.core.drawable.h) super.put((Object) str, (Object) hVar);
        }

        @Override // yd.c
        public int sizeOf(String str, net.mikaelzero.mojito.view.sketch.core.drawable.h hVar) {
            int byteCount = hVar.getByteCount();
            if (byteCount == 0) {
                return 1;
            }
            return byteCount;
        }
    }

    public f(@NonNull Context context, int i10) {
        this.f34164b = context.getApplicationContext();
        this.f34163a = new a(i10);
    }

    @Override // od.g
    public synchronized void clear() {
        if (this.f34165c) {
            return;
        }
        nd.e.w("LruMemoryCache", "clear. before size: %s", Formatter.formatFileSize(this.f34164b, this.f34163a.size()));
        this.f34163a.evictAll();
    }

    @Override // od.g
    public synchronized void close() {
        if (this.f34165c) {
            return;
        }
        this.f34165c = true;
        this.f34163a.evictAll();
    }

    @Override // od.g
    public synchronized net.mikaelzero.mojito.view.sketch.core.drawable.h get(@NonNull String str) {
        if (this.f34165c) {
            return null;
        }
        if (!this.f34166d) {
            return (net.mikaelzero.mojito.view.sketch.core.drawable.h) this.f34163a.get(str);
        }
        if (nd.e.isLoggable(IjkMediaPlayer.OnNativeInvokeListener.CTRL_DID_TCP_OPEN)) {
            nd.e.d("LruMemoryCache", "Disabled. Unable get, key=%s", str);
        }
        return null;
    }

    @Override // od.g
    public long getMaxSize() {
        return this.f34163a.maxSize();
    }

    @Override // od.g
    public synchronized long getSize() {
        if (this.f34165c) {
            return 0L;
        }
        return this.f34163a.size();
    }

    @Override // od.g
    public synchronized boolean isClosed() {
        return this.f34165c;
    }

    @Override // od.g
    public boolean isDisabled() {
        return this.f34166d;
    }

    @Override // od.g
    public synchronized void put(@NonNull String str, @NonNull net.mikaelzero.mojito.view.sketch.core.drawable.h hVar) {
        if (this.f34165c) {
            return;
        }
        if (this.f34166d) {
            if (nd.e.isLoggable(IjkMediaPlayer.OnNativeInvokeListener.CTRL_DID_TCP_OPEN)) {
                nd.e.d("LruMemoryCache", "Disabled. Unable put, key=%s", str);
            }
        } else {
            if (this.f34163a.get(str) != null) {
                nd.e.w("LruMemoryCache", String.format("Exist. key=%s", str));
                return;
            }
            int size = nd.e.isLoggable(IjkMediaPlayer.OnNativeInvokeListener.CTRL_DID_TCP_OPEN) ? this.f34163a.size() : 0;
            this.f34163a.put(str, hVar);
            if (nd.e.isLoggable(IjkMediaPlayer.OnNativeInvokeListener.CTRL_DID_TCP_OPEN)) {
                nd.e.d("LruMemoryCache", "put. beforeCacheSize=%s. %s. afterCacheSize=%s", Formatter.formatFileSize(this.f34164b, size), hVar.getInfo(), Formatter.formatFileSize(this.f34164b, this.f34163a.size()));
            }
        }
    }

    @Override // od.g
    public synchronized net.mikaelzero.mojito.view.sketch.core.drawable.h remove(@NonNull String str) {
        if (this.f34165c) {
            return null;
        }
        if (this.f34166d) {
            if (nd.e.isLoggable(IjkMediaPlayer.OnNativeInvokeListener.CTRL_DID_TCP_OPEN)) {
                nd.e.d("LruMemoryCache", "Disabled. Unable remove, key=%s", str);
            }
            return null;
        }
        net.mikaelzero.mojito.view.sketch.core.drawable.h hVar = (net.mikaelzero.mojito.view.sketch.core.drawable.h) this.f34163a.remove(str);
        if (nd.e.isLoggable(IjkMediaPlayer.OnNativeInvokeListener.CTRL_DID_TCP_OPEN)) {
            nd.e.d("LruMemoryCache", "remove. memoryCacheSize: %s", Formatter.formatFileSize(this.f34164b, this.f34163a.size()));
        }
        return hVar;
    }

    @Override // od.g
    public void setDisabled(boolean z10) {
        if (this.f34166d != z10) {
            this.f34166d = z10;
            if (z10) {
                nd.e.w("LruMemoryCache", "setDisabled. %s", Boolean.TRUE);
            } else {
                nd.e.w("LruMemoryCache", "setDisabled. %s", Boolean.FALSE);
            }
        }
    }

    @NonNull
    public String toString() {
        return String.format("%s(maxSize=%s)", "LruMemoryCache", Formatter.formatFileSize(this.f34164b, getMaxSize()));
    }

    @Override // od.g
    public synchronized void trimMemory(int i10) {
        try {
            if (this.f34165c) {
                return;
            }
            long size = getSize();
            if (i10 >= 60) {
                this.f34163a.evictAll();
            } else if (i10 >= 40) {
                yd.c cVar = this.f34163a;
                cVar.trimToSize(cVar.maxSize() / 2);
            }
            nd.e.w("LruMemoryCache", "trimMemory. level=%s, released: %s", yd.f.getTrimLevelName(i10), Formatter.formatFileSize(this.f34164b, size - getSize()));
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
