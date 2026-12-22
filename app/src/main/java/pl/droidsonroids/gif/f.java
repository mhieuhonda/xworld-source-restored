package pl.droidsonroids.gif;

import android.content.res.AssetManager;
import android.content.res.Resources;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f {

    public static final class b extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AssetManager f37656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f37657b;

        public b(@NonNull AssetManager assetManager, @NonNull String str) {
            super();
            this.f37656a = assetManager;
            this.f37657b = str;
        }

        @Override // pl.droidsonroids.gif.f
        public GifInfoHandle b() {
            return new GifInfoHandle(this.f37656a.openFd(this.f37657b));
        }
    }

    public static class c extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Resources f37658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f37659b;

        public c(@NonNull Resources resources, int i10) {
            super();
            this.f37658a = resources;
            this.f37659b = i10;
        }

        @Override // pl.droidsonroids.gif.f
        public GifInfoHandle b() {
            return new GifInfoHandle(this.f37658a.openRawResourceFd(this.f37659b));
        }
    }

    public final GifInfoHandle a(pl.droidsonroids.gif.c cVar) {
        GifInfoHandle gifInfoHandleB = b();
        gifInfoHandleB.G(cVar.f37648a, cVar.f37649b);
        return gifInfoHandleB;
    }

    public abstract GifInfoHandle b();

    public f() {
    }
}
