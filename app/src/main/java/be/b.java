package be;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import nd.e;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public yd.b f16177a = new yd.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f16178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ae.b f16179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f16180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f16181e;

    public b(@NonNull ae.b bVar) {
        this.f16179c = bVar;
    }

    public void a(String str) {
        if (e.isLoggable(1048578)) {
            e.d("BlockDecoder", "clean. %s", str);
        }
        this.f16177a.refresh();
    }

    public void b(a aVar) {
        if (!isReady()) {
            e.w("BlockDecoder", "not ready. decodeBlock. %s", aVar.getInfo());
        } else {
            aVar.decoder = this.f16178b;
            this.f16179c.getBlockExecutor().submitDecodeBlock(aVar.getKey(), aVar);
        }
    }

    public c getDecoder() {
        return this.f16178b;
    }

    public void initCompleted(@NonNull String str, @NonNull c cVar) {
        if (e.isLoggable(1048578)) {
            e.d("BlockDecoder", "init completed. %s", str);
        }
        this.f16181e = false;
        this.f16178b = cVar;
    }

    public void initError(@NonNull String str, @NonNull Exception exc) {
        if (e.isLoggable(1048578)) {
            e.d("BlockDecoder", "init failed. %s. %s", exc.getMessage(), str);
        }
        this.f16181e = false;
    }

    public boolean isInitializing() {
        return this.f16180d && this.f16181e;
    }

    public boolean isReady() {
        c cVar;
        return this.f16180d && (cVar = this.f16178b) != null && cVar.isReady();
    }

    public void recycle(@NonNull String str) {
        if (e.isLoggable(1048578)) {
            e.d("BlockDecoder", "recycle. %s", str);
        }
        c cVar = this.f16178b;
        if (cVar != null) {
            cVar.recycle();
        }
    }

    public void setImage(String str, boolean z10) {
        a("setImage");
        c cVar = this.f16178b;
        if (cVar != null) {
            cVar.recycle();
            this.f16178b = null;
        }
        if (TextUtils.isEmpty(str)) {
            this.f16181e = false;
            this.f16180d = false;
        } else {
            this.f16181e = true;
            this.f16180d = true;
            this.f16179c.getBlockExecutor().submitInit(str, this.f16177a, z10);
        }
    }
}
