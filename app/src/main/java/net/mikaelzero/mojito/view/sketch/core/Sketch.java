package net.mikaelzero.mojito.view.sketch.core;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import me.panpf.sketch.gif.BuildConfig;
import nd.a;
import nd.e;
import nd.f;
import net.mikaelzero.mojito.view.sketch.core.request.CancelCause;
import net.mikaelzero.mojito.view.sketch.core.request.c;
import net.mikaelzero.mojito.view.sketch.core.request.s;
import net.mikaelzero.mojito.view.sketch.core.request.t;
import xd.g;
import xd.k;

/* JADX INFO: loaded from: classes7.dex */
public class Sketch {
    public static final String META_DATA_KEY_INITIALIZER = "SKETCH_INITIALIZER";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile Sketch f33571b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f33572a;

    public Sketch(Context context) {
        this.f33572a = new a(context);
    }

    public static boolean cancel(@NonNull f fVar) {
        net.mikaelzero.mojito.view.sketch.core.request.f fVarFindDisplayRequest = yd.f.findDisplayRequest(fVar);
        if (fVarFindDisplayRequest == null || fVarFindDisplayRequest.isFinished()) {
            return false;
        }
        fVarFindDisplayRequest.cancel(CancelCause.BE_CANCELLED);
        return true;
    }

    @NonNull
    public static Sketch with(@NonNull Context context) {
        Sketch sketch = f33571b;
        if (sketch != null) {
            return sketch;
        }
        synchronized (Sketch.class) {
            try {
                Sketch sketch2 = f33571b;
                if (sketch2 != null) {
                    return sketch2;
                }
                Sketch sketch3 = new Sketch(context);
                e.i(null, "Version %s %s(%d) -> %s", "release", BuildConfig.VERSION_NAME, Integer.valueOf(BuildConfig.VERSION_CODE), sketch3.f33572a.toString());
                yd.f.findInitializer(context);
                f33571b = sketch3;
                return sketch3;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @NonNull
    public c display(String str, @NonNull f fVar) {
        return this.f33572a.getHelperFactory().getDisplayHelper(this, str, fVar);
    }

    @NonNull
    public c displayFromAsset(@NonNull String str, @NonNull f fVar) {
        return this.f33572a.getHelperFactory().getDisplayHelper(this, g.makeUri(str), fVar);
    }

    @NonNull
    public c displayFromContent(@NonNull String str, @NonNull f fVar) {
        return this.f33572a.getHelperFactory().getDisplayHelper(this, str, fVar);
    }

    @NonNull
    public c displayFromResource(int i10, @NonNull f fVar) {
        return this.f33572a.getHelperFactory().getDisplayHelper(this, k.makeUri(i10), fVar);
    }

    @NonNull
    public a getConfiguration() {
        return this.f33572a;
    }

    @NonNull
    public s load(@NonNull String str, t tVar) {
        return this.f33572a.getHelperFactory().getLoadHelper(this, str, tVar);
    }

    @NonNull
    public s loadFromAsset(@NonNull String str, t tVar) {
        return this.f33572a.getHelperFactory().getLoadHelper(this, g.makeUri(str), tVar);
    }

    @NonNull
    public s loadFromContent(@NonNull String str, t tVar) {
        return this.f33572a.getHelperFactory().getLoadHelper(this, str, tVar);
    }

    @NonNull
    public s loadFromResource(int i10, t tVar) {
        return this.f33572a.getHelperFactory().getLoadHelper(this, k.makeUri(i10), tVar);
    }

    @Keep
    public void onLowMemory() {
        e.w(null, "Memory is very low, clean memory cache and bitmap pool");
        this.f33572a.getMemoryCache().clear();
        this.f33572a.getBitmapPool().clear();
    }

    @Keep
    public void onTrimMemory(int i10) {
        e.w((String) null, "Trim of memory, level= %s", yd.f.getTrimLevelName(i10));
        this.f33572a.getMemoryCache().trimMemory(i10);
        this.f33572a.getBitmapPool().trimMemory(i10);
    }
}
