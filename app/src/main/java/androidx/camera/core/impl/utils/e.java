package androidx.camera.core.impl.utils;

import android.os.Build;
import android.util.CloseGuard;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f2911a;

    public static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CloseGuard f2912a = new CloseGuard();

        @Override // androidx.camera.core.impl.utils.e.b
        public void close() {
            this.f2912a.close();
        }

        @Override // androidx.camera.core.impl.utils.e.b
        public void open(String str) {
            this.f2912a.open(str);
        }

        @Override // androidx.camera.core.impl.utils.e.b
        public void warnIfOpen() {
            this.f2912a.warnIfOpen();
        }
    }

    public interface b {
        void close();

        void open(String str);

        void warnIfOpen();
    }

    public static final class c implements b {
        @Override // androidx.camera.core.impl.utils.e.b
        public void close() {
        }

        @Override // androidx.camera.core.impl.utils.e.b
        public void open(String str) {
            androidx.core.util.i.checkNotNull(str, "CloseMethodName must not be null.");
        }

        @Override // androidx.camera.core.impl.utils.e.b
        public void warnIfOpen() {
        }
    }

    public e(b bVar) {
        this.f2911a = bVar;
    }

    public static e create() {
        return Build.VERSION.SDK_INT >= 30 ? new e(new a()) : new e(new c());
    }

    public void close() {
        this.f2911a.close();
    }

    public void open(String str) {
        this.f2911a.open(str);
    }

    public void warnIfOpen() {
        this.f2911a.warnIfOpen();
    }
}
